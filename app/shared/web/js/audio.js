// 🔊 Where the TV's sound plays (AudioOut.kt, /api/sound/out): the outputs the TV reports, a tap sends the sound there. The button to the
// TV's own sound screen is always there, for a TV where switching does not work (its Android does not let ADB switch, or a box that says no).
const AUDIO_ICON = { speaker: 'tv', hdmi: 'plug', arc: 'plug', earc: 'plug', optical: 'zap', line: 'plug', headphones: 'headphones', bluetooth: 'bluetooth', ble: 'bluetooth', usb: 'usb' };
const audioKind = (t) => ({ speaker: T('audio.t_speaker'), hdmi: T('audio.t_hdmi'), arc: T('audio.t_arc'), earc: T('audio.t_earc'), optical: T('audio.t_optical'), line: T('audio.t_line'),
  headphones: T('audio.t_headphones'), bluetooth: T('audio.t_bluetooth'), ble: T('audio.t_bluetooth'), usb: T('audio.t_usb') })[t] || t;

async function audioOpen() {
  const from = menuTake(T('audio.title'));                                // opened from Tools: Back goes there, as the menus do
  if (await needAdbSoon()) return;
  const now = await api('/api/sound/out'); if (!now) return;               // not quiet: a TV that does not answer is said
  let s = now, busy = false;
  const list = el('div', { className: 'audiolist' });
  const note = el('p', { className: 'note' });
  const set = async (id) => {
    if (busy) return;
    busy = true; list.classList.add('busy');
    const r = await api('/api/sound/out', { id });                         // the same list again, with the new one marked
    busy = false; list.classList.remove('busy');
    if (r) { s = r; draw(); return; }
    const again = await api('/api/sound/out', null, true);               // refused or gone: show what the TV has now, not the old list
    if (again) { s = again; draw(); }
  };
  const row = (id, icon, name, sub, on) => el('button', { type: 'button', className: 'mitem' + (on ? ' on' : ''), onclick: () => set(id) },
    el('span', { className: 'mi', innerHTML: '<svg class="ic" aria-hidden="true"><use href="#i-' + icon + '"/></svg>' }),
    el('span', { className: 'mt' }, el('b', { textContent: name }), sub ? el('small', { textContent: sub }) : null),
    el('span', { className: 'mgo', textContent: on ? '✓' : '' }));
  function draw() {
    const can = s.can, outs = s.outputs;
    const any = outs.some((o) => o.on);
    const own = (n) => outs.filter((o) => o.name === n).length > 1 || outs.some((o) => o.type === 'speaker' && o.name === n);   // the TV's own model on every built-in output (BRAVIA: 3 rows of it): says nothing
    const alike = (o) => outs.filter((x) => audioKind(x.type) === audioKind(o.type)).length > 1;   // two rows with one label: tell them apart
    const sub = (o) => { const k = audioKind(o.type), n = o.name && o.name !== k ? o.name : '';
      if (!alike(o)) return n && !own(n) ? n : '';
      const same = outs.filter((x) => audioKind(x.type) === k && x.name === o.name).length > 1;
      return [n, same ? '#' + o.id : ''].filter(Boolean).join(' · '); };
    list.replaceChildren(...(can && outs.length ? [row(0, 'sparkle', T('audio.auto'), '', !any)] : []),
      ...outs.map((o) => row(o.id, AUDIO_ICON[o.type] || 'headphones', audioKind(o.type), sub(o), can && o.on)));
    list.querySelectorAll('button').forEach((b) => { b.disabled = !can; });
    note.textContent = !outs.length ? T('audio.empty') : can ? '' : T('audio.old');
    note.hidden = !note.textContent;
  }
  const d = el('dialog', { className: 'ask menu' }, el('div', { className: 'card' },
    el('div', { className: 'card-head' }, el('h2', { textContent: T('audio.title') }), el('div', { className: 'tools' },
      from ? el('button', { className: 'small', textContent: T('common.back'), onclick: () => { d.close(); from(); } }) : null,
      el('button', { className: 'small iconbtn', textContent: '✕', title: T('common.close'), 'aria-label': T('common.close'), onclick: () => d.close() }))),
    list, note,
    el('div', { className: 'actions' }, el('button', { textContent: T('audio.settings'), onclick: async () => { const r = await api('/api/sound/out', { settings: true }); if (r && r.ok) d.close(); else if (r) toast(T('errors.audio_refused')); } }))));
  d.addEventListener('close', () => d.remove());
  if (from) d.addEventListener('cancel', (e) => { e.preventDefault(); d.close(); from(); });   // Esc: back one step
  draw();
  document.body.append(d); d.showModal();
}
