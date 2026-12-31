package blip.send

import android.content.Context

class Store(context: Context) {

    private val prefs = context.getSharedPreferences("blipsend", Context.MODE_PRIVATE)

    val isTv: Boolean
        get() = prefs.getBoolean("is_tv", false)

    val deviceName: String
        get() = prefs.getString("device_name", "My Device") ?: "My Device"

    val deviceType: String
        get() = if (isTv) "Android TV" else "Android Phone"

    fun rememberDevice(address: String, name: String) {
        prefs.edit().putString("device_$address", name).apply()
    }

    fun forgetDevice(address: String) {
        prefs.edit().remove("device_$address").apply()
    }
}
