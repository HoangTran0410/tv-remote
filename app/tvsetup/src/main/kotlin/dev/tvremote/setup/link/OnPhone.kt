package dev.tvremote.setup.link

/** TV Setup installed on a phone by mistake (the census sees it): ask once whether they meant the Phone app. Not blocking. */
object OnPhone {
    const val APK = "https://github.com/HoangTran0410/tv-remote/releases/latest/download/tv-remote.apk"
    const val PHONE_PKG = "dev.tvremote.phone"

    /** Ask only on a device that is not a TV, and until the person said "use it here"; [failed] (no ADB link): again, as it does not work here. */
    fun shouldAsk(isTv: Boolean, stay: Boolean, failed: Boolean = false) = !isTv && (!stay || failed)
}
