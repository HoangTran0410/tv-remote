// node --test app/shared/tests/   A card's settings dialog is drawn from the schema TV Home reports (HomeConfig.options → "wschema"):
// homeOpt reads a value (else the default), homeCardPrev draws the card at the chosen options, face and theme independent of each other.
const test = require('node:test');
const assert = require('node:assert/strict');
const fs = require('node:fs');
const path = require('node:path');
const vm = require('node:vm');

const src = fs.readFileSync(path.join(__dirname, '../web/js/home.js'), 'utf8');
const sizes = src.slice(src.indexOf('const HOME_BIG_KINDS'), src.indexOf('// HomeConfig.pack, the same rule'));
const from = src.indexOf('const homeSchema'), to = src.indexOf('// One dialog for every widget');
assert.ok(from > 0 && to > from);
const sb = { T: (k) => k, HOME_WIDGET_WORDS: { weather: 'home.w_weather' }, el: (tag, o = {}, ...kids) => ({ tag, ...o, kids }) };
vm.createContext(sb);
vm.runInContext((sizes + src.slice(from, to)).replace(/^(let|const) /gm, 'var ') + '\nthis.homeOpt = homeOpt; this.prev = homeCardPrev; this.zw = homeZoneWord;', sb);

const v = (...ids) => ids.map((id) => ({ id, w: 'home.ov_' + id }));
const schema = {
  clock: [{ id: 'size', store: 'wsize', default: 'small', values: v('big', 'small') }, { id: 'face', default: 'classic', values: v('classic', 'minimal', 'roman') }, { id: 'theme', default: 'dark', values: v('dark', 'light') }],
  weather: [{ id: 'size', store: 'wsize', default: 'big', values: v('big', 'small') }, { id: 'look', default: 'glass', values: v('glass', 'tonal') }],
};

test('a value is the chosen one, else the schema\'s default; the size comes from wsize', () => {
  const c = { wschema: schema, wopt: { clock: { face: 'minimal', theme: 'light' } }, wsize: { clock: 'big' } };
  assert.equal(sb.homeOpt(c, 'clock', 'face'), 'minimal');
  assert.equal(sb.homeOpt(c, 'clock', 'theme'), 'light');
  assert.equal(sb.homeOpt(c, 'clock', 'size'), 'big');
  assert.equal(sb.homeOpt(c, 'weather', 'look'), 'glass');
  assert.equal(sb.homeOpt({ wschema: schema, wopt: { clock: { face: 'neon' } } }, 'clock', 'face'), 'classic');   // an unknown value: the default
  assert.equal(sb.homeOpt({ wschema: schema }, 'calendar', 'look'), '');
});

test('the clock\'s preview keeps face and theme apart: minimal can be light', () => {
  const p = sb.prev('clock', { wschema: schema, wopt: { clock: { face: 'minimal', theme: 'light' } } });
  assert.match(p.className, /wclock minimal light/);
  assert.doesNotMatch(p.innerHTML, /class="num"/);                 // minimal has no digits
  const r = sb.prev('clock', { wschema: schema, wopt: { clock: { face: 'roman' } } });
  assert.match(r.className, /roman dark/);
  assert.match(r.innerHTML, /XII/);
});

test('another card is drawn glass or tonal, big or small', () => {
  assert.match(sb.prev('weather', { wschema: schema, wopt: { weather: { look: 'tonal' } } }).className, /wcard tonal big/);
  assert.match(sb.prev('weather', { wschema: schema, wsize: { weather: 'small' } }).className, /wcard glass$/);
});

test('a time zone is worded "City · UTC +1" (offset now, no DST / STD); "local" is the TV\'s own', () => {
  const jan = Date.UTC(2026, 0, 15, 12), jul = Date.UTC(2026, 6, 15, 12);
  assert.equal(sb.zw('local'), 'home.zone_tv');
  assert.equal(sb.zw('Asia/Ho_Chi_Minh', jan), 'Ho Chi Minh · UTC +7');
  assert.equal(sb.zw('America/New_York', jan), 'New York · UTC -5');
  assert.equal(sb.zw('America/New_York', jul), 'New York · UTC -4');   // follows daylight time by itself
  assert.equal(sb.zw('Asia/Kolkata', jan), 'Kolkata · UTC +5:30');
  assert.equal(sb.zw('Atlantic/Reykjavik', jan), 'Reykjavik · UTC');
});

test('"OK opens" (an app option) reads a package, anything else is the default', () => {
  const s = { weather: [{ id: 'open', type: 'app', default: '', values: [{ id: '', w: 'home.ov_default' }] }] };
  assert.equal(sb.homeOpt({ wschema: s }, 'weather', 'open'), '');
  assert.equal(sb.homeOpt({ wschema: s, wopt: { weather: { open: 'com.my.weather' } } }, 'weather', 'open'), 'com.my.weather');
  assert.equal(sb.homeOpt({ wschema: s, wopt: { weather: { open: 'pin:com.a.b/x' } } }, 'weather', 'open'), '');
  assert.equal(sb.homeOpt({ wschema: s, wopt: { weather: { open: 5 } } }, 'weather', 'open'), '');
});

test('a page reads "wschema_full" (with "OK opens") before "wschema" (without, for older pages)', () => {
  const full = { weather: [{ id: 'open', type: 'app', default: '', values: [{ id: '' }] }] };
  assert.equal(sb.homeOpt({ wschema: { weather: [] }, wschema_full: full, wopt: { weather: { open: 'com.example.wx' } } }, 'weather', 'open'), 'com.example.wx');
});
