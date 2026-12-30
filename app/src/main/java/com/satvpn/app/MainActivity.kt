
package com.satvpn.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.ViewGroup
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private var connected = false
    private lateinit var status: TextView
    private lateinit var connectButton: Button

    private val bgColor = Color.rgb(8, 15, 35)
    private val blue = Color.rgb(0, 190, 255)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(25, 35, 25, 35)
            setBackgroundColor(bgColor)
        }

        val title = TextView(this).apply {
            text = "SAT VPN"
            textSize = 36f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "SECURE • FAST • PRIVATE"
            textSize = 13f
            setTextColor(blue)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "DISCONNECTED"
            textSize = 18f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.LTGRAY)
            gravity = Gravity.CENTER
        }

        connectButton = Button(this).apply {
            text = "CONNECT"
            textSize = 20f
            setTextColor(Color.WHITE)
            background = GradientDrawable().apply {
                setColor(Color.rgb(0, 120, 220))
                cornerRadius = 60f
            }
            setOnClickListener {
                connected = !connected
                updateStatus()
            }
        }

        val serverTitle = createText(
            "SERVER LOCATION",
            16f,
            Color.WHITE
        )

        val server = createText(
            "Select VPN Configuration",
            14f,
            blue
        )

        val protocols = createText(
            "VLESS  •  VMess  •  Trojan  •  Shadowsocks",
            13f,
            Color.LTGRAY
        )

        val footer = createText(
            "SAT VPN © 2026",
            12f,
            Color.GRAY
        )

        root.addView(title, matchWrap())
        root.addView(subtitle, matchWrap())
        root.addView(space(35), matchWrap())
        root.addView(status, matchWrap())
        root.addView(space(15), matchWrap())

        root.addView(
            connectButton,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                65
            ).apply {
                setMargins(15, 10, 15, 25)
            }
        )

        root.addView(serverTitle, matchWrap())
        root.addView(space(8), matchWrap())
        root.addView(server, matchWrap())
        root.addView(space(30), matchWrap())
        root.addView(protocols, matchWrap())
        root.addView(space(40), matchWrap())
        root.addView(footer, matchWrap())

        setContentView(root)
    }

    private fun createText(
        value: String,
        size: Float,
        color: Int
    ): TextView {
        return TextView(this).apply {
            text = value
            textSize = size
            setTextColor(color)
            gravity = Gravity.CENTER
        }
    }

    private fun space(height: Int): TextView {
        return TextView(this).apply {
            this.height = height
        }
    }

    private fun matchWrap(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            ViewGroup.LayoutParams.WRAP_CONTENT
        )
    }

    private fun updateStatus() {
        if (connected) {
            status.text = "READY TO CONNECT"
            status.setTextColor(blue)
            connectButton.text = "DISCONNECT"
        } else {
            status.text = "DISCONNECTED"
            status.setTextColor(Color.LTGRAY)
            connectButton.text = "CONNECT"
        }
    }
}
