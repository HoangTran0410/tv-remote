import { test } from "node:test";
import assert from "node:assert/strict";
import { validateSwap, silentSwaps, chunks, D1_BINDS, MAX_SWAP, SWAP_SILENT_HOURS } from "../src/logic.js";

const ID = "3f2b8c1e-5a4d-4e6f-9a7b-1c2d3e4f5a6b";
const body = (o = {}) => JSON.stringify({ id: ID, app: "setup", v: "0.61.0", step: "began", why: "home_swap", way: "swap", users: 2,
  brand: "TCL", model: "G10", device: "g10", sdk: 30, pkg: "dev.tvremote.home", off: ["com.a", "com.b"], ...o });

test("validateSwap: good body, unknown fields dropped, off joined, sizes cut", () => {
  const r = validateSwap(body({ extra: 1, why: "w".repeat(999), off: Array(50).fill("x") }));
  assert.equal(r.step, "began"); assert.equal(r.way, "swap"); assert.equal(r.users, 2); assert.equal(r.extra, undefined);
  assert.equal(r.why.length, 120); assert.equal(r.off.split(",").length, 20);
  assert.equal(validateSwap(body()).off, "com.a,com.b");
});
test("validateSwap: bad values become empty / null, not a refusal", () => {
  const r = validateSwap(body({ way: "x", users: -1, sdk: 999, off: "no" }));
  assert.equal(r.way, ""); assert.equal(r.users, null); assert.equal(r.sdk, null); assert.equal(r.off, "");
});
test("validateSwap: rejects malformed, wrong app / step / id, oversize, emulators", () => {
  for (const t of ["", "{", "[]", body({ id: "x" }), body({ app: "phone" }), body({ step: "done" }), body({ step: undefined }), body({ why: "x".repeat(MAX_SWAP) }),
    body({ device: "emu64a" }), body({ model: "sdk_google_atv64" })])
    assert.equal(validateSwap(t), null, t.slice(0, 50));
});

const H = 3600e3, now = Date.UTC(2026, 11, 11, 12);
const row = (h, hoursAgo, step, o = {}) => ({ h, at: now - hoursAgo * H, step, why: "", model: "G10", users: 2, pkg: "p", ...o });
test("silentSwaps: began older than 36 h with no later ping is silent", () => {
  const r = silentSwaps([row("a", 40, "began")], { a: "2026-12-09" }, now);
  assert.equal(r.silent.length, 1); assert.equal(r.silent[0].last, "2026-12-09");
});
test("silentSwaps: a ping on a later day, a newer ok / rolledback, or under 36 h is not silent", () => {
  assert.equal(silentSwaps([row("a", 40, "began")], { a: "2026-12-10" }, now).silent.length, 0);
  assert.equal(silentSwaps([row("a", 40, "began"), row("a", 39, "ok")], {}, now).silent.length, 0);
  assert.equal(silentSwaps([row("a", 40, "began"), row("a", 39, "rolledback")], {}, now).silent.length, 0);
  assert.equal(silentSwaps([row("a", SWAP_SILENT_HOURS - 1, "began")], {}, now).silent.length, 0);
});
test("silentSwaps: never pinged (no tvs row) is silent; a later began after an ok counts", () => {
  assert.equal(silentSwaps([row("a", 50, "began")], {}, now).silent[0].last, null);
  const r = silentSwaps([row("b", 100, "began"), row("b", 99, "ok"), row("b", 60, "began")], { b: "2026-12-01" }, now);
  assert.equal(r.silent.length, 1); assert.equal(r.silent[0].at, now - 60 * H);
});
test("silentSwaps: system_crash rollbacks in the last 30 days are listed, newest first", () => {
  const r = silentSwaps([row("a", 10, "rolledback", { why: "system_crash" }), row("b", 5, "rolledback", { why: "system_crash" }),
    row("c", 5, "rolledback", { why: "user" }), row("d", 24 * 40, "rolledback", { why: "system_crash" })], {}, now);
  assert.deepEqual(r.rolledback.map((x) => x.h), ["b", "a"]);
});
test("chunks: every TV is in one query of at most D1_BINDS, none left out", () => {
  const hs = Array.from({ length: 250 }, (_, i) => "h" + i), parts = chunks(hs, D1_BINDS);
  assert.deepEqual(parts.map((p) => p.length), [100, 100, 50]); assert.deepEqual(parts.flat(), hs);
  assert.deepEqual(chunks([], D1_BINDS), []);
});
