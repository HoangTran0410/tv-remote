// "YouTube links open with" (js/tvread.js; the TV's side: YoutubeLinks.kt).
const test = require('node:test');
const assert = require('node:assert');
const { ytLinksView, ytLinksSaid } = require('../web/js/tvread.js');
const apps = ['com.google.android.youtube.tv', 'org.smarttube.stable'];

test('the row: two YouTube apps or more, the chip is what the TV does', () => {
  assert.equal(ytLinksView({ apps: [apps[0]], now: apps[0] }), null);
  assert.equal(ytLinksView(null), null);
  assert.deepEqual(ytLinksView({ apps, now: apps[1] }), { apps, on: apps[1], note: null });
  assert.deepEqual(ytLinksView({ apps, now: '' }), { apps, on: '', note: { id: 'tvset.yt_asks' } });
  assert.deepEqual(ytLinksView({ apps, now: 'com.android.chrome' }).note, { id: 'tvset.yt_other', pkg: 'com.android.chrome' });
});

test('success is said only when the read-back agrees', () => {
  assert.deepEqual(ytLinksSaid(apps[1], { apps, now: apps[1] }), { id: 'tvset.yt_set', pkg: apps[1] });
  assert.deepEqual(ytLinksSaid(apps[1], { apps, now: apps[0] }), { id: 'tvset.yt_still', pkg: apps[0] });
  assert.deepEqual(ytLinksSaid(apps[1], { apps, now: '' }), { id: 'tvset.yt_still_asks' });
  assert.deepEqual(ytLinksSaid('', { apps, now: apps[0] }), { id: 'tvset.yt_reset' });
});
