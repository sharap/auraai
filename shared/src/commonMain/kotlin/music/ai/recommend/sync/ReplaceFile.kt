package music.ai.recommend.sync

import java.io.File

/**
 * Puts [temporary] in place of [target], whether or not [target] is already there.
 *
 * Every file here that must never be read half-written is written beside itself first and then
 * renamed over the old one. `File.renameTo` does that atomically on Linux and Android — and on
 * Windows refuses outright when the target exists, so there the second save of anything failed:
 * the sync state kept its first answer for ever, and a device id that had to be rewritten came
 * back as no id at all.
 *
 * So: the plain rename first, which is all Linux and Android ever get to. Then, on a refusal, the
 * NIO move, which on Windows is an atomic replace; it is reached only on the desktop, because
 * java.nio.file does not exist on the oldest phones this module still builds for. Last, delete and
 * rename, which leaves a moment with no file at all and is only there for a system that refuses
 * both.
 *
 * @return true when [target] now holds what [temporary] did; [temporary] is gone either way.
 */
fun replaceFile(temporary: File, target: File): Boolean {
    if (temporary.renameTo(target)) return true
    val moved = try {
        java.nio.file.Files.move(
            temporary.toPath(),
            target.toPath(),
            java.nio.file.StandardCopyOption.REPLACE_EXISTING,
            java.nio.file.StandardCopyOption.ATOMIC_MOVE
        )
        true
    } catch (e: Throwable) {
        false
    }
    if (moved) return true
    if (target.delete() && temporary.renameTo(target)) return true
    temporary.delete()
    return false
}
