package dev.tvremote.guard

import android.os.Build
import java.security.KeyStore
import java.security.cert.CertificateException
import java.security.cert.CertificateFactory
import java.security.cert.X509Certificate
import javax.net.ssl.HttpsURLConnection
import javax.net.ssl.SSLContext
import javax.net.ssl.TrustManager
import javax.net.ssl.TrustManagerFactory
import javax.net.ssl.X509TrustManager

/**
 * Android 7.0 and older do not know Let's Encrypt's root (ISRG Root X1; Android has it since 7.1.1). GitHub's files and our site stand
 * on it, so on such a TV every download failed with "Trust anchor for certification path not found": no update of TV Setup, no app, no
 * list, no voice pack (support 95718268, 2026-12-27). This adds that one public root beside the TV's own, for every HttpsURLConnection
 * of the app. On Android 8 and newer nothing here runs. A connection with its own socket factory (a TV's pinned certificate) keeps it.
 */
object OldRoots {
    fun install() {
        if (Build.VERSION.SDK_INT >= 26) return                       // 25 is 7.1.0 (without the root) and 7.1.1 (with it)
        try {
            HttpsURLConnection.setDefaultSSLSocketFactory(
                SSLContext.getInstance("TLS").apply { init(null, arrayOf<TrustManager>(Both({ isrg() }, { system() })), null) }.socketFactory)
        } catch (e: Exception) { android.util.Log.w("OldRoots", e) }   // as before then: the TV's own roots only
    }

    /** Trusts what [first] or [second] trusts; each is built at its first use, on the thread that connects, not while the app starts. */
    internal class Both(first: () -> X509TrustManager, second: () -> X509TrustManager) : X509TrustManager {
        private val a by lazy(first)
        private val b by lazy(second)
        override fun checkServerTrusted(chain: Array<X509Certificate>, type: String) =
            try { a.checkServerTrusted(chain, type) } catch (e: CertificateException) { b.checkServerTrusted(chain, type) }
        override fun checkClientTrusted(chain: Array<X509Certificate>, type: String): Unit = throw CertificateException("a client only")
        override fun getAcceptedIssuers(): Array<X509Certificate> = a.acceptedIssuers + b.acceptedIssuers
    }

    internal fun isrg(): X509TrustManager = trust(listOf(ISRG_X1.byteInputStream().use { CertificateFactory.getInstance("X.509").generateCertificate(it) as X509Certificate }))

    /** The TV's own roots, read by hand: the platform's trust manager refuses to be asked without a host name in an app whose net.xml has a <domain-config> (TV Setup). Not the ones a person added, as Android does. */
    private fun system(): X509TrustManager {
        val ca = KeyStore.getInstance("AndroidCAStore").apply { load(null) }
        return trust(ca.aliases().toList().filter { it.startsWith("system:") }.mapNotNull { ca.getCertificate(it) as? X509Certificate })
    }

    internal fun trust(roots: List<X509Certificate>): X509TrustManager {
        val ks = KeyStore.getInstance(KeyStore.getDefaultType()).apply { load(null); roots.forEachIndexed { i, c -> setCertificateEntry("r$i", c) } }
        val f = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm()).apply { init(ks) }
        return f.trustManagers.first { it is X509TrustManager } as X509TrustManager
    }

    /** ISRG Root X1, SHA-256 96:BC:EC:06:26:49:76:F3:74:60:77:9A:CF:28:C5:A7:CF:E8:A3:C0:AA:E1:1A:8F:FC:EE:05:C0:BD:DF:08:C6, until 2035-06-04. */
    private const val ISRG_X1 = "-----BEGIN CERTIFICATE-----\n" +
            "MIIFazCCA1OgAwIBAgIRAIIQz7DSQONZRGPgu2OCiwAwDQYJKoZIhvcNAQELBQAwTzELMAkGA1UEBhMCVVMxKTAnBgNVBAoTIEludGVybmV0IFNlY3VyaXR5IFJlc2Vh" +
            "cmNoIEdyb3VwMRUwEwYDVQQDEwxJU1JHIFJvb3QgWDEwHhcNMTUwNjA0MTEwNDM4WhcNMzUwNjA0MTEwNDM4WjBPMQswCQYDVQQGEwJVUzEpMCcGA1UEChMgSW50ZXJu" +
            "ZXQgU2VjdXJpdHkgUmVzZWFyY2ggR3JvdXAxFTATBgNVBAMTDElTUkcgUm9vdCBYMTCCAiIwDQYJKoZIhvcNAQEBBQADggIPADCCAgoCggIBAK3oJHP0FDfzm54rVygc" +
            "h77ct984kIxuPOZXoHj3dcKi/vVqbvYATyjb3miGbESTtrFj/RQSa78f0uoxmyF+0TM8ukj13Xnfs7j/EvEhmkvBioZxaUpmZmyPfjxwv60pIgbz5MDmgK7iS4+3mX6U" +
            "A5/TR5d8mUgjU+g4rk8Kb4Mu0UlXjIB0ttov0DiNewNwIRt18jA8+o+u3dpjq+sWT8KOEUt+zwvo/7V3LvSye0rgTBIlDHCNAymg4VMk7BPZ7hm/ELNKjD+Jo2FR3qyH" +
            "B5T0Y3HsLuJvW5iB4YlcNHlsdu87kGJ55tukmi8mxdAQ4Q7e2RCOFvu396j3x+UCB5iPNgiV5+I3lg02dZ77DnKxHZu8A/lJBdiB3QW0KtZB6awBdpUKD9jf1b0SHzUv" +
            "KBds0pjBqAlkd25HN7rOrFleaJ1/ctaJxQZBKT5ZPt0m9STJEadao0xAH0ahmbWnOlFuhjuefXKnEgV4We0+UXgVCwOPjdAvBbI+e0ocS3MFEvzG6uBQE3xDk3SzynTn" +
            "jh8BCNAw1FtxNrQHusEwMFxIt4I7mKZ9YIqioymCzLq9gwQbooMDQaHWBfEbwrbwqHyGO0aoSCqI3Haadr8faqU9GY/rOPNk3sgrDQoo//fb4hVC1CLQJ13hef4Y53CI" +
            "rU7m2Ys6xt0nUW7/vGT1M0NPAgMBAAGjQjBAMA4GA1UdDwEB/wQEAwIBBjAPBgNVHRMBAf8EBTADAQH/MB0GA1UdDgQWBBR5tFnme7bl5AFzgAiIyBpY9umbbjANBgkq" +
            "hkiG9w0BAQsFAAOCAgEAVR9YqbyyqFDQDLHYGmkgJykIrGF1XIpu+ILlaS/V9lZLubhzEFnTIZd+50xx+7LSYK05qAvqFyFWhfFQDlnrzuBZ6brJFe+GnY+EgPbk6ZGQ" +
            "3BebYhtF8GaV0nxvwuo77x/Py9auJ/GpsMiu/X1+mvoiBOv/2X/qkSsisRcOj/KKNFtY2PwByVS5uCbMiogziUwthDyC3+6WVwW6LLv3xLfHTjuCvjHIInNzktHCgKQ5" +
            "ORAzI4JMPJ+GslWYHb4phowim57iaztXOoJwTdwJx4nLCgdNbOhdjsnvzqvHu7UrTkXWStAmzOVyyghqpZXjFaH3pO3JLF+l+/+sKAIuvtd7u+Nxe5AW0wdeRlN8NwdC" +
            "jNPElpzVmbUq4JUagEiuTDkHzsxHpFKVK7q4+63SM1N95R1NbdWhscdCb+ZAJzVcoyi3B43njTOQ5yOf+1CceWxG1bQVs5ZufpsMljq4Ui0/1lvh+wjChP4kqKOJ2qxq" +
            "4RgqsahDYVvTH9w7jXbyLeiNdd8XM2w9U/t7y0Ff/9yi0GE44Za4rF2LN9d11TPAmRGunUHBcnWEvgJBQl9nJEiU0Zsnvgc/ubhPgXRR4Xq37Z0j4r7g1SgEEzwxA57d" +
            "emyPxgcYxn/eR44/KJ4EBs+lVDR3veyJm+kXQ99b21/+jh5Xos1AnX5iItreGCc=" +
            "\n-----END CERTIFICATE-----\n"
}
