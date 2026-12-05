package music.ai.recommend.sync

/**
 * The file's own name out of a library path, on either separator.
 *
 * It is part of how a track is described to the phone (see [TrackKey.describe]), so it has to come
 * out the same on every system. Cut at `/` only, a Windows path `C:\Music\a.mp3` came out whole,
 * drive letter and all, and no listen or playlist entry from this machine would have matched the
 * same file on the phone.
 */
internal fun fileNameOf(path: String): String = path.substringAfterLast('/').substringAfterLast('\\')
