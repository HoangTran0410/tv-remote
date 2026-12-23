// Which saved TV a scan's answer is, or undefined for a new one: the scan lists only new TVs. The rule is the core's
// (SameTv.saved) without the MAC a scan does not know; both are held to app/shared/tests/found_saved_cases.json.
function savedAs(f, saved) {
  return saved.find((t) => t.host === f.ip || t.lan === f.ip || t.ts === f.ip || (!!f.tailscale && t.host === f.tailscale));
}
if (typeof module !== 'undefined') module.exports = { savedAs };
