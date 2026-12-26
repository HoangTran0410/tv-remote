"""crashes.py --auto: only a firmware-marked TV's repeat with the same rs / bound / add-on is marked by itself.
Run: python3 -m unittest discover -s dev/census/test -p 'test_*.py'"""
import os, sys, unittest

sys.path.insert(0, os.path.join(os.path.dirname(__file__), ".."))
import crashes  # noqa: E402

A = "keyfix_refused: service taken out 3x; rs allow, bound 0, binding 0, crashed 0, sdk 34, adb up, add-on by shell, running,"
FW = {"note": "Allwinner ADT-3 again: firmware kind, nothing to fix", "n": 1}


def row(v, msg=A, sig="s1"):
    return {"sig": sig, "v": v, "msg": msg, "n": 1}


class Auto(unittest.TestCase):
    def test_fields(self):
        self.assertEqual(crashes.key_fields(A), ("rs allow", "bound 0", "add-on by shell", "running"))

    def test_update_only_is_a_repeat(self):                          # TV Setup 0.61.1 -> 0.61.2: the same box, the same answer
        self.assertEqual(crashes.firmware_repeat(row("0.61.2", A.replace("sdk 34", "sdk 35")), [row("0.61.1")], {"s1|0.61.1": FW}), "0.61.1")

    def test_cut_list_row(self):                                     # the list cuts msg at 120: "running" was lost once "as -" came before it (a0ef02bf, 0.62.0)
        new = A.replace("rs allow,", "rs allow, as -,")
        hist = [row("0.62.0", new), row("0.61.1")]
        self.assertNotIn("running", new[:110])
        self.assertEqual(crashes.firmware_repeat(row("0.62.0", new[:110]), hist, {"s1|0.61.1": FW}), "0.61.1")
        held = [row("0.62.0", new.replace("as -", "as ignore")), row("0.61.1")]
        self.assertIsNone(crashes.firmware_repeat(row("0.62.0", new[:110]), held, {"s1|0.61.1": FW}))   # TCL's AUTO_START hold: still news

    def test_changed_fields_are_news(self):
        for other in (A.replace("rs allow", "rs -"), A.replace("bound 0", "bound 1"), A.replace("running", "stopped")):
            self.assertIsNone(crashes.firmware_repeat(row("0.61.2", other), [row("0.61.1")], {"s1|0.61.1": FW}))

    def test_needs_a_firmware_note_by_a_person(self):
        self.assertIsNone(crashes.firmware_repeat(row("0.61.2"), [row("0.61.1")], {"s1|0.61.1": {"note": "fixed in abc", "n": 1}}))
        self.assertIsNone(crashes.firmware_repeat(row("0.61.2"), [row("0.61.1")], {"s1|0.61.1": {**FW, "auto": True}}))   # never a chain of guesses
        self.assertIsNone(crashes.firmware_repeat(row("0.61.2"), [row("0.61.1", sig="s2")], {"s2|0.61.1": FW}))            # another TV

    def test_other_crashes_never(self):
        self.assertIsNone(crashes.firmware_repeat(row("0.61.2", "NullPointerException firmware"), [row("0.61.1", "NullPointerException firmware")], {"s1|0.61.1": FW}))


if __name__ == "__main__":
    unittest.main()
