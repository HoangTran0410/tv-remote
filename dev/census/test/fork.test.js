import { test } from "node:test";
import assert from "node:assert/strict";
import { validate, validateCrash, cert, ourCerts, forkOf } from "../src/logic.js";

const ID = "3f2b8c1e-5a4d-4e6f-9a7b-1c2d3e4f5a6b";
const ping = (o = {}) => JSON.stringify({ id: ID, app: "setup", v: "1", tv: { brand: "Sony", model: "X", leanback: true }, ok: {}, ...o });
const crash = (o = {}) => JSON.stringify({ id: ID, app: "phone", v: "1", where: "kotlin", dev: { brand: "A", model: "B" }, kind: "E", msg: "m", stack: "", ...o });

test("cert: 64 hex only, lowercased", () => {
  assert.equal(cert("6D".repeat(32)), "6d".repeat(32));
  for (const x of ["xyz", 5, null, "6d".repeat(31), "zz".repeat(32)]) assert.equal(cert(x), "");
});
test("forkOf: unknown without a cert or a list, 0 ours, 1 another key", () => {
  const A = "6d".repeat(32), B = "ab".repeat(32);
  const ours = ourCerts({ OUR_CERTS: `${A}, nope ,${B.toUpperCase()}` });
  assert.equal(ours.size, 2);
  assert.equal(forkOf(A, ours), 0); assert.equal(forkOf(B, ours), 0); assert.equal(forkOf("cd".repeat(32), ours), 1);
  assert.equal(forkOf("", ours), null); assert.equal(forkOf(A, ourCerts({})), null);
});
test("ping and crash carry the cert; old apps carry none (unknown, never refused)", () => {
  const c = "ab".repeat(32);
  assert.equal(validate(ping({ cert: c })).cert, c); assert.equal(validate(ping()).cert, "");
  assert.equal(validateCrash(crash({ cert: c })).cert, c); assert.equal(validateCrash(crash()).cert, "");
  assert.notEqual(validate(ping({ cert: "garbage" })), null);
});
