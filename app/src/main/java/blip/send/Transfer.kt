package blip.send

import java.io.File
import java.security.MessageDigest

object Transfer {

    private const val CHUNK = 64 * 1024

    fun sha256(file: File): String {
        val digest = MessageDigest.getInstance("SHA-256")
        file.inputStream().use { input ->
            val buffer = ByteArray(CHUNK)
            while (true) {
                val read = input.read(buffer)
                if (read <= 0) break
                digest.update(buffer, 0, read)
            }
        }
        return digest.digest().joinToString("") { "%02x".format(it) }
    }

    fun resumeOffset(partial: File): Long {
        return if (partial.exists()) partial.length() else 0L
    }
}
