package music.ai.recommend.platform

import java.io.File

/**
 * Which operating system this build is running on, for the few places that differ.
 *
 * Asked by name rather than by probing: the D-Bus services below are a Linux desktop's, and on
 * Windows the question "is there a session bus" is better never asked than answered by a
 * connection attempt that has to time out or throw first.
 */
object HostOs {
    private val name = System.getProperty("os.name").orEmpty().lowercase()

    val isWindows: Boolean = name.startsWith("windows")
    val isLinux: Boolean = name.startsWith("linux")

    /** Where the app keeps its library, models, log and settings: `~/.aimusic` on every system. */
    val dataDir: File = File(System.getProperty("user.home"), ".aimusic")
}

/**
 * How to start ffmpeg and ffprobe.
 *
 * On Linux they come with the package's dependencies and sit on the PATH. On Windows there is no
 * package manager that the installer could ask, so the owner installs them — `winget install
 * Gyan.FFmpeg` — and winget puts its links in a directory that is added to the PATH only for
 * processes started after the install. Looked for there by name too, so an app already open, or
 * started from a shortcut that has not seen the new PATH yet, finds them without a log-out.
 *
 * `-Daimusic.ffmpeg=<directory>` overrides both, for an ffmpeg unpacked somewhere by hand.
 */
object FfmpegTools {
    val ffmpeg: String by lazy { locate("ffmpeg") }
    val ffprobe: String by lazy { locate("ffprobe") }

    private fun locate(tool: String): String {
        val exe = if (HostOs.isWindows) "$tool.exe" else tool
        System.getProperty("aimusic.ffmpeg")?.let { dir ->
            val file = File(dir, exe)
            if (file.isFile) return file.absolutePath
        }
        if (HostOs.isWindows) {
            System.getenv("LOCALAPPDATA")?.let { local ->
                val file = File(local, "Microsoft\\WinGet\\Links\\$exe")
                if (file.isFile) return file.absolutePath
            }
        }
        // A bare name: the system looks it up on the PATH, and on Windows adds the .exe itself.
        return tool
    }
}
