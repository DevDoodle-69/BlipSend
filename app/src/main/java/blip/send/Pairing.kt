package blip.send

import java.security.SecureRandom

class Pairing {

    private var expectedCode: String? = null
    private var expiresAtMs: Long = 0

    fun showPairingCode(): String {
        val code = (100000 + SecureRandom().nextInt(900000)).toString()
        expectedCode = code
        expiresAtMs = System.currentTimeMillis() + 60_000
        return code.chunked(3).joinToString(" ")
    }

    fun verify(typed: String): Boolean {
        val ok = expectedCode != null &&
            typed.replace(" ", "") == expectedCode &&
            System.currentTimeMillis() < expiresAtMs
        expectedCode = null
        return ok
    }
}
