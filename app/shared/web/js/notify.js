// A message on the TV: a small card in a corner over whatever is playing (TV Setup draws it: Notify.kt, NotifyLayer.kt). The
// corner and how long it stays are remembered on this page. The numbers are clamped the way Notify.kt clamps them, so the
// chips and a scene's step say the same thing as the TV does (tests/notify.test.js keeps the two in step).
const NOTIFY_CORNERS = [['top-left'], ['top-right'], ['bottom-left'], ['bottom-right']];
// the words of a corner, looked up when they are shown (the language is known by then; tests/notify.test.js runs this file without T)
const notifyCornerName = (v) => ({ 'top-left': T('notify.top_left'), 'top-right': T('notify.top_right'), 'bottom-left': T('notify.bottom_left'), 'bottom-right': T('notify.bottom_right') })[v];
const NOTIFY_SECONDS = [3, 5, 10, 30];
const NOTIFY_WHEN = [0, 600, 1200, 3600];                            // show now, or in 10 min / 20 min / 1 h (seconds; TV Setup keeps it: Notify.MAX_DELAY)
const notifyWhenLabel = (s) => s === 0 ? T('notify.when_now') : s === 3600 ? T('notify.in_hour') : T('notify.in_min', { n: s / 60 });
const notifyAtText = (s, now = Date.now()) => new Date(now + s * 1000).toLocaleTimeString([], { hour: '2-digit', minute: '2-digit' });
const NOTIFY_CORNER = 'top-right', NOTIFY_SECOND = 5;                // the defaults

const notifyCorner = (v) => NOTIFY_CORNERS.some((c) => c[0] === v) ? v : NOTIFY_CORNER;
const notifySeconds = (v) => {
  const n = typeof v === 'number' || (typeof v === 'string' && v.trim() !== '') ? Number(v) : NaN;   // as Notify.seconds: anything else is the default
  return Number.isFinite(n) ? Math.min(60, Math.max(1, Math.round(n))) : NOTIFY_SECOND; };

function notifyPrefs() {
  let o = null;
  try { o = JSON.parse(localStorage.getItem('notify')); } catch {}
  const s = notifySeconds(o && o.seconds);
  return { corner: notifyCorner(o && o.corner), seconds: NOTIFY_SECONDS.includes(s) ? s : NOTIFY_SECOND, speak: !!(o && o.speak === true) };   // only the chips' lengths come back; read aloud is off until chosen
}
function notifySave(p) { try { localStorage.setItem('notify', JSON.stringify({ corner: p.corner, seconds: p.seconds, speak: !!p.speak })); } catch {} }
// why the TV showed the message but did not read it (TV Setup's answer: "noengine", or "nolang" with the language); '' when it did
const notifySpeakWhy = (r) => !r || !r.speak ? '' : r.speak === 'nolang' ? T('notify.speak_nolang', { lang: r.lang || '' }) : T('notify.speak_noengine');

// what families send most, one tap instead of typing; the last ones sent from this page come first
const NOTIFY_READY = ['notify.ready_dinner', 'notify.ready_call', 'notify.ready_home', 'notify.ready_medicine', 'notify.ready_homework', 'notify.ready_bed'];
const NOTIFY_RECENT = 4;
function notifyRecent() { try { const a = JSON.parse(localStorage.getItem('notifyrecent')); return Array.isArray(a) ? a.filter((x) => typeof x === 'string' && x.trim()).slice(0, NOTIFY_RECENT) : []; } catch { return []; } }
function notifyKeep(text, ready = []) {                               // a ready one is there anyway
  if (!text || ready.includes(text)) return;
  try { localStorage.setItem('notifyrecent', JSON.stringify([text, ...notifyRecent().filter((x) => x !== text)].slice(0, NOTIFY_RECENT))); } catch {}
}

// A recorded message: MediaRecorder's file goes to the TV as it is (Opus or AAC; TV Setup's player tells which). A page over plain
// http has no microphone (the TV's web page): the Telegram bot does the same from any phone, and the dialog says so.
const NOTIFY_VOICE_S = 60;
const notifyCanRecord = () => !!(window.isSecureContext && window.MediaRecorder && navigator.mediaDevices && navigator.mediaDevices.getUserMedia);
const notifyClock = (s) => Math.floor(s / 60) + ':' + String(Math.floor(s % 60)).padStart(2, '0');
function notifyVoice(onChange) {
  const box = el('div', { className: 'group' });
  let rec = null, blob = null, url = '', timer = 0, asking = false, closed = false;
  const drop = () => { if (url) URL.revokeObjectURL(url); url = ''; blob = null; };
  const start = async () => {
    if (asking || rec) return; asking = true;
    let mic;
    try { mic = await navigator.mediaDevices.getUserMedia({ audio: { channelCount: 1, echoCancellation: true, noiseSuppression: true } }); }
    catch (e) { toast(T(e && e.name === 'NotAllowedError' ? 'notify.mic_denied' : 'notify.mic_none')); return; }
    finally { asking = false; }
    const off = () => mic.getTracks().forEach((t) => t.stop());
    if (closed) return off();
    try {
      const mimeType = ['audio/webm;codecs=opus', 'audio/ogg;codecs=opus', 'audio/mp4'].find((m) => MediaRecorder.isTypeSupported(m));
      rec = new MediaRecorder(mic, { ...(mimeType ? { mimeType } : {}), audioBitsPerSecond: 32000 });
    } catch { off(); toast(T('notify.mic_none')); return; }
    const parts = [], r = rec, t0 = performance.now();
    r.ondataavailable = (e) => { if (e.data.size) parts.push(e.data); };
    r.onstop = () => {
      clearInterval(timer); off(); rec = null;
      if (closed) return;
      drop();
      if (parts.length && performance.now() - t0 > 500) { blob = new Blob(parts, { type: r.mimeType }); url = URL.createObjectURL(blob); }   // a slip of the finger is no message
      draw();
    };
    r.start(); draw();
    timer = setInterval(() => {
      const s = (performance.now() - t0) / 1000;
      const b = box.querySelector('.recording'); if (b) b.textContent = '⏹ ' + T('notify.voice_stop', { time: notifyClock(s) });
      if (s >= NOTIFY_VOICE_S) stop();
    }, 250);
  };
  const stop = () => { if (rec && rec.state !== 'inactive') rec.stop(); };
  const draw = () => {
    box.replaceChildren(el('h3', { textContent: T('notify.voice') }), ...(
      !notifyCanRecord() ? [UI.note(T('notify.voice_telegram'))]
      : rec ? [el('div', { className: 'actions' }, el('button', { className: 'danger recording', textContent: '⏹ ' + T('notify.voice_stop', { time: '0:00' }), onclick: stop }))]
      : blob ? [el('audio', { controls: true, src: url }), el('div', { className: 'actions' },
          el('button', { textContent: '🗑 ' + T('notify.voice_delete'), onclick: () => { drop(); draw(); } }), el('button', { textContent: '🎤 ' + T('notify.voice_again'), onclick: start }))]
      : [el('div', { className: 'actions' }, el('button', { textContent: '🎤 ' + T('notify.voice_record'), onclick: start })), UI.note(T('notify.voice_note'))]));
    onChange();
  };
  return { box, draw, recording: () => !!rec, has: () => !!blob, close: () => { closed = true; clearInterval(timer); stop(); drop(); },
    data: () => new Promise((ok, no) => { const f = new FileReader(); f.onload = () => ok(String(f.result).split(',').pop()); f.onerror = () => no(f.error); f.readAsDataURL(blob); }) };
}

async function notifyDialog() {
  if (await needAdbSoon()) return;
  if (!await setupFor('notify')) return;                              // TV Setup draws the card (SetupNeed "notify"): asked to update first
  const p = notifyPrefs();
  const title = el('input', { placeholder: T('notify.title_optional'), maxLength: 60, spellcheck: false, 'aria-label': T('notify.title') });
  const text = el('textarea', { placeholder: T('notify.short_message'), rows: 3, maxLength: 300, 'aria-label': T('notify.text') });
  const ready = NOTIFY_READY.map((id) => T(id));
  const phrases = UI.chips([...new Set([...notifyRecent(), ...ready])].map((t) => ({ label: t.length > 40 ? t.slice(0, 39) + '…' : t, title: t, fn: () => { text.value = t; text.focus(); } })));
  let later = 0;                                                     // not remembered: a message goes now unless this one is a reminder
  const when = el('div'), corners = el('div'), secs = el('div'), aloud = el('div');
  const draw = () => {
    when.replaceChildren(UI.chips(NOTIFY_WHEN.map((n) => ({ label: notifyWhenLabel(n), on: later === n, fn: () => { later = n; draw(); } }))));
    corners.replaceChildren(UI.chips(NOTIFY_CORNERS.map(([v]) => ({ label: notifyCornerName(v), on: p.corner === v, fn: () => { p.corner = v; draw(); } }))));
    corners.firstChild.classList.add('two');                        // 2 x 2 like the screen's corners: four in a row wrap one alone on a phone
    secs.replaceChildren(UI.chips(NOTIFY_SECONDS.map((n) => ({ label: T('notify.seconds_n', { n }), on: p.seconds === n, fn: () => { p.seconds = n; draw(); } }))));
    aloud.replaceChildren(UI.chips([[false, 'notify.speak_no'], [true, 'notify.speak_yes']].map(([v, id]) => ({ label: T(id), on: p.speak === v, fn: () => { p.speak = v; draw(); } }))));
  };
  draw();
  const stays = UI.group(T('notify.stays_for'), secs), read = UI.group(T('notify.read_aloud'), aloud);
  const voice = notifyVoice(() => { stays.hidden = read.hidden = voice.has(); });   // with a voice the card stays until it was heard, and nothing is read over it
  let sending = false;                                              // Ctrl+Enter beside the button, or twice: one message
  const send = async () => {
    if (sending) return; sending = true;
    try { await sendNow(); } finally { sending = false; }
  };
  const sendNow = async () => {
    if (voice.recording()) { toast(T('notify.voice_stop_first')); return; }
    if (!voice.has() && !title.value.trim() && !text.value.trim()) { toast(T('notify.type_something')); text.focus(); return; }
    if (voice.has() && !await setupFor('voicemsg')) return;
    if (!voice.has() && p.speak && !await setupFor('speak')) return;                // an older TV Setup would only show it: asked to update first
    if (later && !await setupFor('notifylater')) return;           // an older TV Setup would show it at once: asked to update first
    notifySave(p);
    const r = await api('/api/notify', { title: title.value.trim(), text: text.value.trim(), corner: p.corner, seconds: p.seconds, ...(later ? { delay: later } : {}), ...(voice.has() ? { audio: await voice.data() } : p.speak ? { speak: true, lang: LANG } : {}) });   // lang: the voice for the words you wrote
    if (r) { notifyKeep(text.value.trim(), ready); toast(later ? T('notify.reminder_set', { time: notifyAtText(later) }) : notifySpeakWhy(r) || T('notify.sent')); d.close(); }
  };
  title.addEventListener('keydown', (e) => { if (e.key === 'Enter') { e.preventDefault(); text.focus(); } });
  text.addEventListener('keydown', (e) => { if (e.key === 'Enter' && (e.ctrlKey || e.metaKey)) { e.preventDefault(); send(); } });
  const d = el('dialog', { className: 'ask' }, el('div', { className: 'card' },
    UI.head(T('notify.dialog_title'), el('button', { className: 'small iconbtn', textContent: '✕', title: T('common.close'), 'aria-label': T('common.close'), onclick: () => d.close() })),
    title, text, phrases, voice.box,
    UI.group(T('notify.when'), when), UI.group(T('notify.screen_corner'), corners), stays, read,
    UI.actions(el('button', { textContent: T('common.cancel'), onclick: () => d.close() }), UI.btn('📤 ' + T('notify.send'), send, 'primary'))));
  voice.draw();
  d.addEventListener('close', () => { voice.close(); d.remove(); });
  document.body.append(d); d.showModal(); text.focus();
}
