package music.ai.recommend.sync

import kotlin.test.Test
import kotlin.test.assertEquals

class FileNamesTest {

    @Test
    fun theNameComesOutTheSameOnEitherSeparator() {
        assertEquals("Песня.mp3", fileNameOf("/home/user/Music/Альбом/Песня.mp3"))
        assertEquals("Песня.mp3", fileNameOf("C:\\Users\\user\\Music\\Альбом\\Песня.mp3"))
        assertEquals("Песня.mp3", fileNameOf("Песня.mp3"))
    }

    /** What the phone is told about a track does not depend on which system the library is on. */
    @Test
    fun aWindowsPathDescribesTheTrackTheWayALinuxOneDoes() {
        fun key(path: String) = TrackKey.describe("", "", fileNameOf(path), 200_000)
        assertEquals(key("/home/user/Music/Artist - Title.flac"), key("D:\\Music\\Artist - Title.flac"))
    }
}
