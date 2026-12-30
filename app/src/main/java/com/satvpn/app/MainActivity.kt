
package com.satvpn.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.Button
import android.widget.LinearLayout
import android.widget.TextView

class MainActivity : Activity() {

    private lateinit var status: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(25, 40, 25, 40)
            setBackgroundColor(Color.rgb(8, 15, 35))
        }

        val title = TextView(this).apply {
            text = "SAT VPN"
            textSize = 38f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "SECURE • FAST • PRIVATE"
            textSize = 14f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        status = TextView(this).apply {
            text = "DISCONNECTED"
            textSize = 19f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        val connect = Button(this).apply {
            text = "CONNECT"
            textSize = 20f
            setTextColor(Color.WHITE)
            background = GradientDrawable().apply {
                setColor(Color.rgb(0, 120, 220))
                cornerRadius = 60f
            }

            setOnClickListener {
                status.text =
                    "VPN CORE NOT CONNECTED"
            }
        }

        val server = TextView(this).apply {
            text = "SELECT SERVER"
            textSize = 17f
            setTextColor(Color.CYAN)
            gravity = Gravity.CENTER
        }

        val protocols = TextView(this).apply {
            text = "VLESS | VMess | Trojan | Shadowsocks"
            textSize = 13f
            setTextColor(Color.WHITE)
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(subtitle)
        root.addView(status)
        root.addView(connect)
        root.addView(server)
        root.addView(protocols)

        setContentView(root)
    }
}
