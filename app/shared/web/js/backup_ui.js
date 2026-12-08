// 🧳 Move to a new TV (the TV tab's card, next to "Copy settings"): one file for what the other cards keep apart. Taking reads each
// part through the route its own card uses (/api/home, /api/rules, /api/scenes, /api/channels/export, and /api/backup for the
// TV's own: the apps turned off, the apps installed); restoring shows what the file holds, the person ticks what to restore, and
// each part goes back through the same route (a part that fails says so, the rest go on). The file's logic is js/backup.js.
let bkFile = null, bkRes = {}, bkTodo = null, bkGen = 0, bkBusy = false;
const bkPick = new Set();
const BK_WORDS = { home: 'backup.p_home', rules: 'backup.p_rules', scenes: 'backup.p_scenes', channels: 'backup.p_channels', optimize: 'backup.p_optimize' };

async function bkTake() {
  const [t, s, c, tv] = await Promise.all([tcReadTv(true), api('/api/scenes', null, true), api('/api/channels/export', null, true), api('/api/backup', null, true)]);
  const h = t.home && { installed: true, config: t.home }, rules = t.rules;
  const profiles = tcProfiles(t);                                     // TV Home's profiles, the one on first: each one's home and rules, taken by name
  const o = { model: tv && tv.model || '', name: tcName(), made: new Date().toISOString(), tv, profiles,
    home: h && h.installed && h.config ? h.config : null, rules,
    scenes: s && Array.isArray(s.scenes) ? s.scenes : null, channels: c && !c.error ? c : null };
  const file = backupBuild(o);
  if (!Object.keys(file.parts).length) { toast(T('backup.read_failed')); return; }
  if (Object.keys(file.parts).length < 6) toast(T('backup.some_missing'));
  await saveFile(backupFileName(o.model || o.name, o.made), JSON.stringify(file, null, 2));
  toast(T('backup.saved'));
}

async function bkOpen(f) {
  let b = null;
  try { b = backupRead(JSON.parse(await f.text())); } catch (e) { b = null; }
  if (!b) { toast(T('backup.bad_file')); return; }
  bkFile = b; bkRes = {}; bkTodo = null; bkPick.clear();
  backupSummary(b).forEach((p) => { if (p.id !== 'apps') bkPick.add(p.id); });
  bkDraw(); bkLoadTodo();
}

// the apps of the file that this TV lacks, each with the way to get it
async function bkLoadTodo() {
  const gen = ++bkGen;
  if (!bkFile || !bkFile.parts.apps) return;
  const [tv, cat] = await Promise.all([tcReadTv(), api('/api/tvapps', null, true)]);
  if (gen !== bkGen) return;
  bkTodo = backupAppsTodo(bkFile.parts.apps, tv.apps, cat && cat.apps);
  bkDraw();
}

const bkOk = (text) => ({ ok: true, text });
const bkNo = (text) => ({ ok: false, text });
const bkJoin = (...a) => a.filter(Boolean).join(' · ');

// Home and rules: TV Home's profiles go by NAME (the home part makes a profile the new TV lacks, then the rules part finds it: parts are
// restored in this order). The TV's own keys, the PIN, sleep timer, idle and memory stay main's. One this TV cannot take is said in words.
async function bkDo(id) {
  const p = bkFile.parts[id];
  if (id === 'home' || id === 'rules') {
    const tv = await tcReadTv(true);
    if (id === 'rules' && !await setupFor('rules')) return bkNo(T('backup.f_setup'));
    const ents = backupEntries(bkFile, [id]);
    const all = tvCopyPlanAll(backupBundle(bkFile, id), ents, tv, '');
    const plan = all.main;
    if (plan.groups.some((g) => g.state === 'needs_home')) return bkNo(T('backup.f_home'));
    if (plan.groups.some((g) => g.state === 'needs_setup')) return bkNo(T('backup.f_setup'));
    const pin = plan.groups.some((g) => g.state === 'needs_pin') || all.pr.needsPin ? T('backup.r_pin') : '';
    const left = plan.groups.reduce((n, g) => n + g.dropped.length, 0) + all.ph.dropped.length;
    const leftWords = left ? T('backup.r_left', { n: left }) : '';
    const profWords = id === 'home' ? [all.ph.old ? T('backup.r_prof_oldhome') : '', all.ph.full.length ? T('backup.r_prof_full', { names: all.ph.full.join(', '), n: 5 }) : ''].filter(Boolean).join(' · ')
      : all.pr.missing.length ? T('backup.r_prof_missing', { names: all.pr.missing.join(', ') }) : '';
    const steps = plan.steps.concat(all.pr.steps);
    if (!all.any) return bkOk(bkJoin(T('backup.r_same'), leftWords, pin, profWords));
    let done = 0;
    const body = Object.assign({}, plan.home);
    if (all.ph.put.length) body.profile = { put: all.ph.put };
    if (Object.keys(body).length) { if (!await api('/api/home', body)) return bkNo(T('backup.f_failed')); done++; }
    for (const s of steps) { if (!await api('/api/rules', s)) return bkNo(T('backup.f_stopped', { n: done })); done++; }
    const changed = plan.groups.reduce((n, g) => n + g.changes, 0) + all.ph.names.length + all.pr.steps.length + (all.rulesByName ? plan.steps.length : 0);
    return bkOk(bkJoin(T('backup.r_changed', { n: changed }), leftWords, pin, profWords));
  }
  if (id === 'scenes') {
    const cur = await api('/api/scenes', null, true);
    if (!cur) return bkNo(T('backup.f_failed'));
    const r = await api('/api/scenes', { scenes: backupMergeScenes(cur.scenes, p) });
    return r ? bkOk(T('backup.r_scenes', { n: (r.scenes || []).length })) : bkNo(T('backup.f_failed'));
  }
  if (id === 'channels') {
    const r = await api('/api/channels/import', { mode: 'merge', doc: p });
    const i = r && r.imported;
    return i && i.ok ? bkOk(T('backup.r_channels', { n: i.added || 0 })) : bkNo(T('backup.f_failed'));
  }
  if (id === 'optimize') {
    const r = await api('/api/backup/restore', { optimize: p });
    if (!r) return bkNo(T('backup.f_failed'));
    const skip = (r.missing || []).length + (r.kept || []).length + (r.failed || []).length;
    return bkOk(bkJoin(T('backup.r_opt', { n: r.done || 0 }), skip ? T('backup.r_skip', { n: skip }) : ''));
  }
  return bkNo(T('backup.f_failed'));
}

async function bkRestore() {
  const ids = BACKUP_PARTS.filter((id) => bkFile.parts[id] && bkPick.has(id));
  if (!ids.length) { toast(T('backup.pick_some')); return; }
  if (!await ask(T('backup.ask'), { ok: T('backup.restore') })) return;
  bkBusy = true; bkRes = {};
  for (const id of ids) {                                             // one part failing never stops the others
    try { bkRes[id] = await bkDo(id); } catch (e) { bkRes[id] = bkNo(friendly(e && e.message)); }
    bkDraw();
  }
  bkBusy = false; bkDraw(); bkLoadTodo();
}

function bkDraw() {
  const box = $('#backup'); if (!box) return;
  const file = el('input', { type: 'file', accept: '.json,application/json', hidden: true, onchange: (e) => { const f = e.target.files[0]; e.target.value = ''; if (f) bkOpen(f); } });
  const kids = [UI.note(T('backup.note')), UI.actions(UI.btn(T('backup.save'), bkTake, 'primary'), UI.btn(T('backup.open'), async () => file.click())), file];
  if (bkFile) {
    const sum = backupSummary(bkFile).filter((p) => p.id !== 'apps');
    kids.push(UI.group(T('backup.held', { name: bkFile.from.name || bkFile.from.model || '?', date: bkFile.made.slice(0, 10) })));
    const pick = UI.chips(sum.map((p) => ({ label: T(BK_WORDS[p.id]), on: bkPick.has(p.id), disabled: bkBusy,
      fn: (e) => { bkPick.has(p.id) ? bkPick.delete(p.id) : bkPick.add(p.id); e.currentTarget.classList.toggle('on', bkPick.has(p.id)); } })));
    pick.classList.add('wrap');                                       // ticks, not one choice: every part in view (a sideways row hid the third at 1100 px)
    kids.push(pick);
    kids.push(UI.list(sum.map((p) => {
      const r = bkRes[p.id];
      return UI.item({ name: T(BK_WORDS[p.id]), sub: r ? (r.ok ? '✓ ' : '✗ ') + r.text : T('backup.count', { n: p.n }) });
    })));
    if (sum.length) kids.push(UI.actions(UI.btn(T('backup.restore'), bkRestore, 'primary')));
    if (bkFile.parts.apps) {
      kids.push(UI.group(T('backup.apps_h'), UI.note(T('backup.apps_note'))));
      kids.push(!bkTodo ? UI.empty('…') : UI.list(bkTodo.map((a) => UI.item({ name: a.label, sub: a.pkg,
        acts: [a.how === 'tvapps' ? UI.btn(T('backup.apps_tvapps'), () => tvappsInstall({ id: a.id, name: a.name }), 'small') : UI.btn(T('backup.apps_store'), async () => storePage(a.pkg), 'small')] })), T('backup.apps_none')));
    }
    kids.push(UI.actions(UI.btn(T('backup.forget'), async () => { bkFile = bkTodo = null; bkRes = {}; bkGen++; bkDraw(); }, 'small')));
  }
  box.replaceChildren(...kids);
}
onTvChange(() => { bkTodo = null; bkRes = {}; bkGen++; bkDraw(); bkLoadTodo(); });   // the file stays: it is meant to cross to the other TV
bkDraw();

// 📦 To another TV holds two ways (the user, 2026-11-16: two cards for one job confused): the whole TV through a file (above), or
// some settings straight across (js/tvcopy_ui.js); the choice shows one, and is kept in this browser only.
function moveWay(v) {
  for (const b of document.querySelectorAll('#moveway button')) { b.classList.toggle('on', b.dataset.v === v); b.setAttribute('aria-selected', b.dataset.v === v); }
  put('#backup', 'hidden', v !== 'backup'); put('#tvcopy', 'hidden', v !== 'tvcopy');
}
document.querySelectorAll('#moveway button').forEach((b) => b.addEventListener('click', () => {
  moveWay(b.dataset.v); try { localStorage.setItem('moveway', b.dataset.v); } catch {}
}));
try { if (localStorage.getItem('moveway') === 'tvcopy') moveWay('tvcopy'); } catch {}
