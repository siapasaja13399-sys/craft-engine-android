
package com.craftengine.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val gold = Color.rgb(225, 184, 83)
    private val dark = Color.rgb(12, 14, 20)
    private val panel = Color.rgb(25, 28, 37)
    private val muted = Color.rgb(155, 160, 175)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        window.statusBarColor = dark
        window.navigationBarColor = dark

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(dark)
        }

        val scroll = ScrollView(this)
        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 24, 22, 30)
        }

        // LOGO
        val logo = ImageView(this).apply {
            setImageResource(R.drawable.craft_logo)
            scaleType = ImageView.ScaleType.FIT_CENTER
        }

        content.addView(logo, LinearLayout.LayoutParams(
            -1, 155
        ))

        // BRAND
        content.addView(label(
            "CRAFT ENGINE", 27f, gold, true
        ).apply {
            gravity = Gravity.CENTER
            letterSpacing = 0.08f
        })

        content.addView(label(
            "TRADING MANAGEMENT SYSTEM", 10f,
            Color.LTGRAY, true
        ).apply {
            gravity = Gravity.CENTER
            letterSpacing = 0.18f
        })

        space(content, 25)

        // WELCOME CARD
        val welcome = card()

        welcome.addView(label(
            "WELCOME BACK", 11f, gold, true
        ))

        welcome.addView(label(
            "Your Trading.\nYour Control.", 25f,
            Color.WHITE, true
        ))

        welcome.addView(label(
            "Kelola akun MetaTrader 5 dan pantau\nperforma EA dalam satu aplikasi.",
            13f, muted, false
        ))

        content.addView(welcome)

        space(content, 20)

        // MONITORING TITLE
        content.addView(label(
            "TRADING OVERVIEW", 15f,
            Color.WHITE, true
        ))

        space(content, 10)

        // STATISTICS
        val stats = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        stats.addView(statCard(
            "ACCOUNT BALANCE", "$0.00"
        ), weight())

        stats.addView(spaceView(10), LinearLayout.LayoutParams(10, 1))

        stats.addView(statCard(
            "TOTAL PROFIT", "$0.00"
        ), weight())

        content.addView(stats)

        space(content, 15)

        // EA STATUS
        val statusCard = card()

        statusCard.addView(label(
            "EA CONNECTION", 14f, Color.WHITE, true
        ))

        statusCard.addView(label(
            "●  NOT CONNECTED", 12f, gold, true
        ))

        statusCard.addView(label(
            "Hubungkan akun MT5 untuk mulai monitoring.",
            12f, muted, false
        ))

        content.addView(statusCard)

        space(content, 22)

        // FEATURES
        content.addView(label(
            "MANAGEMENT CENTER", 15f,
            Color.WHITE, true
        ))

        space(content, 10)

        val features = listOf(
            "📊" to "Dashboard",
            "⚙️" to "EA Control",
            "🔐" to "License",
            "📈" to "Trading History"
        )

        for (i in features.indices step 2) {
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }

            row.addView(featureCard(
                features[i].first, features[i].second
            ), weight())

            row.addView(spaceView(10), LinearLayout.LayoutParams(10, 1))

            if (i + 1 < features.size) {
                row.addView(featureCard(
                    features[i + 1].first,
                    features[i + 1].second
                ), weight())
            }

            content.addView(row)
            space(content, 10)
        }

        // FOOTER
        space(content, 18)

        content.addView(label(
            "CRAFT TRADER COMMUNITY",
            11f, gold, true
        ).apply {
            gravity = Gravity.CENTER
        })

        content.addView(label(
            "Community Risk-Aware Fundamental & Technical",
            9f, muted, false
        ).apply {
            gravity = Gravity.CENTER
        })

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    private fun label(
        text: String,
        size: Float,
        color: Int,
        bold: Boolean
    ): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            typeface = if (bold)
                Typeface.DEFAULT_BOLD
            else Typeface.DEFAULT
            setPadding(0, 5, 0, 5)
        }
    }

    private fun card(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(17, 16, 17, 16)
            background = rounded(panel, 16)
        }.also {
            val params = LinearLayout.LayoutParams(-1, -2)
            params.bottomMargin = 2
            it.layoutParams = params
        }
    }

    private fun statCard(
        title: String,
        value: String
    ): LinearLayout {
        val box = card()

        box.addView(label(title, 10f, muted, true))
        box.addView(label(value, 23f, gold, true))

        return box
    }

    private fun featureCard(
        emoji: String,
        title: String
    ): LinearLayout {
        val box = card()

        box.minimumHeight = 85
        box.gravity = Gravity.CENTER_VERTICAL

        box.addView(label(emoji, 23f, Color.WHITE, false))
        box.addView(label(title, 13f, Color.WHITE, true))

        return box
    }

    private fun rounded(
        color: Int,
        radius: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
            setStroke(1, Color.rgb(48, 51, 62))
        }
    }

    private fun weight(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(0, -2, 1f)
    }

    private fun space(
        parent: LinearLayout,
        height: Int
    ) {
        parent.addView(spaceView(height))
    }

    private fun spaceView(height: Int): TextView {
        return TextView(this).apply {
            layoutParams = LinearLayout.LayoutParams(1, height)
        }
    }
}
