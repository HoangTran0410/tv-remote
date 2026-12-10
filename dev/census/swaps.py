#!/usr/bin/env python3
"""Home swaps that may have bricked a TV (census worker GET /v1/swaps; needs the admin token like crashes.py: never print it).

  swaps.py          silent swaps (a "began" older than 36 h and the TV never pinged again) and recent "system_crash" rollbacks
  swaps.py --json   the same as JSON: {silent: [...], rolledback: [...], total}
  swaps.py --url http://127.0.0.1:8787   a local `wrangler dev`
"""
import argparse, datetime, json, os, sys, urllib.request

sys.path.insert(0, os.path.dirname(os.path.abspath(__file__)))
from crashes import URL, token  # noqa: E402


def fetch(base=URL):
    req = urllib.request.Request(base + "/v1/swaps", headers={"Authorization": "Bearer " + token(), "User-Agent": "tvr-crashes"})
    with urllib.request.urlopen(req, timeout=20) as r:
        return json.load(r)


def when(ms):
    return datetime.datetime.fromtimestamp(ms / 1000, datetime.timezone.utc).strftime("%Y-%m-%d %H:%M")


def line(r):
    return (f'{r["h"][:8]} {r.get("brand") or "?"} {r.get("model") or "?"} sdk {r.get("sdk")} users {r.get("users")} way {r.get("way") or "?"} '
            f'pkg {r.get("pkg") or "?"} v {r.get("v") or "?"} began/at {when(r["at"])}' + (f' last ping {r["last"]}' if "last" in r else "")
            + (f' why {r["why"]}' if r.get("why") else "") + (f' off {r["off"]}' if r.get("off") else ""))


def main():
    ap = argparse.ArgumentParser()
    ap.add_argument("--json", action="store_true")
    ap.add_argument("--url", default=URL)
    a = ap.parse_args()
    d = fetch(a.url)
    if a.json:
        print(json.dumps(d, indent=1)); return
    print(f'silent swaps: {len(d["silent"])}')
    for r in d["silent"]: print("  " + line(r))
    print(f'system_crash rollbacks (30 days): {len(d["rolledback"])}')
    for r in d["rolledback"]: print("  " + line(r))


if __name__ == "__main__":
    main()
