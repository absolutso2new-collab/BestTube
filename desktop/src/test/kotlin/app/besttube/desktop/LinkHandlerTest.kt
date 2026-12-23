package app.besttube.desktop

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class LinkHandlerTest {
    @Test
    fun linksBecomeYouTubeLinks() {
        val w = "https://www.youtube.com/watch?v=dQw4w9WgXcQ"
        assertEquals(w, LinkHandler.clean("besttube://www.youtube.com/watch?v=dQw4w9WgXcQ"))
        assertEquals(w, LinkHandler.clean("besttube:https://www.youtube.com/watch?v=dQw4w9WgXcQ"))
        assertEquals(w, LinkHandler.clean("besttube://https//www.youtube.com/watch?v=dQw4w9WgXcQ".replace("https//", "https://")))
        assertEquals(w, LinkHandler.clean("besttube://watch?v=dQw4w9WgXcQ"))
        assertEquals(w, LinkHandler.clean("besttube://dQw4w9WgXcQ"))
        assertEquals("https://youtu.be/dQw4w9WgXcQ", LinkHandler.clean("\"https://youtu.be/dQw4w9WgXcQ\""))
        assertEquals("https://m.youtube.com/@chan", LinkHandler.clean("besttube://m.youtube.com/@chan"))
        assertNull(LinkHandler.clean("https://example.com/watch?x=1"))
        assertNull(LinkHandler.clean("--tray"))
        assertEquals(w, LinkHandler.fromArgs(arrayOf("--tray", "besttube://www.youtube.com/watch?v=dQw4w9WgXcQ")))
    }
}
