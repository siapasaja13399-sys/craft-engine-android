
package com.craftengine.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val dark = Color.rgb(12, 14, 20)
    private val panel = Color.rgb(25, 28, 37)
    private val gold = Color.rgb(225, 184, 83)
    private val muted = Color.rgb(155, 160, 175)

    private val blue = Color.rgb(35, 105, 220)
    private val lightBlue = Color.rgb(235, 243, 255)
    private val white = Color.WHITE

    private val prefs by lazy {
        getSharedPreferences("craft_settings", MODE_PRIVATE)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showLogin()
    }

    // ================= LOGIN =================

    private fun showLogin() {
        window.statusBarColor = blue
        window.navigationBarColor = white

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(lightBlue)
            gravity = Gravity.CENTER
            setPadding(25, 25, 25, 25)
        }

        val title = TextView(this).apply {
            text = "CRAFT ENGINE"
            textSize = 29f
            setTextColor(blue)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "TRADING MANAGEMENT SYSTEM"
            textSize = 11f
            setTextColor(Color.GRAY)
            gravity = Gravity.CENTER
        }

        root.addView(title)
        root.addView(subtitle)
        space(root, 30)

        val box = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(22, 24, 22, 24)
            background = rounded(white, 20)
        }

        box.addView(textLabel(
            "Welcome Back", 24f, Color.rgb(25, 35, 55), true
        ))

        box.addView(textLabel(
            "Login menggunakan akun Telegram Anda",
            13f, Color.GRAY, false
        ))

        space(box, 20)

        box.addView(textLabel(
            "TELEGRAM ID", 12f, blue, true
        ))

        val telegramId = EditText(this).apply {
            hint = "Masukkan Telegram ID"
            textSize = 14f
            singleLine = true
            inputType = 2
            setPadding(14, 12, 14, 12)
            background = rounded(lightBlue, 10)
        }

        box.addView(telegramId, matchHeight(52))
        space(box, 15)

        box.addView(textLabel(
            "VERIFICATION CODE", 12f, blue, true
        ))

        val verificationCode = EditText(this).apply {
            hint = "Masukkan kode dari bot Telegram"
            textSize = 14f
            singleLine = true
            inputType = 2
            setPadding(14, 12, 14, 12)
            background = rounded(lightBlue, 10)
        }

        box.addView(verificationCode, matchHeight(52))
        space(box, 20)

        val requestButton = Button(this).apply {
            text = "KIRIM KODE VERIFIKASI"
            setTextColor(white)
            background = rounded(blue, 12)
            setOnClickListener {
                if (telegramId.text.isBlank()) {
                    toast("Masukkan Telegram ID terlebih dahulu")
                } else {
                    toast("API pengiriman kode belum dihubungkan")
                }
            }
        }

        box.addView(requestButton, matchHeight(50))
        space(box, 10)

        val loginButton = Button(this).apply {
            text = "VERIFIKASI & LOGIN"
            setTextColor(blue)
            background = rounded(lightBlue, 12)
            setOnClickListener {
                if (telegramId.text.isBlank() ||
                    verificationCode.text.isBlank()
                ) {
                    toast("Lengkapi Telegram ID dan kode verifikasi")
                } else {
                    toast("API verifikasi login belum dihubungkan")
                }
            }
        }

        box.addView(loginButton, matchHeight(50))
        space(box, 12)

        val preview = TextView(this).apply {
            text = "Pratinjau Dashboard"
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(blue)
            setOnClickListener {
                showDashboard()
            }
        }

        box.addView(preview)

        root.addView(box, LinearLayout.LayoutParams(
            -1, -2
        ))

        space(root, 25)

        root.addView(textLabel(
            "SECURE ACCESS • CRAFT TRADER COMMUNITY",
            10f, Color.GRAY, false
        ).apply {
            gravity = Gravity.CENTER
        })

        setContentView(root)
    }

    // ================= DASHBOARD =================

    private fun showDashboard() {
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

        val logo = ImageView(this).apply {
            setImageResource(R.drawable.craft_logo)
            scaleType = ImageView.ScaleType.FIT_CENTER
        }

        content.addView(logo, LinearLayout.LayoutParams(-1, 130))

        content.addView(textLabel(
            "CRAFT ENGINE", 26f, gold, true
        ).apply {
            gravity = Gravity.CENTER
        })

        content.addView(textLabel(
            "TRADING MANAGEMENT SYSTEM",
            10f, Color.LTGRAY, true
        ).apply {
            gravity = Gravity.CENTER
        })

        space(content, 25)

        content.addView(textLabel(
            "TRADING OVERVIEW", 15f, white, true
        ))

        space(content, 10)

        val stats = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        stats.addView(statCard("ACCOUNT BALANCE", "$0.00"), weight())
        stats.addView(spaceView(10), LinearLayout.LayoutParams(10, 1))
        stats.addView(statCard("TOTAL PROFIT", "$0.00"), weight())

        content.addView(stats)
        space(content, 15)

        // DAILY PROFIT

        val dailyCard = card()

        dailyCard.addView(textLabel(
            "DAILY PROFIT MANAGEMENT", 14f, gold, true
        ))

        space(dailyCard, 8)

        dailyCard.addView(textLabel(
            "PROFIT HARI INI", 11f, muted, true
        ))

        dailyCard.addView(textLabel(
            "$0.00", 28f, Color.rgb(80, 205, 135), true
        ))

        space(dailyCard, 10)

        dailyCard.addView(textLabel(
            "TARGET DAILY PROFIT", 11f, muted, true
        ))

        val targetInput = EditText(this).apply {
            hint = "Masukkan target harian"
            textSize = 15f
            inputType = 8194
            setTextColor(white)
            setHintTextColor(muted)
            setPadding(12, 10, 12, 10)
            background = rounded(dark, 10)
            setText(prefs.getString("daily_target", "5.00"))
        }

        dailyCard.addView(targetInput, matchHeight(50))
        space(dailyCard, 10)

        val saveTarget = Button(this).apply {
            text = "SIMPAN TARGET"
            setTextColor(dark)
            background = rounded(gold, 10)
            setOnClickListener {
                val target = targetInput.text.toString().toDoubleOrNull()

                if (target == null || target <= 0) {
                    toast("Masukkan target yang valid")
                } else {
                    prefs.edit()
                        .putString("daily_target", target.toString())
                        .apply()

                    toast("Target tersimpan di perangkat")
                }
            }
        }

        dailyCard.addView(saveTarget, matchHeight(46))

        space(dailyCard, 12)

        dailyCard.addView(textLabel(
            "SISA TARGET: Menunggu data MT5",
            12f, muted, false
        ))

        dailyCard.addView(textLabel(
            "AUTO STOP: BELUM TERHUBUNG",
            12f, gold, true
        ))

        dailyCard.addView(textLabel(
            "Target tercapai akan menghentikan pembukaan transaksi baru setelah integrasi EA aktif.",
            11f, muted, false
        ))

        content.addView(dailyCard)
        space(content, 15)

        // EA CONNECTION

        val statusCard = card()

        statusCard.addView(textLabel(
            "EA CONNECTION", 14f, white, true
        ))

        statusCard.addView(textLabel(
            "● NOT CONNECTED", 12f, gold, true
        ))

        statusCard.addView(textLabel(
            "Hubungkan akun MT5 untuk mulai monitoring.",
            12f, muted, false
        ))

        content.addView(statusCard)
        space(content, 20)

        content.addView(textLabel(
            "MANAGEMENT CENTER", 15f, white, true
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

        space(content, 20)

        content.addView(textLabel(
            "CRAFT TRADER COMMUNITY",
            11f, gold, true
        ).apply {
            gravity = Gravity.CENTER
        })

        scroll.addView(content)
        root.addView(scroll)
        setContentView(root)
    }

    // ================= COMPONENTS =================

    private fun textLabel(
        text: String,
        size: Float,
        color: Int,
        bold: Boolean
    ): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            typeface = if (bold) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
            setPadding(0, 5, 0, 5)
        }
    }

    private fun card(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(17, 16, 17, 16)
            background = rounded(panel, 16)
        }
    }

    private fun statCard(title: String, value: String): LinearLayout {
        val box = card()
        box.addView(textLabel(title, 10f, muted, true))
        box.addView(textLabel(value, 22f, gold, true))
        return box
    }

    private fun featureCard(
        emoji: String,
        title: String
    ): LinearLayout {
        val box = card()
        box.minimumHeight = 85
        box.gravity = Gravity.CENTER_VERTICAL
        box.addView(textLabel(emoji, 23f, white, false))
        box.addView(textLabel(title, 13f, white, true))
        return box
    }

    private fun rounded(color: Int, radius: Int): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
            setStroke(1, Color.rgb(48, 51, 62))
        }
    }

    private fun weight(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(0, -2, 1f)
    }

    private fun matchHeight(height: Int): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(-1, height)
    }

    private fun space(parent: LinearLayout, height: Int) {
        parent.addView(spaceView(height))
    }

    private fun spaceView(height: Int): TextView {
        return TextView(this).apply {
            layoutParams = LinearLayout.LayoutParams(1, height)
        }
    }

    private fun toast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }
}
