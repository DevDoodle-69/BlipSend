package blip.send

data class NearbyDevice(
    val name: String,
    val type: String,
    val address: String,
    val paired: Boolean
)

class Discovery(private val store: Store) {

    private val found = mutableMapOf<String, NearbyDevice>()

    fun start() {
        announce(store.deviceName, store.deviceType)
        listen()
    }

    fun refresh() {
        found.clear()
        scanLocalNetwork()
    }

    fun stop() {
        stopListening()
    }

    fun onAnnouncement(device: NearbyDevice, myOwnAddress: String) {
        if (device.address == myOwnAddress) return
        found[device.address] = device
    }

    fun onDeviceSilent(address: String) {
        found.remove(address)
    }

    fun nearbyDevices(): List<NearbyDevice> = found.values.toList()

    private fun announce(name: String, type: String) {
    }

    private fun listen() {
    }

    private fun scanLocalNetwork() {
    }

    private fun stopListening() {
    }
}
