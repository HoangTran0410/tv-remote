// 📹 A video or a camera in a box over the TV (Video.kt, VideoLayer in TV Setup): moved and resized while it plays.
// The stage is the TV's screen in small: the box is dragged, its corner resizes it, the arrows move it; x, y = the box's centre and
// s = its width, 0..10000 of the screen (VideoLayer keeps it whole on the screen, the page does the same so both look alike).
// rot turns the picture clockwise (0, 90, 180, 270): a phone's upright video lies across the TV; the box takes the turned shape.
const VB = { x: 7300, y: 7000, s: 4000, aspect: 16 / 9, rot: 0 };
let vbCam = null;                                                     // the camera being sent: { stop() }

const vbPlace = () => ({ x: Math.round(VB.x), y: Math.round(VB.y), s: Math.round(VB.s), rot: VB.rot });   // rot: an older TV Setup ignores it
const vbShape = () => VB.rot % 180 ? 1 / VB.aspect : VB.aspect;      // width / height of the box
const vbCanSound = () => !!(window.AudioContext && window.AudioWorkletNode);
const vbSoundOn = () => { try { return localStorage.getItem('vbsound') === '1'; } catch { return false; } };   // the camera's sound: off until chosen
const vbCanCam = () => !!(window.isSecureContext && window.VideoEncoder && window.VideoFrame && navigator.mediaDevices && navigator.mediaDevices.getUserMedia);

function vbFit() {                                                    // the box inside the stage (16:9), its height from the video's shape
  VB.s = Math.max(800, Math.min(10000, VB.s));
  let h = VB.s * (16 / 9) / vbShape();
  if (h > 10000) { h = 10000; VB.s = h * vbShape() / (16 / 9); }
  VB.x = Math.max(VB.s / 2, Math.min(10000 - VB.s / 2, VB.x));
  VB.y = Math.max(h / 2, Math.min(10000 - h / 2, VB.y));
  return h;
}

async function videoOpen() {
  if (await needAdbSoon() || !await setupFor('video')) return;
  let st = await api('/api/videobox', { o: 'q' }); if (!st) return;
  if (st.shown) { VB.x = st.x; VB.y = st.y; VB.s = st.s; if (st.aspect > 0) VB.aspect = st.aspect; if (st.rot >= 0) VB.rot = st.rot; }

  const prev = el('video', { muted: true, playsInline: true, loop: true, autoplay: true });
  prev.muted = true;
  prev.poster = 'data:image/gif;base64,R0lGODlhAQABAAAAACH5BAEKAAEALAAAAAABAAEAAAICTAEAOw==';   // no ▶ of the WebView's own on an empty box
  const grip = el('span', { className: 'vgrip', ariaHidden: 'true' });
  const box = el('div', { className: 'vbox', tabIndex: 0, role: 'group', ariaLabel: T('vbox.box'), title: T('vbox.box_tip') }, prev, grip);
  const stage = el('div', { className: 'vstage' }, box);
  const say = el('p', { className: 'state' });
  const input = el('input', { type: 'file', accept: 'video/*', hidden: true });
  const pick = el('label', { className: 'linkbtn filebtn' }, input, el('span', { textContent: '🎞️ ' + T('vbox.file') }));
  const cam = el('button', { type: 'button', textContent: '📷 ' + T('vbox.camera'), onclick: () => vbCam ? camStop() : camStart() });
  const liveIn = el('input', { type: 'file', accept: 'video/*', hidden: true });
  const live = el('label', { className: 'linkbtn filebtn', title: T('vbox.live_tip') }, liveIn, el('span', { textContent: '⚡ ' + T('vbox.live') }));
  const turn = el('button', { type: 'button', className: 'vturn', title: T('vbox.rotate_tip'), ariaLabel: T('vbox.rotate'), onclick: async () => {
    if (st.rot === undefined && !await setupFor('videorot')) return;   // an older TV Setup would leave the picture as it is
    VB.rot = (VB.rot + 90) % 360; draw(); move();
  } }, '↷ ', el('span', { className: 'lbl', textContent: T('vbox.rotate') }));   // the word goes on a narrow phone (remote.css)
  const sound = el('button', { type: 'button', onclick: async () => {
    const on = !vbSoundOn();
    if (on && !await setupFor('videoaudio')) return;                  // an older TV Setup would take the sound for picture
    try { localStorage.setItem('vbsound', on ? '1' : '0'); } catch {}
    if (vbCam && !vbCam.file) camStart(); else draw();                // the camera starts again with the microphone, or without it; a file played here keeps going
  } });
  const flip = el('button', { type: 'button', className: 'small', textContent: '🔄 ' + T('vbox.flip'), hidden: true, onclick: () => { facing = facing === 'user' ? 'environment' : 'user'; camStart(); } });
  const playb = el('button', { type: 'button', onclick: () => {
    if (vbCam && vbCam.file) { if (prev.paused) prev.play().catch(() => {}); else prev.pause(); draw(); return; }   // played here: the TV shows what this copy shows
    op({ o: st.playing ? 'pause' : 'play' });
  } });
  const muteb = el('button', { type: 'button', onclick: () => op({ o: 'mute', on: !st.muted }) });
  const stopb = el('button', { type: 'button', className: 'danger', textContent: '⏹ ' + T('vbox.stop'), onclick: async () => { camStop(); await op({ o: 'close' }); prev.removeAttribute('src'); prev.srcObject = null; } });
  let facing = 'user', url = '';
  if (!vbCanCam()) { cam.disabled = true; cam.title = T('vbox.cam_no'); }
  live.hidden = !vbCanCam();                                          // the same encoder as the camera: without it only Choose video
  if (!vbCanCam()) { sound.disabled = true; sound.title = T('vbox.cam_no'); }

  let upMsg = '';                                                     // a chosen file on its way to the TV: how far it is
  function draw() {
    const h = vbFit();
    box.style.left = (VB.x - VB.s / 2) / 100 + '%'; box.style.top = (VB.y - h / 2) / 100 + '%';
    box.style.width = VB.s / 100 + '%'; box.style.height = h / 100 + '%';
    const side = VB.rot % 180 !== 0, k = vbShape();                   // the small copy turned like the TV's: laid out unturned, then turned about its centre
    prev.style.width = side ? 100 / k + '%' : ''; prev.style.height = side ? 100 * k + '%' : '';
    prev.style.transform = VB.rot ? 'translate(-50%, -50%) rotate(' + VB.rot + 'deg)' : '';
    prev.classList.toggle('turned', !!VB.rot);
    box.classList.toggle('on', !!st.shown);
    put(prev, 'hidden', !prev.src && !prev.srcObject);
    const file = st.shown && !st.live, fromHere = vbCam && vbCam.file;
    put(playb, 'hidden', !file && !fromHere); put(muteb, 'hidden', !file); stopb.disabled = !st.shown && !vbCam;
    const playing = fromHere ? !prev.paused : st.playing;
    playb.textContent = playing ? '⏸ ' + T('vbox.pause') : '▶ ' + T('vbox.play');
    muteb.textContent = st.muted ? '🔇 ' + T('vbox.sound_on') : '🔊 ' + T('vbox.sound_off');
    cam.textContent = vbCam && !fromHere ? '⏹ ' + T('vbox.camera_stop') : '📷 ' + T('vbox.camera');
    put(flip, 'hidden', !vbCam || fromHere);
    put(sound, 'hidden', !vbCanSound() || fromHere);                   // a file played here sends its own sound; the button is the microphone's
    const snd = vbSoundOn() && vbCanSound();
    sound.textContent = (snd ? '🔊 ' : '🔇 ') + T('vbox.cam_sound'); sound.classList.toggle('on', snd); sound.setAttribute('aria-pressed', snd);
    if (!sound.disabled) sound.title = T(snd ? 'vbox.cam_sound_on' : 'vbox.cam_sound_off');
    say.textContent = st.err ? friendly(st.err) : upMsg && !vbCam ? upMsg : fromHere ? T('vbox.live_on') : vbCam ? T(st.nomic ? 'vbox.cam_nomic' : 'vbox.cam_on') : !st.shown ? '' : st.playing ? T('vbox.on_tv') : T('vbox.paused');
    if (file && !fromHere && prev.src) { if (st.playing) prev.play().catch(() => {}); else prev.pause(); }   // the small copy follows the TV
    say.classList.toggle('bad', !!st.err);
  }
  async function op(o) {
    const r = await api('/api/videobox', o); if (!r) return null;
    st = r; if (r.aspect > 0 && !prev.videoWidth) VB.aspect = r.aspect; if (r.rot >= 0) VB.rot = r.rot; draw(); return r;   // the TV answers a new file with the last one's shape until it has read it: the copy here knows
  }
  let moving = 0, sending = false, again = false;                     // the box's place: its newest one, one request at a time
  function move() {
    if (!st.shown) return;
    clearTimeout(moving);
    moving = setTimeout(async () => {
      if (sending) { again = true; return; }
      sending = true;
      try { const r = await api('/api/videobox', { o: 'move', ...vbPlace() }, true); if (r) st = r; } finally { sending = false; }
      if (again) { again = false; move(); }
    }, 60);
  }

  // drag the box to move it, its corner to resize it (the top left corner stays)
  box.addEventListener('pointerdown', (e) => {
    e.preventDefault(); box.focus(); box.setPointerCapture(e.pointerId);
    const r = stage.getBoundingClientRect(), sx = e.clientX, sy = e.clientY, x0 = VB.x, y0 = VB.y, s0 = VB.s, h0 = vbFit();
    const left = x0 - s0 / 2, top = y0 - h0 / 2, sizing = e.target === grip;
    const onMove = (m) => {
      const dx = (m.clientX - sx) / r.width * 10000, dy = (m.clientY - sy) / r.height * 10000;
      if (sizing) { VB.s = s0 + Math.max(dx, dy * vbShape() / (16 / 9)); const h = VB.s * (16 / 9) / vbShape(); VB.x = left + VB.s / 2; VB.y = top + h / 2; }
      else { VB.x = x0 + dx; VB.y = y0 + dy; }
      draw(); move();
    };
    const up = () => { box.removeEventListener('pointermove', onMove); box.removeEventListener('pointerup', up); box.removeEventListener('pointercancel', up); };
    box.addEventListener('pointermove', onMove); box.addEventListener('pointerup', up); box.addEventListener('pointercancel', up);
  });
  box.addEventListener('keydown', (e) => {                            // arrows move it, + and - resize it (a TV's D-pad, a keyboard)
    const step = 300, k = e.key;
    if (k === 'ArrowLeft') VB.x -= step; else if (k === 'ArrowRight') VB.x += step;
    else if (k === 'ArrowUp') VB.y -= step; else if (k === 'ArrowDown') VB.y += step;
    else if (k === '+' || k === '=') VB.s += 500; else if (k === '-') VB.s -= 500;
    else return;
    e.preventDefault(); draw(); move();
  });

  input.addEventListener('change', () => {
    const f = input.files[0]; input.value = ''; if (!f) return;
    camStop();
    if (url) URL.revokeObjectURL(url);
    url = URL.createObjectURL(f); prev.srcObject = null; prev.src = url;
    prev.onloadedmetadata = () => { if (prev.videoWidth && prev.videoHeight) { VB.aspect = prev.videoWidth / prev.videoHeight; draw(); } };
    upMsg = T('vbox.sending'); draw();
    upload(f, 'file', '/sdcard/Download', async (j) => {
      const p = /^saved (.+)$/.exec(j.msg || '');
      upMsg = T('vbox.starting'); draw();
      try { await op({ o: 'file', path: j.dest || (p ? p[1] : '/sdcard/Download/' + f.name), sent: true, ...vbPlace() }); } finally { upMsg = ''; draw(); }
    }, undefined, (part) => { upMsg = T('vbox.sending') + ' ' + Math.floor(part * 100) + '%'; if (d.open) draw(); });
  });

  function camStop() { if (vbCam) { vbCam.stop(); vbCam = null; } draw(); }
  // Play now: the file plays in this page and goes to the TV as the camera does, frame by frame; no wait for 259 MB over 4G
  // (the user 2026-12-01), but the page must stay open
  liveIn.addEventListener('change', () => {
    const f = liveIn.files[0]; liveIn.value = ''; if (!f) return;
    if (url) URL.revokeObjectURL(url);
    url = URL.createObjectURL(f);
    camStart(url);
  });
  async function camStart(file) {
    if (vbCam) { vbCam.stop(); vbCam = null; }
    prev.removeAttribute('src'); prev.srcObject = null;
    say.textContent = T(file ? 'vbox.starting' : 'vbox.cam_asking'); say.classList.remove('bad');
    try {
      let snd = false;                                                // a file's own sound always goes; the microphone only when chosen
      if (file) snd = vbCanSound() && await setupFor('videoaudio');
      else if (vbSoundOn() && vbCanSound() && !await setupFor('videoaudio')) { try { localStorage.setItem('vbsound', '0'); } catch {} }
      else snd = vbSoundOn() && vbCanSound();
      vbCam = await vbCamera(prev, facing, snd, (aspect) => { VB.aspect = aspect; draw(); }, (why) => {
        vbCam = null; st = { ...st, shown: false, live: false, err: why === 'gone' || why === 'done' ? '' : why }; draw();
      }, file);
      st = { ...st, shown: true, live: true, playing: true, err: '', nomic: vbCam.nomic };
    } catch (e) {
      vbCam = null; st = { ...st, err: e && e.name === 'NotAllowedError' ? (vbSoundOn() ? 'video:camdenied_mic' : 'video:camdenied') : 'video:cam ' + (e && e.message || e) };
    }
    draw();
  }

  const d = el('dialog', { className: 'ask menu vboxdlg' }, el('div', { className: 'card' },
    el('div', { className: 'card-head' }, el('h2', { textContent: '📹 ' + T('vbox.title') }),
      el('button', { className: 'small iconbtn', textContent: '✕', title: T('common.close'), 'aria-label': T('common.close'), onclick: () => d.close() })),
    el('div', { className: 'actions' }, pick, live, cam, sound, flip, turn),
    stage, say,
    el('div', { className: 'actions' }, playb, muteb, stopb),
    el('p', { className: 'note', textContent: T('vbox.note') })));
  d.addEventListener('close', () => { camStop(); if (url) URL.revokeObjectURL(url); d.remove(); });   // a camera needs this page; a file plays on
  draw();
  document.body.append(d); d.showModal();
}

// The camera, encoded here (WebCodecs, H.264) and sent frame by frame in order; frames are skipped, never queued, when the
// link is slower than the camera, so the TV shows now, not a growing delay. With [sound] the microphone goes too: 16-bit mono
// PCM in 40 ms pieces (24 kHz where the browser can, else its own rate: "ar"), on its own line of requests, skipped the same way.
const VB_PCM = `registerProcessor('tvr-pcm', class extends AudioWorkletProcessor {
  constructor(o) { super(); this.size = o.processorOptions.size; this.b = new Int16Array(this.size); this.n = 0; }
  process(inputs) {
    const c = inputs[0] && inputs[0][0]; if (!c) return true;
    for (let i = 0; i < c.length; i++) {
      const v = Math.max(-1, Math.min(1, c[i])); this.b[this.n++] = v < 0 ? v * 32768 : v * 32767;
      if (this.n === this.size) { this.port.postMessage(this.b.buffer, [this.b.buffer]); this.b = new Int16Array(this.size); this.n = 0; }
    }
    return true;
  }
});`;
async function vbMic(ms, onPiece) {
  let ctx; try { ctx = new AudioContext({ sampleRate: 24000 }); } catch { ctx = new AudioContext(); }   // a browser that will not resample: its own rate
  const url = URL.createObjectURL(new Blob([VB_PCM], { type: 'text/javascript' }));
  try { await ctx.audioWorklet.addModule(url); } finally { URL.revokeObjectURL(url); }
  const node = new AudioWorkletNode(ctx, 'tvr-pcm', { processorOptions: { size: Math.round(ctx.sampleRate * 0.04) } });
  node.port.onmessage = (e) => onPiece(new Uint8Array(e.data));
  ctx.createMediaStreamSource(ms).connect(node);                     // not on to the speakers: the TV plays it
  if (ctx.state !== 'running') await ctx.resume().catch(() => {});
  return { rate: ctx.sampleRate, stop: () => { node.port.onmessage = null; ctx.close().catch(() => {}); } };
}
async function vbCamera(prev, facing, sound, onAspect, onEnd, file) {
  const video = { facingMode: facing, width: { ideal: 1280 }, height: { ideal: 720 }, frameRate: { ideal: 30, max: 30 } };
  let ms, nomic = false;
  if (file) {                                                       // a file played here: its own sound, through captureStream
    prev.loop = false; prev.src = file;
    await new Promise((ok, no) => { prev.onloadedmetadata = ok; prev.onerror = () => no(new Error('video:codec')); });
    ms = sound && prev.captureStream ? prev.captureStream() : new MediaStream();
    if (sound && !ms.getAudioTracks().length) { sound = false; }    // a silent file
  } else try { ms = await navigator.mediaDevices.getUserMedia({ audio: sound ? { echoCancellation: true, noiseSuppression: true, channelCount: 1 } : false, video }); }
  catch (e) {                                                       // a microphone held by a call, or none: the camera alone, said once
    if (!sound || e.name === 'NotAllowedError') throw e;
    ms = await navigator.mediaDevices.getUserMedia({ video }); sound = false; nomic = true;
  }
  let ended = false, enc = null, chain = Promise.resolve(), waiting = 0, timer = 0, mic = null, aWaiting = 0, keyAt = -1e9;
  const stop = (why) => {
    if (ended) return; ended = true;
    if (mic) mic.stop();
    clearTimeout(timer); ms.getTracks().forEach((t) => t.stop()); prev.srcObject = null;
    if (file) { prev.onended = null; prev.pause(); prev.removeAttribute('src'); prev.loop = true; }
    try { if (enc && enc.state !== 'closed') enc.close(); } catch {}
    chain.then(() => fetch('/api/videobox/stop', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: '{}' })).catch(() => {});
    if (why) onEnd(why);
  };
  try {
    if (!file) prev.srcObject = ms;
    await prev.play();
    const k = file ? Math.min(1, 1280 / Math.max(prev.videoWidth, prev.videoHeight)) : 1;   // a 4K file: 1280 on its long side, what a phone link carries
    const w = Math.round(prev.videoWidth * k) & ~1, h = Math.round(prev.videoHeight * k) & ~1;   // H.264 wants even sizes
    const cv = file ? new OffscreenCanvas(w, h) : null, cx = cv && cv.getContext('2d');
    if (!w || !h) throw new Error('no picture');
    onAspect(w / h);
    const cfg = { codec: w * h > 921600 ? 'avc1.42E028' : 'avc1.42E01F', width: w, height: h, bitrate: w * h > 921600 ? 4e6 : 2.5e6, framerate: 30,
      latencyMode: 'realtime', avc: { format: 'annexb' } };
    const ok = await VideoEncoder.isConfigSupported(cfg).catch(() => ({ supported: false }));
    if (!ok.supported) throw new Error('video:codec');
    let started = false, achain = Promise.resolve();                // pieces before the TV is ready are dropped; the rest go in order
    if (sound) mic = await vbMic(ms, (b) => {
      if (ended || !started || aWaiting > 3) return;                  // behind: this piece is skipped
      aWaiting++;
      achain = achain.then(() => ended ? null : fetch('/api/videobox/frame?a=1', { method: 'POST', headers: { 'Content-Type': 'application/octet-stream' }, body: b })
        .then((x) => x.json()).then((x) => { if (!x.ok) stop('gone'); }))
        .catch(() => stop('video:link')).finally(() => aWaiting--);
    }).catch(() => { nomic = true; return null; });
    const r = await fetch('/api/videobox/start', { method: 'POST', headers: { 'Content-Type': 'application/json' }, body: JSON.stringify({ w, h, ...vbPlace(), ...(mic ? { ar: mic.rate } : {}) }) });
    if (!r.ok) { let e = r.statusText; try { e = (await r.json()).error || e; } catch {} throw new Error(isStale(r.status, e) ? STALE : adbWords(r.status, e)); }
    started = true;
    enc = new VideoEncoder({
      output: (chunk) => {
        const b = new Uint8Array(chunk.byteLength); chunk.copyTo(b);
        const q = '/api/videobox/frame?k=' + (chunk.type === 'key' ? 1 : 0) + '&t=' + Math.max(0, Math.round(chunk.timestamp));
        waiting++;
        chain = chain.then(() => ended ? null : fetch(q, { method: 'POST', headers: { 'Content-Type': 'application/octet-stream' }, body: b })
          .then((x) => x.json()).then((x) => { if (!x.ok) stop('gone'); }))
          .catch(() => stop('video:link')).finally(() => waiting--);
      },
      error: (e) => stop('video:cam ' + (e && e.message || e)),
    });
    enc.configure(cfg);
    const t0 = performance.now();
    const tick = () => {
      if (ended) return;
      const now = performance.now(), key = now - keyAt >= 2000;      // by the clock: a slow link skips frames, and 60 frames were 15 s there
      if (prev.readyState >= 2 && waiting < 4 && enc.encodeQueueSize < 2 && (!prev.paused || key)) {   // behind: this frame is skipped, the next goes; paused: one a 2 s
        if (key) keyAt = now;
        if (cx) cx.drawImage(prev, 0, 0, w, h);
        const f = new VideoFrame(cx ? cv : prev, { timestamp: Math.round((now - t0) * 1000) });
        enc.encode(f, { keyFrame: key }); f.close();
      }
      timer = setTimeout(tick, 33);
    };
    tick();
    if (file) prev.onended = () => stop('done');
  } catch (e) { stop(); throw e; }
  return { stop: () => stop(), nomic, file: !!file };
}
