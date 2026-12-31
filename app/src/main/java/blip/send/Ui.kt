package blip.send

import android.content.Context
import android.view.View
import android.widget.LinearLayout
import android.widget.TextView

object Ui {

    fun home(context: Context, store: Store): View {
        val root = LinearLayout(context)
        root.orientation = LinearLayout.VERTICAL
        val title = TextView(context)
        title.text = "BlipSend"
        root.addView(title)
        val subtitle = TextView(context)
        subtitle.text = if (store.isTv) "Receive files from your phone" else "Send files to your TV"
        root.addView(subtitle)
        return root
    }
}
