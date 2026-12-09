package dev.tvremote.guard

import org.junit.Assert.*
import org.junit.Test

class GuardLogicTest {
    class BadTokenException(m: String) : RuntimeException(m)         // android.jar's is a stub in a unit test

    private fun thrown(vararg frames: Pair<String, String>, cause: Throwable? = null) =
        RuntimeException("boom", cause).apply { stackTrace = frames.map { StackTraceElement(it.first, it.second, "X.java", 1) }.toTypedArray() }

    @Test fun `a throw while an Activity is launched or resumed is left to die`() {
        assertTrue(GuardLogic.inLifecycle(thrown("dev.tvremote.phone.MainActivity" to "onCreate", "android.app.Activity" to "performCreate",
            "android.app.ActivityThread" to "performLaunchActivity")))
        assertTrue(GuardLogic.inLifecycle(thrown("a.B" to "c", "android.app.ActivityThread" to "handleResumeActivity")))
        assertTrue(GuardLogic.inLifecycle(thrown("a.B" to "c", "android.app.servertransaction.TransactionExecutor" to "execute")))
    }

    @Test fun `the cause counts too`() {
        val inner = thrown("a.B" to "c", "android.app.ActivityThread" to "performLaunchActivity")
        assertTrue(GuardLogic.inLifecycle(thrown("x.Y" to "z", cause = inner)))
    }

    @Test fun `a menu tap or a posted job keeps the app alive`() {
        assertFalse(GuardLogic.inLifecycle(thrown("dev.tvremote.phone.PhoneRemote" to "remoteMenu", "android.view.View" to "performClick",
            "android.os.Handler" to "dispatchMessage", "android.os.Looper" to "loop", "android.app.ActivityThread" to "main")))
        assertFalse(GuardLogic.inLifecycle(thrown("a.B" to "c", "android.app.ActivityThread" to "handleMessage")))
    }

    @Test fun `a dialog shown or closed after its screen went away is a gone window`() {
        val show = BadTokenException("Unable to add window -- token is not valid; is your activity running?").apply {
            stackTrace = arrayOf(StackTraceElement("android.view.ViewRootImpl", "setView", "X.java", 1), StackTraceElement("android.app.Dialog", "show", "X.java", 1)) }
        assertTrue(GuardLogic.goneWindow(show))
        val dismiss = IllegalArgumentException("View=DecorView@1[MainActivity] not attached to window manager").apply {
            stackTrace = arrayOf(StackTraceElement("android.view.WindowManagerGlobal", "findViewLocked", "X.java", 1), StackTraceElement("android.app.Dialog", "dismissDialog", "X.java", 1)) }
        assertTrue(GuardLogic.goneWindow(dismiss))
        assertFalse(GuardLogic.goneWindow(IllegalArgumentException("not attached to window manager").apply {
            stackTrace = arrayOf(StackTraceElement("a.B", "c", "X.java", 1)) }))              // the same words from our own code: still reported
        assertFalse(GuardLogic.goneWindow(thrown("android.app.Dialog" to "show")))
    }

    @Test fun `Android's own faults in its calls to the app are known`() {
        val assist = IllegalStateException("Not allowed to start service Intent { act=android.service.voice.VoiceInteractionService }").apply {
            stackTrace = arrayOf(StackTraceElement("android.os.Parcel", "createException", "X.java", 1), StackTraceElement("android.app.ActivityThread", "handleRequestAssistContextExtras", "X.java", 1)) }
        assertTrue(GuardLogic.systemFault(assist))
        val clock = IllegalArgumentException("Receiver not registered: android.widget.TextClock\$1@45ea11").apply {
            stackTrace = arrayOf(StackTraceElement("android.app.LoadedApk", "forgetReceiverDispatcher", "X.java", 1), StackTraceElement("android.widget.TextClock", "onDetachedFromWindow", "X.java", 1)) }
        assertTrue(GuardLogic.systemFault(clock))
        assertFalse(GuardLogic.systemFault(IllegalArgumentException("Receiver not registered: a.B@1").apply {
            stackTrace = arrayOf(StackTraceElement("a.B", "onDestroy", "X.java", 1)) }))         // our own receiver: still reported
        assertFalse(GuardLogic.systemFault(thrown("android.app.ActivityThread" to "handleRequestAssistContextExtras")))
        val paused = NullPointerException("Attempt to read from field 'com.android.server.wm.TaskRecord com.android.server.wm.ActivityRecord.task' on a null object reference").apply {
            stackTrace = arrayOf(StackTraceElement("android.os.Parcel", "createException", "X.java", 1), StackTraceElement("android.os.Parcel", "readException", "X.java", 1),
                StackTraceElement("android.app.IActivityTaskManager\$Stub\$Proxy", "activityPaused", "X.java", 1),
                StackTraceElement("android.app.servertransaction.PauseActivityItem", "postExecute", "X.java", 1)) }   // e19ee5e7
        assertTrue(GuardLogic.systemFault(paused))
        assertFalse(GuardLogic.systemFault(NullPointerException("x").apply {
            stackTrace = arrayOf(StackTraceElement("a.B", "onPause", "X.java", 1), StackTraceElement("android.app.servertransaction.PauseActivityItem", "execute", "X.java", 1)) }))   // our own onPause: still reported
        assertTrue(GuardLogic.systemFault(IllegalArgumentException("width and height must be > 0").apply {
            stackTrace = arrayOf(StackTraceElement("android.graphics.Bitmap", "createBitmap", "X.java", 1), StackTraceElement("android.view.ViewRootImpl", "dumpScreenshot", "X.java", 1),
                StackTraceElement("android.view.ViewRootImpl", "dumpViewAndClick", "X.java", 1)) }))   // realme RMX3300, 6cf50e3d
        assertFalse(GuardLogic.systemFault(IllegalArgumentException("width and height must be > 0").apply {
            stackTrace = arrayOf(StackTraceElement("android.graphics.Bitmap", "createBitmap", "X.java", 1), StackTraceElement("a.B", "draw", "X.java", 1)) }))   // our own bitmap: still reported
        assertTrue(GuardLogic.systemFault(NullPointerException("InputDevice.getName() on a null object reference").apply {
            stackTrace = arrayOf(StackTraceElement("android.view.KeyEvent", "ConvertKey", "KeyEvent.java", 3481), StackTraceElement("android.view.KeyEvent", "dispatch", "KeyEvent.java", 2913)) }))   // HiDPT, e7b94610
        assertFalse(GuardLogic.systemFault(NullPointerException("x").apply {
            stackTrace = arrayOf(StackTraceElement("a.B", "onKeyDown", "X.java", 1), StackTraceElement("android.view.KeyEvent", "dispatch", "X.java", 1)) }))   // our own key code: still reported
    }

    @Test fun `the report has when, app, android, device, thread and the stack`() {
        val r = GuardLogic.report("2026-10-23 10:00:00", "dev.tvremote.phone 0.1.2", "14 (API 34)", "Google sdk", "main", thrown("a.B" to "c"))
        for (k in listOf("time: 2026-10-23 10:00:00", "app: dev.tvremote.phone 0.1.2", "android: 14 (API 34)", "device: Google sdk", "thread: main",
            "RuntimeException: boom", "at a.B.c(X.java:1)")) assertTrue(k, r.contains(k))
    }

    @Test fun `head is the first lines and the same error has the same key`() {
        val t = thrown("a.B" to "1", "a.B" to "2", "a.B" to "3", "a.B" to "4")
        assertEquals(3, GuardLogic.head(t, 3).lines().size)
        assertTrue(GuardLogic.head(t, 3).startsWith("java.lang.RuntimeException: boom"))
        assertEquals(GuardLogic.key(t), GuardLogic.key(thrown("a.B" to "1", "q.R" to "s")))
        assertNotEquals(GuardLogic.key(t), GuardLogic.key(thrown("a.B" to "2")))
    }
}
