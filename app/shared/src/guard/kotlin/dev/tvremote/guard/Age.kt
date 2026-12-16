package dev.tvremote.guard

/**
 * Whether something stamped at [at] (a file's lastModified, a saved time) is still younger than [ttl]. A stamp AHEAD of now is
 * not young: cheap TV boxes boot with the clock a year ahead and get it corrected seconds later, so what they saved in between
 * would otherwise look fresh until that year came (a list, a guide or a catalog never asked for again, no error anywhere).
 * Lives in the guard source set only because every app compiles it.
 */
object Age {
    fun fresh(at: Long, ttl: Long, now: Long = System.currentTimeMillis()): Boolean = now - at in 0 until ttl

    /**
     * [files] oldest first, each stamp read once. Sorting on `lastModified()` itself reads it again while another thread writes or
     * deletes the same files (a deleted one says 0), and TimSort throws "Comparison method violates its general contract!"
     * (TV Channels' logo cache, census d0d67ddf).
     */
    fun oldestFirst(files: Array<java.io.File>): List<java.io.File> = files.map { it to it.lastModified() }.sortedBy { it.second }.map { it.first }
}
