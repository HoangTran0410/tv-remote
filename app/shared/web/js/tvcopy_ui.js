// 📋 Copy settings to another TV (the TV tab's card): take the ticked groups from this TV, switch to the other TV (or keep a file),
// see what would change there, apply. TV Home's settings go through /api/home and TV Setup's rules through /api/rules, as every
// other card does; the choosing and merging is js/tvcopy.js (tested in node). The bundle lives in this page only (and a file the
// person saves): the TV web page of another TV is another origin, so a file is how it crosses there.
let tcHeld = null, tcHost = null, tcPlan = null, tcPin = '', tcGen = 0;
const TC_GROUP = { look: 'tvcopy.g_look', grid: 'tvcopy.g_grid', keys: 'tvcopy.g_keys', bedtime: 'tvcopy.g_bedtime', limits: 'tvcopy.g_limits',
  sched: 'tvcopy.g_sched', total: 'tvcopy.g_total', locks: 'tvcopy.g_locks' };
const TC_STATE = { same: 'tvcopy.s_same', needs_pin: 'tvcopy.s_needs_pin', needs_setup: 'tvcopy.s_needs_setup', needs_home: 'tvcopy.s_needs_home' };
const tcPick = new Set(TVCOPY_GROUPS.map((g) => g.id).filter((id) => id !== 'locks'));   // the PIN's locks are opt-in

// [withProf]: also each profile's own rules ({ id: answer } as profRules; TV Home's profiles, TV Setup keeps rules per profile)
async function tcReadTv(withProf) {
  const [h, r, a] = await Promise.all([api('/api/home?pconf=1', null, true), api('/api/rules', null, true), api('/api/apps', null, true)]);
  const tv = { home: h && h.installed && h.config ? h.config : null, rules: r && !r.setup && !r.error ? r : null, apps: a && a.apps ? a.apps.map((x) => x.pkg) : null, profRules: {} };
  if (withProf && tv.rules) {
    const others = (tv.rules.profiles || []).filter((p) => p.id !== tv.rules.profile);
    (await Promise.all(others.map((p) => api('/api/rules?profile=' + encodeURIComponent(p.id), null, true)))).forEach((x, i) => { if (x && !x.error && x.profile === others[i].id) tv.profRules[others[i].id] = x; });
  }
  return tv;
}
// This TV's profiles for a bundle: [{ name, conf, rules }], the one on first; [] with one home. [tv] is tcReadTv(true)'s.
function tcProfiles(tv) {
  const list = tv.home && tv.home.profilesConf || [];
  if (list.length < 2) return [];
  const rulesOf = (id) => (tv.rules ? (id === tv.rules.profile ? tv.rules : tv.profRules[id]) || null : null);
  const all = list.map((p) => ({ name: p.name, conf: p.conf, rules: rulesOf(p.id), on: p.id === tv.home.profile }));
  return [...all.filter((p) => p.on), ...all.filter((p) => !p.on)];
}
// What the profiles part of a plan says in words (the Copy card's row, the Move card's result): '' when it holds nothing
function tcProfWords(all) {
  const names = [...new Set([...all.ph.names, ...all.pr.names])];
  return [names.length ? T('tvcopy.s_profiles', { n: names.length, names: names.join(', ') }) : '',
    all.ph.old ? T('backup.r_prof_oldhome') : '', all.ph.full.length ? T('backup.r_prof_full', { names: all.ph.full.join(', '), n: 5 }) : ''].filter(Boolean).join(' · ');
}
// One write of every planned profile home (with the main body [body]); the rules of each profile after it, by name, on a TV read again (TV Setup
// learns the new profiles from TV Home). Returns { ok, done, all } with `all` the plan made after the homes.
async function tcRunProfiles(plan, body, done) {
  const b = Object.assign({}, body);
  if (plan.ph.put.length) b.profile = { put: plan.ph.put };
  if (Object.keys(b).length) { if (!await api('/api/home', b)) return { ok: false, done }; done++; }
  return { ok: true, done };
}
const tcName = () => ($('#name') && $('#name').textContent) || '';

async function tcTake() {
  if (!tcPick.size) { toast(T('tvcopy.pick_some')); return; }
  const tv = await tcReadTv(true);
  const b = tvCopyTake([...tcPick], tv.home, tv.rules, tcName());
  if (!b.groups.length) { toast(T('tvcopy.read_failed')); return; }
  b.profiles = tvCopyTakeProfiles([...tcPick], tcProfiles(tv), tcName());                         // TV Home's profiles, by name (none with one home)
  if (b.profiles.length < 2) b.profiles = [];
  if (b.groups.length < tcPick.size) toast(T('tvcopy.some_missing'));
  tcHeld = b; tcHost = curHost; tcPlan = null; tcPin = '';
  tcDraw();
}

async function tcCheck() {
  const gen = ++tcGen;
  const tv = await tcReadTv(true);
  if (gen !== tcGen) return;                                          // the TV was switched meanwhile
  tcPlan = tcHeld.profiles && tcHeld.profiles.length ? tcPlanProf(tv) : tvCopyPlan(tcHeld, tv.home, tv.rules, tv.apps, tcPin);
  tcDraw();
}

// The plan with profiles: main's (tvCopyPlan's shape, its groups the rows) and `prof` (js/tvcopy.js tvCopyPlanAll). A row for the profiles.
function tcPlanProf(tv) {
  const all = tvCopyPlanAll(tcHeld, tcHeld.profiles, tv, tcPin);
  const plan = all.main;
  plan.prof = all;
  if (all.pr.needsPin && !plan.groups.some((g) => g.state === 'needs_pin')) plan.groups.push({ id: 'locks', state: 'needs_pin', total: 0, changes: 0, dropped: [] });
  return plan;
}
const tcAny = (plan) => tvCopyAny(plan) || !!(plan.prof && plan.prof.any);

async function tcApply() {
  if (!tcPlan || !tcAny(tcPlan)) return;
  if (!await ask(T('tvcopy.ask'), { ok: T('tvcopy.apply') })) return;
  let done = 0;
  if (tcPlan.prof) { const r = await tcRunProfiles(tcPlan.prof, tcPlan.home, 0); if (!r.ok) return; done = r.done; }
  else if (Object.keys(tcPlan.home).length) { if (!await api('/api/home', tcPlan.home)) return; done++; }
  for (const s of tcPlan.steps) { if (!await api('/api/rules', s)) { toast(T('tvcopy.stopped', { n: done })); await tcCheck(); return; } done++; }
  if (tcPlan.prof) {                                                  // the rules of each profile, on a TV read again: the homes above may have made the profiles
    const tv = await tcReadTv(true);
    const pr = tvCopyProfileRules(tcHeld.profiles, tv.rules, tv.profRules, tv.apps);
    for (const s of pr.steps) { if (!await api('/api/rules', s)) { toast(T('tvcopy.stopped', { n: done })); await tcCheck(); return; } done++; }
    if (pr.missing.length) toast(T('backup.r_prof_missing', { names: pr.missing.join(', ') }));
    else toast(T('tvcopy.done'));
  } else toast(T('tvcopy.done'));
  await tcCheck();
}

function tcSave() { return saveFile('tvcopy-' + tcHeld.date + '.json', JSON.stringify(tcHeld, null, 2)); }
async function tcOpen(f) {
  let b = null;
  try { b = tvCopyRead(JSON.parse(await f.text())); } catch (e) { b = null; }
  if (!b || !b.groups.length) { toast(T('tvcopy.bad_file')); return; }
  tcHeld = b; tcHost = null; tcPlan = null; tcPin = '';
  tcDraw();
}

function tcRowWords(r) {
  return r.state === 'change' ? T('tvcopy.s_change', { n: r.changes }) : T(TC_STATE[r.state]);
}

function tcDraw() {
  const box = $('#tvcopy'); if (!box) return;
  const file = el('input', { type: 'file', accept: '.json,application/json', hidden: true, onchange: (e) => { const f = e.target.files[0]; e.target.value = ''; if (f) tcOpen(f); } });
  const pick = UI.chips(TVCOPY_GROUPS.map((g) => ({ label: T(TC_GROUP[g.id]), on: tcPick.has(g.id), fn: (e) => {
    tcPick.has(g.id) ? tcPick.delete(g.id) : tcPick.add(g.id); e.currentTarget.classList.toggle('on', tcPick.has(g.id)); } })));
  pick.classList.add('wrap');                                         // ticks, not one choice: every group in view (a sideways row cut them at 400 px)
  const kids = [UI.note(T('tvcopy.note')), pick, UI.actions(UI.btn(T('tvcopy.take'), tcTake, 'primary'), UI.btn(T('tvcopy.open'), async () => file.click())), file];
  if (tcHeld) {
    kids.push(UI.group(T('tvcopy.held', { name: tcHeld.from || '?', date: tcHeld.date, n: tcHeld.groups.length })));
    if (tcHost !== null && tcHost === curHost) kids.push(UI.warn(T('tvcopy.same_tv')));
    else {
      if (tcPlan) {
        kids.push(UI.list(tcPlan.groups.map((r) => UI.item({ name: T(TC_GROUP[r.id]),
          sub: tcRowWords(r) + (r.dropped.length ? ' · ' + T('tvcopy.s_dropped', { apps: r.dropped.slice(0, 5).map((p) => (p === 'wall' ? T('tvcopy.wall') : appName(p))).join(', ') }) : '') }))));
        if (tcPlan.prof && tcProfWords(tcPlan.prof)) kids.push(UI.list([UI.item({ name: T('tvcopy.g_profiles'), sub: tcProfWords(tcPlan.prof) })]));
        if (tcPlan.groups.some((r) => r.state === 'needs_pin')) {
          const pin = el('input', { type: 'password', inputMode: 'numeric', autocomplete: 'new-password', placeholder: T('tvcopy.pin'), value: tcPin, maxLength: 8,
            onchange: () => { tcPin = pin.value.trim(); tcCheck(); } });
          kids.push(UI.line(pin));
        }
        if (!tcAny(tcPlan)) kids.push(UI.state(T('tvcopy.nothing')));
      }
      kids.push(UI.actions(UI.btn(T('tvcopy.check'), tcCheck), tcPlan && tcAny(tcPlan) ? UI.btn(T('tvcopy.apply'), tcApply, 'primary') : null));
    }
    kids.push(UI.actions(UI.btn(T('tvcopy.save'), async () => tcSave(), 'small'), UI.btn(T('tvcopy.forget'), async () => { tcHeld = tcPlan = null; tcDraw(); }, 'small')));
  }
  box.replaceChildren(...kids);
}
onTvChange(() => { tcPlan = null; tcGen++; tcDraw(); });             // the bundle stays: it is meant to cross to the other TV
tcDraw();
