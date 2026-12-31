data class NearbyDevice(
    val name: String,
    val type: String,
    val address: String,
    val paired: Boolean
)

class DiscoveryExample {

    private val found = mutableMapOf<String, NearbyDevice>()

    fun onAnnouncement(device: NearbyDevice, myOwnAddress: String) {
        if (device.address == myOwnAddress) return
        found[device.address] = device

    }

    fun onDeviceSilent(address: String) {
        found.remove(address)
    }

    fun nearbyDevices(): List<NearbyDevice> = found.values.toList()
}
