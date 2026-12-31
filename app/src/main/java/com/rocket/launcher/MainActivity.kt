package com.rocket.launcher

import android.app.Activity
import android.os.Bundle
import android.content.Intent
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = Color.rgb(12, 12, 16)
        window.navigationBarColor = Color.rgb(12, 12, 16)

        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.setPadding(32, 55, 32, 30)
        layout.setBackgroundColor(Color.rgb(12, 12, 16))

        val title = TextView(this)
        title.text = "ROCKET"
        title.textSize = 34f
        title.setTextColor(Color.WHITE)
        title.gravity = Gravity.CENTER

        val subtitle = TextView(this)
        subtitle.text = "MINECRAFT BEDROCK LAUNCHER"
        subtitle.textSize = 13f
        subtitle.setTextColor(Color.LTGRAY)
        subtitle.gravity = Gravity.CENTER

        val version = TextView(this)
        version.text = "\nBEDROCK EDITION\n26.70"
        version.textSize = 22f
        version.setTextColor(Color.WHITE)
        version.gravity = Gravity.CENTER

        val button = Button(this)
        button.text = "LAUNCH MINECRAFT"

        button.setOnClickListener {
            val intent = packageManager
                .getLaunchIntentForPackage(
                    "com.mojang.minecraftpe"
                )

            if (intent != null) {
                startActivity(intent)
            } else {
                Toast.makeText(
                    this,
                    "Minecraft не установлен",
                    Toast.LENGTH_LONG
                ).show()
            }
        }

        val status = TextView(this)
        status.text = "\nROCKET LAUNCHER\nReady to play"
        status.textSize = 14f
        status.setTextColor(Color.GRAY)
        status.gravity = Gravity.CENTER

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(version)

        val space = Space(this)
        layout.addView(
            space,
            LinearLayout.LayoutParams(1, 65)
        )

        layout.addView(button)
        layout.addView(status)

        setContentView(layout)
    }
}