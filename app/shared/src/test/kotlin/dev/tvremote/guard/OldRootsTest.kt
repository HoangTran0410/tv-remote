package dev.tvremote.guard

import org.junit.Assert.assertEquals
import org.junit.Assert.assertThrows
import org.junit.Test
import java.security.MessageDigest
import java.security.cert.CertificateException
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import javax.net.ssl.X509TrustManager

/** Android 7.0 without Let's Encrypt's root (support 95718268). */
class OldRootsTest {
    /** The CA GitHub's release files came with on 2026-12-27; its signature is checked, not its dates, so this does not go red with time. */
    private val github = javaClass.getResourceAsStream("/github_files_ca.pem")!!.use { CertificateFactory.getInstance("X.509").generateCertificate(it) as X509Certificate }

    private class Fake(val ok: Boolean, val asked: MutableList<Boolean>) : X509TrustManager {
        override fun checkServerTrusted(c: Array<X509Certificate>, t: String) { asked += ok; if (!ok) throw CertificateException("no") }
        override fun checkClientTrusted(c: Array<X509Certificate>, t: String) {}
        override fun getAcceptedIssuers() = arrayOf<X509Certificate>()
    }

    @Test fun thePackedRootIsIsrgX1AndSignsGitHubsFiles() {
        val roots = OldRoots.isrg().acceptedIssuers
        assertEquals(1, roots.size)
        assertEquals("96bcec06264976f37460779acf28c5a7cfe8a3c0aae11a8ffcee05c0bddf08c6",
            MessageDigest.getInstance("SHA-256").digest(roots[0].encoded).joinToString("") { "%02x".format(it) })
        github.verify(roots[0].publicKey)
    }

    @Test fun theTvsOwnRootsAreAskedOnlyWhenOursSaysNoAndNoFromBothIsNo() {
        for ((a, b, asked) in listOf(Triple(true, false, listOf(true)), Triple(false, true, listOf(false, true)))) {
            val seen = mutableListOf<Boolean>()
            OldRoots.Both({ Fake(a, seen) }, { Fake(b, seen) }).checkServerTrusted(arrayOf(github), "RSA")
            assertEquals(asked, seen)
        }
        assertThrows(CertificateException::class.java) {
            OldRoots.Both({ Fake(false, mutableListOf()) }, { Fake(false, mutableListOf()) }).checkServerTrusted(arrayOf(github), "RSA")
        }
    }
}
