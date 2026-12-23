// The scan lists only TVs that are not saved: js/found_tv.js gives what found_saved_cases.json says (SameTvTest holds the core to it).
const test = require('node:test');
const assert = require('node:assert/strict');
const { savedAs } = require('../web/js/found_tv.js');

for (const c of require('./found_saved_cases.json').cases) {
  test('found TV: ' + c.name, () => assert.equal(savedAs(c.found, c.saved)?.host ?? null, c.is));
}
