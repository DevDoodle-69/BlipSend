package blip.send

import android.app.Activity
import android.os.Bundle

class MainActivity : Activity() {

    private lateinit var discovery: Discovery
    private lateinit var store: Store

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        store = Store(this)
        discovery = Discovery(store)
        setContentView(Ui.home(this, store))
        discovery.start()
    }

    override fun onResume() {
        super.onResume()
        discovery.refresh()
    }

    override fun onDestroy() {
        discovery.stop()
        super.onDestroy()
    }
}
