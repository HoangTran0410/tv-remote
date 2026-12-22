package dev.tvremote.phone.media

import android.speech.SpeechRecognizer
import org.junit.Assert.assertEquals
import org.junit.Test

class TalkErrorTest {
    @Test fun silenceListensAgainWhileHeldAndSaysNothingAfter() {
        assertEquals(AfterError.AGAIN, AfterError.of(SpeechRecognizer.ERROR_SPEECH_TIMEOUT, true, 0, 0))
        assertEquals(AfterError.WAIT, AfterError.of(SpeechRecognizer.ERROR_NO_MATCH, true, 10, 0))
        assertEquals(AfterError.NOTHING, AfterError.of(SpeechRecognizer.ERROR_NO_MATCH, false, 0, 0))
    }

    /** #49: a recognizer that fails was reported as "Heard nothing". */
    @Test fun aFailingRecognizerIsTriedOnceMoreThenTheOldWay() {
        for (code in listOf(-1, SpeechRecognizer.ERROR_CLIENT, SpeechRecognizer.ERROR_NETWORK, 12, 13)) {
            assertEquals(AfterError.AGAIN, AfterError.of(code, true, 0, 0))
            assertEquals(AfterError.OLD_WAY, AfterError.of(code, true, 1, 1))
            assertEquals(AfterError.OLD_WAY, AfterError.of(code, false, 0, 0))
        }
        assertEquals(AfterError.OLD_WAY, AfterError.of(SpeechRecognizer.ERROR_INSUFFICIENT_PERMISSIONS, true, 0, 0))
    }
}
