# Crashes: guide for agents

Reports come from every app (anonymous, scrubbed) to the census worker. Tool: `dev/census/crashes.py` (token `~/.tv-remote-release/crash-token`, read by the script; never print it).

```
python3 dev/census/crashes.py --new --json            # not looked at yet, every version: never marked, or happened again since its mark
python3 dev/census/crashes.py --new --adb --json      # also "TV Setup ADB ..." (a TV with ADB off or unanswered: states, hidden from --new by default)
python3 dev/census/crashes.py --mark SIG --note "fixed in 1a2b3c4"   # looked at (also --mark all); writes checked.json: commit it
python3 dev/census/crashes.py --json --since 2026-10-01 [--app pc] [--v 0.22.1]
python3 dev/census/crashes.py --new --json --last 2026-11-08   # only those seen since that day, filtered by the worker (crashwatch: a few rows, not the table)
python3 dev/census/crashes.py SIG --frames            # stack + repo path:line of each frame that maps to a file here
python3 dev/census/crashes.py --new --no-fork --json   # without crashes that only fork builds (another signing key) sent; without the flag they carry "fork": true / `[fork]`
python3 dev/census/crashes.py --delete SIG            # after the fix is released
python3 dev/census/crashes.py --auto [--json]         # marks firmware repeats by itself (crashwatch runs it first, commits checked.json locally)
```

**Firmware repeats are marked without you** (since 2026-12-15): a `keyfix_refused` from a TV (sig) whose report was marked by a person
with a note saying "firmware", with the same rs / bound / add-on state (`key_fields()`), gets the note `auto: firmware repeat of <v>`.
A new box, a changed field or any other crash still reaches the session; crashwatch names the week's count in one line.
Write "firmware" in the note only when it is the firmware kind: that word is what lets its repeats through.
`--json` fields: sig, app, v, kind, msg, count, installs, first, last, device, stack seen (the last mark `{at, n, note}` or null), unseen (times since the mark) (+ `frames` with `--frames`). Default output is the table.

## Triage loop
1. List new (`--new --json`). Nothing: say so, stop. A crash with `fork: true` comes from someone else's build (Shelby+ ...): not ours, `--mark` it with note "fork" and do not chase it.
2. Group by `kind` + top frame: many sigs, one cause = one fix.
3. `SIG --frames`: open the first `path:line`. JS frames map to `app/shared/web/js`, Kotlin by package + class.
4. Reproduce if you can (unit test, node test, or the page in Chrome; emulators only when the owner allows).
5. Fix with a test that fails before. Put the sig (8 letters) in the commit message.
6. Tell the owner: sig, count / installs, cause, fix, test. Not releasing unless asked.
6b. `--mark SIG --note "<cause / fix commit / why left>"` for each one looked at, also the ones left alone; commit `dev/census/checked.json`. A marked crash comes back in `--new` only when it happens again.
7. After the fix is released (a tag), `--delete SIG`. The same sig on a newer `v` means the fix failed.

## Home swaps (silent TVs)
`python3 dev/census/swaps.py [--json]` (crashwatch tells `census swap silent ...` / `swap system_crash rollback ...` in news.txt, checked every 6 h).
- **silent** = TV Setup reported `began` (making a launcher the home screen), then nothing for 36 h: no `ok`, no `rolledback`, no ping on a later day. Possible brick or boot loop (TCL G10, 2026-12). Normal causes: TV unplugged for days, a user who switched stats off, a reinstall (new id). One report is a lead, not proof.
- Triage: group by brand/model/sdk/`users`/`pkg`/`way`; several silent on one model = a bug in that swap path (see `dev/flows/` for the home swap, fix the row of that case). Check the TV's `support` code if it sent one (`support.py`) and reply there; answer GitHub issues about it.
- **rolledback + system_crash** = the swap detected Android failing and undid itself: the TV lived, but the path is dangerous on that model.
- A `began` row is kept 90 days; clear a false one with `npx wrangler d1 execute tvr-census --remote --command "DELETE FROM swaps WHERE h = '<h>'"`.

## Never
- Delete a crash that is not fixed and released (it is the only record).
- Print or copy the token.
- Paste stacks, messages or device lines into public issues / PRs: scrubbed data can still hold names a person typed.
- Release or push because of a crash; the usual rules in AGENTS.md apply.
