package dev.tvremote.core

import dev.tvremote.core.adb.Pkg
import org.junit.Assert.assertEquals
import org.junit.Test

class PkgUninstallTest {
    private val no = "Failure [DELETE_FAILED_INTERNAL_ERROR]"

    @Test fun aSystemAppSaysItCameWithTheTv() {
        assertEquals("app:builtin", Pkg.uninstallError({ "package:com.a.b\npackage:com.a.b.c" }, "com.a.b", no))
    }

    @Test fun anythingElseKeepsWhatTheTvSaid() {
        assertEquals(no, Pkg.uninstallError({ "package:com.a.b.c" }, "com.a.b", no))   // pm's filter also matches longer names
        assertEquals(no, Pkg.uninstallError({ "" }, "com.a.b", no))
        assertEquals(no, Pkg.uninstallError({ "cmd: Failure calling service package" }, "com.a.b", no))
        assertEquals("Failure [DELETE_FAILED_DEVICE_POLICY_MANAGER]", Pkg.uninstallError({ "package:com.a.b" }, "com.a.b", "Failure [DELETE_FAILED_DEVICE_POLICY_MANAGER]"))
        assertEquals("uninstall failed", Pkg.uninstallError({ "" }, "com.a.b", ""))
    }
}
