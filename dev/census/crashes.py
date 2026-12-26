#!/usr/bin/env python3
"""The census worker's crash reports (POST /v1/crash). Needs the admin token: ~/.tv-remote-release/crash-token (or $CRASH_TOKEN).

  crashes.py                    top crashes as a table (most often first)
  crashes.py --v 0.3.1 --app pc only one version / app
  crashes.py SIG                one crash with its stack and device (SIG = the first letters of the sig column)
  crashes.py --delete SIG       remove one (all its versions)
  crashes.py --json             machine output for agents: [{sig, app, v, kind, msg, count, installs, first, last, device, stack}]
  crashes.py --since 2026-10-01 only crashes first seen on/after that day
  crashes.py --no-fork          hide crashes that only fork builds sent (marked "fork" in the table, "fork" in --json otherwise)
  crashes.py --new              what has not been looked at: a crash never marked, or one that happened again after its mark (every version)
  crashes.py --mark SIG|all [--note "why"]   marks it (all = what --new lists) looked at (its count now), in checked.json (committed: every session and machine sees it)
  crashes.py --auto [--json]    marks firmware repeats by itself (firmware_repeat(): keyfix_refused from a TV already marked "firmware", same
                                rs / bound / add-on); crashwatch runs it before it tells anyone, the rest stays for --new
  crashes.py SIG --frames       adds repo path:line for each stack frame that maps to a file here (also with --json: "frames")
  crashes.py --url http://127.0.0.1:8787   a local `wrangler dev`
  crashes.py --app kidguard ... KidGuard's crashes (same worker, another repo); left out of every other listing
"""
import argparse, datetime, json, os, re, sys, urllib.parse, urllib.request

URL = "https://tvr-census.99-hoangtran.workers.dev"


def token():
    t = os.environ.get("CRASH_TOKEN", "").strip()
    if not t:
        try:
            t = open(os.path.expanduser("~/.tv-remote-release/crash-token")).read().strip()
        except OSError:
            sys.exit("no token: ~/.tv-remote-release/crash-token or $CRASH_TOKEN")
    return t


OTHER = "kidguard"


def call(base, path, params, method="GET"):
    q = urllib.parse.urlencode({k: v for k, v in params.items() if v})
    req = urllib.request.Request(f"{base}{path}?{q}", method=method, headers={"Authorization": "Bearer " + token(), "User-Agent": "tvr-crashes"})
    tries = 3 if method == "GET" else 1                              # a dropped link hung a read for 20 s and lost the whole command (2026-12-25)
    for left in range(tries - 1, -1, -1):
        try:
            with urllib.request.urlopen(req, timeout=20) as r:
                d = json.load(r)
            break
        except urllib.error.HTTPError as e:
            sys.exit(f"{e.code} {e.read().decode()[:200]}")
        except OSError as e:                                          # URLError and a read's TimeoutError
            if not left:
                sys.exit(f"the census server did not answer: {e}")
    # KidGuard (its own repo) shares the crash table: its rows show only with --app kidguard, never in tv-remote's lists / --new / --mark all
    if isinstance(d, dict) and isinstance(d.get("crashes"), list) and params.get("app") != OTHER:
        d["crashes"] = [r for r in d["crashes"] if r.get("app") != OTHER]
    return d


ROOT = os.path.dirname(os.path.dirname(os.path.dirname(os.path.abspath(__file__))))


ADB_KIND = "TV Setup ADB "   # AdbReport's kind: expected states of a TV that cannot be reached; --new skips them unless --adb
CHECKED = os.path.join(os.path.dirname(os.path.abspath(__file__)), "checked.json")


def checked():
    """{"<sig>|<v>": {at, n, note}}: when a crash (one version of it) was last looked at, and how many times it had happened then.
    By count, not by date: the worker keeps days, and a crash seen again on the day it was marked must still show as new."""
    try:
        return json.load(open(CHECKED))
    except (OSError, ValueError):
        return {}


def unseen(r, marks):
    """How many times it happened since its mark (all of them when never marked); 0 = nothing new."""
    m = marks.get(r["sig"] + "|" + r["v"])
    return r["n"] - (m["n"] if m else 0)


KEY_FIELDS = re.compile(r"\b(rs [^,;]*|as [^,;]*|bound \S+|add-on by [^,]*|running|stopped|off)\b")


def key_fields(msg):
    """What tells one keyfix_refused from another on the same TV: who turned the service out (rs), whether ours was bound, the add-on's
    state. sdk, counts and version are left out: a TV Setup update alone must not make it news again."""
    return tuple(m.group(1).strip() for m in KEY_FIELDS.finditer((msg or "").split(";", 1)[-1]))


def whole(r, history):
    """r's message uncut: the list's rows carry only its first 120 characters, which lost "running" when 0.61.3 added "as -" before it."""
    return next((h.get("msg") for h in history if h["sig"] == r["sig"] and h["v"] == r["v"]), None) or r.get("msg") or ""


def firmware_repeat(r, history, marks):
    """The firmware-marked version [r] repeats (same sig, a version marked with a "firmware" note, the same key_fields), or None.
    [history]: every version's row of r's sig (their msg is the first report of that version). Only keyfix_refused: the kind
    seen every day from boxes whose firmware takes the key service out (memory keyfix-refused-firmware); a new box, a new
    rs / bound / add-on state, or any other crash still goes to the user."""
    if not (r.get("msg") or "").startswith("keyfix_refused"):
        return None
    want = key_fields(whole(r, history))
    for h in history:
        m = marks.get(h["sig"] + "|" + h["v"])
        if h["sig"] == r["sig"] and m and "firmware" in (m.get("note") or "").lower() and not m.get("auto") and key_fields(h.get("msg")) == want:
            return h["v"]
    return None


def forked(r):
    """Every report of this row came from a fork's build (another signing key); a row mixing ours and a fork's is not marked."""
    return r.get("forks", 0) > 0 and r.get("forks", 0) >= r["n"]


def device(r):
    return " ".join(str(r[k]) for k in ("brand", "model", "android", "os", "arch", "java") if r.get(k))


def normal(r, marks):
    """The stable shape of --json (the worker's own field names may change). seen: the last mark or null; unseen: times since it."""
    return {"sig": r["sig"], "app": r["app"], "v": r["v"], "kind": r["kind"], "msg": r["msg"], "count": r["n"], "installs": r["installs"],
            "first": r["first"], "last": r["last"], "device": device(r), "fork": forked(r), "forks": r.get("forks", 0), "stack": r.get("stack") or "",
            "seen": marks.get(r["sig"] + "|" + r["v"]), "unseen": unseen(r, marks)}


_files = {}


def files():
    """Source files of the repo by base name (build folders skipped)."""
    if not _files:
        for d, ds, fs in os.walk(os.path.join(ROOT, "app")):
            ds[:] = [x for x in ds if x not in ("build", ".gradle", "node_modules", ".cache")]
            for f in fs:
                if f.endswith((".kt", ".java", ".js")):
                    _files.setdefault(f, []).append(os.path.join(d, f))
    return _files


def frames(stack):
    """[{frame, path, line}] for the stack's frames that map to a file here. Kotlin / Java: `pkg.Class.fn(File.kt:12)`, the package must
    match the folders; JS: `file.js:12[:col]`, a file under app/shared/web/js (any other copy of the name is skipped)."""
    out = []
    for ln in (stack or "").splitlines():
        ln = ln.strip()
        m = re.search(r"([\w.$]+)\.[\w$<>]+\((\w+\.(?:kt|java)):(\d+)\)", ln)
        path = None
        if m:
            pkg = m.group(1).rsplit(".", 1)[0].replace(".", "/") if "." in m.group(1) else ""
            c = files().get(m.group(2), [])
            hit = [p for p in c if pkg and pkg in p.replace(os.sep, "/")] or (c if len(c) == 1 else [])
            path, line = (hit[0], m.group(3)) if hit else (None, 0)
        else:
            m = re.search(r"([\w.-]+\.js):(\d+)", ln)
            if m:
                hit = [p for p in files().get(m.group(1), []) if "/web/js/" in p.replace(os.sep, "/")]
                path, line = (hit[0], m.group(2)) if hit else (None, 0)
        if path:
            out.append({"frame": ln[:160], "path": os.path.relpath(path, ROOT), "line": int(line)})
    return out


def table(rows):
    if not rows:
        print("(no crashes)")
        return
    print(f"{'sig':<10} {'n':>4} {'inst':>4} {'app':<5} {'v':<8} {'last':<10} {'where':<6} kind / msg")
    for r in rows:
        print(f"{'[fork] ' if forked(r) else ''}{r['sig'][:8]:<10} {r['n']:>4} {r['installs']:>4} {r['app']:<5} {r['v']:<8} {r['last']:<10} {r['loc']:<6} {r['kind']}: {(r['msg'] or '')[:70]}")


def one(rows, with_frames=False):
    for r in rows:
        dev = device(r)
        print(f"== {r['sig']}  {r['app']} {r['v']}  x{r['n']} ({r['installs']} installs){'  [FORK: ' + str(r.get('forks', 0)) + ' of ' + str(r['n']) + ' from a build signed by another key]' if r.get('forks') else ''}  {r['first']} .. {r['last']}  [{r['loc']}]\n   device: {dev}\n   {r['kind']}: {r['msg']}\n")
        print(r["stack"] or "(no stack)", "\n")
        if with_frames:
            for f in frames(r["stack"]):
                print(f"   -> {f['path']}:{f['line']}   {f['frame']}")


def main():
    a = argparse.ArgumentParser(description=__doc__, formatter_class=argparse.RawDescriptionHelpFormatter)
    a.add_argument("sig", nargs="?")
    a.add_argument("--v", default="")
    a.add_argument("--app", default="")
    a.add_argument("--url", default=URL)
    a.add_argument("--delete", metavar="SIG")
    a.add_argument("--json", action="store_true")
    a.add_argument("--since", default="", metavar="YYYY-MM-DD")
    a.add_argument("--last", default="", metavar="YYYY-MM-DD", help="only crashes seen on or after that day, filtered by the worker (cheap: crashwatch)")
    a.add_argument("--new", action="store_true")
    a.add_argument("--adb", action="store_true", help="--new also lists 'TV Setup ADB ...' (a TV whose own ADB is off: a state, not a crash)")
    a.add_argument("--no-fork", action="store_true", help="hide crashes that only come from fork builds (another signing key); they are marked 'fork' otherwise")
    a.add_argument("--frames", action="store_true")
    a.add_argument("--mark", metavar="SIG|all")
    a.add_argument("--note", default="")
    a.add_argument("--auto", action="store_true")
    o = a.parse_args()
    marks = checked()
    if o.auto:
        rows = [r for r in call(o.url, "/v1/crashes", {"app": o.app, "last": o.last or (datetime.date.today() - datetime.timedelta(days=14)).isoformat()})["crashes"]
                if unseen(r, marks) > 0 and (r.get("msg") or "").startswith("keyfix_refused")]
        done, hist = [], {}
        at = datetime.datetime.now().astimezone().isoformat(timespec="seconds")
        for r in rows:
            if r["sig"] not in hist: hist[r["sig"]] = call(o.url, "/v1/crashes", {"sig": r["sig"]})["crashes"]
            v, new = firmware_repeat(r, hist[r["sig"]], marks), unseen(r, marks)
            if v:
                note = f"auto: firmware repeat of {v} ({', '.join(key_fields(whole(r, hist[r['sig']])))})"
                marks[r["sig"] + "|" + r["v"]] = {"at": at, "n": r["n"], "note": note, "auto": True}
                done.append({"sig": r["sig"], "v": r["v"], "n": new, "device": device(r), "note": note})
        if done:
            with open(CHECKED, "w") as f:
                json.dump(dict(sorted(marks.items())), f, ensure_ascii=False, indent=1)
                f.write("\n")
        print(json.dumps(done, ensure_ascii=False, indent=1) if o.json else "\n".join(f'{d["sig"][:8]} {d["v"]} {d["device"]}: {d["note"]}' for d in done) or "(none)")
        return
    if o.mark:
        rows = call(o.url, "/v1/crashes", {"sig": "" if o.mark == "all" else full(o, o.mark), "v": o.v, "app": o.app})["crashes"]
        if o.mark == "all": rows = [r for r in rows if unseen(r, marks) > 0]
        if o.v: rows = [r for r in rows if r["v"] == o.v]              # the worker answers every version of a sig: --v keeps the other versions' notes   # only what --new lists: the others keep their own notes
        at = __import__("datetime").datetime.now().astimezone().isoformat(timespec="seconds")
        for r in rows:
            k = r["sig"] + "|" + r["v"]
            marks[k] = {"at": at, "n": r["n"], "note": o.note or (marks.get(k) or {}).get("note", "")}
        with open(CHECKED, "w") as f:
            json.dump(dict(sorted(marks.items())), f, ensure_ascii=False, indent=1)
            f.write("\n")
        print(f"marked {len(rows)} (sig|version) as looked at -> {os.path.relpath(CHECKED, ROOT)}: commit it")
        return
    if o.json or o.since or o.new:
        q = {"sig": full(o, o.sig) if o.sig else "", "v": o.v, "app": o.app, "last": o.last}
        rows = call(o.url, "/v1/crashes", q)["crashes"]
        if o.new and not o.last and not o.sig:                       # the worker's LIMIT 200 (by n) drops a crash seen once: ask for the recent ones too
            got = {(r["sig"], r["v"]) for r in rows}
            recent = (datetime.date.today() - datetime.timedelta(days=14)).isoformat()
            rows += [r for r in call(o.url, "/v1/crashes", {**q, "last": recent})["crashes"] if (r["sig"], r["v"]) not in got]
        if o.no_fork: rows = [r for r in rows if not forked(r)]
        rows = [r for r in rows if r["first"] >= o.since and (not o.new or (unseen(r, marks) > 0 and (o.adb or not r["kind"].startswith(ADB_KIND))))]
        if o.json:
            out = [normal(r, marks) for r in rows]
            if o.frames:
                for x in out:
                    x["frames"] = frames(x["stack"])
            print(json.dumps(out, ensure_ascii=False, indent=1))
        elif o.sig:
            one(rows, o.frames)
        else:
            table(rows)
        return
    if o.delete:
        sig = full(o, o.delete)
        print(call(o.url, "/v1/crashes", {"sig": sig}, "DELETE"))
    elif o.sig:
        one(call(o.url, "/v1/crashes", {"sig": full(o, o.sig)})["crashes"], o.frames)
    else:
        rows = call(o.url, "/v1/crashes", {"v": o.v, "app": o.app})["crashes"]
        table([r for r in rows if not (o.no_fork and forked(r))])


def full(o, prefix):
    """The sig column shows 8 characters: find the whole one."""
    # The list is the 200 most frequent rows (the worker's LIMIT 200, by n): a new crash seen once falls off it once the
    # table is fuller, though crashwatch (which asks with `last`) names it. Look among the recent ones as well.
    recent = (datetime.date.today() - datetime.timedelta(days=14)).isoformat()
    hits = set()
    for params in ({"app": o.app}, {"app": o.app, "last": recent}):
        hits |= {r["sig"] for r in call(o.url, "/v1/crashes", params)["crashes"] if r["sig"].startswith(prefix)}
    if len(hits) != 1:
        sys.exit(f"{len(hits)} crashes start with {prefix!r}")
    return hits.pop()


if __name__ == "__main__":
    main()
