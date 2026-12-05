package test.kotlin


import main.AnagramDetector
import org.junit.jupiter.api.Assertions.assertTrue
import org.junit.jupiter.api.Test

class AnagramDetectorTest {

    @Test
    fun `listen and silent are anagrams`() {
        val detector = AnagramDetector()

        val result = detector.areAnagrams("listen", "silent")

        assertTrue(result)
    }

}