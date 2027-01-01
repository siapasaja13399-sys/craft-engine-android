
package com.craftengine.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val blue = Color.rgb(35, 105, 220)
    private val darkBlue = Color.rgb(20, 55, 110)
    private val backgroundColor = Color.rgb(242, 246, 253)
    private val white = Color.WHITE
    private val muted = Color.rgb(120, 130, 150)
    private val green = Color.rgb(35, 170, 110)
    private val red = Color.rgb(220, 75, 75)

    private val prefs by lazy {
        getSharedPreferences("craft_settings", MODE_PRIVATE)
    }

    private var eaEnabled = false

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        eaEnabled = prefs.getBoolean("ea_enabled", false)

        showLogin()
    }

    // ================= LOGIN =================

    private fun showLogin() {
        window.statusBarColor = blue
        window.navigationBarColor = white

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(24, 25, 24, 25)
            setBackgroundColor(backgroundColor)
        }

        root.addView(TextView(this).apply {
            text = "CRAFT ENGINE"
            textSize = 30f
            setTextColor(blue)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        })

        root.addView(label(
            "TRADING MANAGEMENT SYSTEM",
            11f, muted, true
        ).apply {
            gravity = Gravity.CENTER
        })

        space(root, 30)

        val box = card()

        box.addView(label(
            "Welcome Back",
            24f, darkBlue, true
        ))

        box.addView(label(
            "Login menggunakan akun Telegram Anda",
            13f, muted, false
        ))

        space(box, 20)

        box.addView(label("TELEGRAM ID", 12f, blue, true))

        val telegramId = EditText(this).apply {
            hint = "Masukkan Telegram ID"
            textSize = 14f
            inputType = 2
            setPadding(14, 10, 14, 10)
            background = rounded(backgroundColor, 10)
        }

        box.addView(telegramId, fullHeight(52))
        space(box, 14)

        box.addView(label(
            "VERIFICATION CODE",
            12f, blue, true
        ))

        val code = EditText(this).apply {
            hint = "Masukkan kode Telegram"
            textSize = 14f
            inputType = 2
            setPadding(14, 10, 14, 10)
            background = rounded(backgroundColor, 10)
        }

        box.addView(code, fullHeight(52))
        space(box, 18)

        val requestButton = Button(this).apply {
            text = "KIRIM KODE VERIFIKASI"
            setTextColor(white)
            background = rounded(blue, 12)

            setOnClickListener {
                if (telegramId.text.isBlank()) {
                    toast("Masukkan Telegram ID")
                } else {
                    toast("API pengiriman OTP belum dihubungkan")
                }
            }
        }

        box.addView(requestButton, fullHeight(50))
        space(box, 10)

        val loginButton = Button(this).apply {
            text = "VERIFIKASI & LOGIN"
            setTextColor(blue)
            background = rounded(
                Color.rgb(225, 237, 255), 12
            )

            setOnClickListener {
                if (telegramId.text.isBlank() ||
                    code.text.isBlank()
                ) {
                    toast("Lengkapi data login")
                } else {
                    toast("API login belum dihubungkan")
                }
            }
        }

        box.addView(loginButton, fullHeight(50))
        space(box, 12)

        val preview = TextView(this).apply {
            text = "Pratinjau Dashboard"
            textSize = 13f
            gravity = Gravity.CENTER
            setTextColor(blue)
            setPadding(0, 10, 0, 10)

            setOnClickListener {
                showDashboard()
            }
        }

        box.addView(preview)

        root.addView(box, fullHeight(-2))

        space(root, 22)

        root.addView(label(
            "SECURE ACCESS • CRAFT TRADER COMMUNITY",
            10f, muted, false
        ).apply {
            gravity = Gravity.CENTER
        })

        setContentView(root)
    }

    // ================= DASHBOARD =================

    private fun showDashboard() {
        window.statusBarColor = blue
        window.navigationBarColor = white

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(backgroundColor)
        }

        val scroll = ScrollView(this)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 20, 18, 20)
        }

        val header = card()

        header.setBackgroundColor(blue)

        header.addView(label(
            "CRAFT ENGINE",
            25f, white, true
        ))

        header.addView(label(
            "TRADING MANAGEMENT SYSTEM",
            10f, white, true
        ))

        content.addView(header)
        space(content, 18)

        content.addView(label(
            "TRADING OVERVIEW",
            16f, darkBlue, true
        ))

        space(content, 10)

        val stats = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        stats.addView(statCard(
            "ACCOUNT BALANCE", "$0.00"
        ), weight())

        stats.addView(spaceView(10),
            LinearLayout.LayoutParams(10, 1))

        stats.addView(statCard(
            "TOTAL PROFIT", "$0.00"
        ), weight())

        content.addView(stats)
        space(content, 14)

        val secondStats = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        secondStats.addView(statCard(
            "EQUITY", "$0.00"
        ), weight())

        secondStats.addView(spaceView(10),
            LinearLayout.LayoutParams(10, 1))

        secondStats.addView(statCard(
            "TODAY PROFIT", "$0.00"
        ), weight())

        content.addView(secondStats)
        space(content, 16)

        // BAGIAN DAILY PROFIT DAN EA CONTROL
        // DILANJUTKAN DI BAGIAN 2
        // ================= DAILY PROFIT =================

        val dailyCard = card()

        dailyCard.addView(label(
            "DAILY PROFIT MANAGEMENT",
            15f, darkBlue, true
        ))

        space(dailyCard, 8)

        dailyCard.addView(label(
            "PROFIT HARI INI",
            11f, muted, true
        ))

        dailyCard.addView(label(
            "$0.00",
            27f, green, true
        ))

        space(dailyCard, 8)

        dailyCard.addView(label(
            "TARGET DAILY PROFIT",
            11f, muted, true
        ))

        val targetInput = EditText(this).apply {
            hint = "Contoh: 5.00"
            textSize = 15f
            inputType = 8194
            setTextColor(darkBlue)
            setPadding(13, 10, 13, 10)
            background = rounded(backgroundColor, 10)
            setText(prefs.getString("daily_target", "5.00"))
        }

        dailyCard.addView(targetInput, fullHeight(50))
        space(dailyCard, 10)

        val saveTarget = Button(this).apply {
            text = "SIMPAN TARGET"
            setTextColor(white)
            background = rounded(blue, 10)

            setOnClickListener {
                val target = targetInput.text.toString()
                    .toDoubleOrNull()

                if (target == null || target <= 0) {
                    toast("Target tidak valid")
                } else {
                    prefs.edit()
                        .putString(
                            "daily_target",
                            target.toString()
                        ).apply()

                    toast("Target berhasil disimpan")
                }
            }
        }

        dailyCard.addView(saveTarget, fullHeight(46))

        space(dailyCard, 10)

        dailyCard.addView(label(
            "SISA TARGET: Menunggu data MT5",
            12f, muted, false
        ))

        dailyCard.addView(label(
            "AUTO STOP: BELUM TERHUBUNG",
            12f, blue, true
        ))

        content.addView(dailyCard)
        space(content, 16)

        // ================= EA CONTROL =================

        val eaCard = card()

        eaCard.addView(label(
            "EA CONTROL",
            16f, darkBlue, true
        ))

        space(eaCard, 8)

        val eaStatus = TextView(this).apply {
            textSize = 15f
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, 8, 0, 8)
        }

        fun updateEaStatus() {
            if (eaEnabled) {
                eaStatus.text = "● EA STATUS: ON"
                eaStatus.setTextColor(green)
            } else {
                eaStatus.text = "● EA STATUS: OFF"
                eaStatus.setTextColor(red)
            }
        }

        updateEaStatus()

        eaCard.addView(eaStatus)

        val eaSwitch = Switch(this).apply {
            text = "Aktifkan Expert Advisor"
            textSize = 14f
            setTextColor(darkBlue)
            isChecked = eaEnabled

            setOnCheckedChangeListener { _, checked ->
                eaEnabled = checked

                prefs.edit()
                    .putBoolean("ea_enabled", checked)
                    .apply()

                updateEaStatus()

                toast(
                    if (checked)
                        "EA diaktifkan di pengaturan aplikasi"
                    else
                        "EA dinonaktifkan di pengaturan aplikasi"
                )
            }
        }

        eaCard.addView(eaSwitch)
        
        space(eaCard, 6)

        eaCard.addView(label(
            "Kontrol ini masih tersimpan secara lokal. Perintah ke EA MT5 akan diaktifkan setelah integrasi server.",
            11f, muted, false
        ))

        content.addView(eaCard)
        space(content, 16)

        // ================= LOT SETTINGS =================

        val lotCard = card()

        lotCard.addView(label(
            "LOT SETTINGS",
            16f, darkBlue, true
        ))

        space(lotCard, 8)

        lotCard.addView(label(
            "UKURAN LOT",
            11f, muted, true
        ))

        val lotInput = EditText(this).apply {
            hint = "Contoh: 0.01"
            textSize = 16f
            inputType = 8194
            setTextColor(darkBlue)
            setPadding(13, 10, 13, 10)
            background = rounded(backgroundColor, 10)
            setText(prefs.getString("ea_lot", "0.01"))
        }

        lotCard.addView(lotInput, fullHeight(50))
        space(lotCard, 10)

        val saveLot = Button(this).apply {
            text = "SIMPAN LOT"
            setTextColor(white)
            background = rounded(blue, 10)

            setOnClickListener {
                val lot = lotInput.text.toString()
                    .toDoubleOrNull()

                if (lot == null || !lot.isFinite() || lot <= 0) {
                    toast("Masukkan ukuran lot yang valid")
                } else {
                    prefs.edit()
                        .putString("ea_lot", lot.toString())
                        .apply()

                    toast("Pengaturan lot tersimpan")
                }
            }
        }

        lotCard.addView(saveLot, fullHeight(46))

        space(lotCard, 8)

        lotCard.addView(label(
            "Perubahan lot saat ini hanya tersimpan di aplikasi, belum dikirim ke EA MT5.",
            11f, muted, false
        ))

        content.addView(lotCard)
        space(content, 16)

        // ================= CONNECTION =================

        val connectionCard = card()

        connectionCard.addView(label(
            "MT5 CONNECTION",
            15f, darkBlue, true
        ))

        connectionCard.addView(label(
            "● NOT CONNECTED",
            13f, red, true
        ))

        connectionCard.addView(label(
            "Hubungkan akun MT5 untuk mengaktifkan monitoring.",
            12f, muted, false
        ))

        content.addView(connectionCard)
        space(content, 16)

        // ================= MANAGEMENT CENTER =================

        content.addView(label(
            "MANAGEMENT CENTER",
            16f, darkBlue, true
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
                features[i].first,
                features[i].second
            ), weight())

            row.addView(spaceView(10),
                LinearLayout.LayoutParams(10, 1))

            if (i + 1 < features.size) {
                row.addView(featureCard(
                    features[i + 1].first,
                    features[i + 1].second
                ), weight())
            }

            content.addView(row)
            space(content, 10)
        }

        // ================= FOOTER =================

        content.addView(label(
            "CRAFT TRADER COMMUNITY",
            11f, blue, true
        ).apply {
            gravity = Gravity.CENTER
        })

        scroll.addView(content)
        root.addView(scroll)

        // Navigasi bawah akan ditambahkan di bagian 3
        setContentView(root)
    }
    // ================= COMPONENTS =================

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
            else
                Typeface.DEFAULT

            setPadding(0, 5, 0, 5)
        }
    }

    private fun card(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(17, 16, 17, 16)
            background = rounded(white, 16)
        }
    }

    private fun statCard(
        title: String,
        value: String
    ): LinearLayout {
        val box = card()

        box.addView(label(
            title, 10f, muted, true
        ))

        box.addView(label(
            value, 22f, blue, true
        ))

        return box
    }

    private fun featureCard(
        emoji: String,
        title: String
    ): LinearLayout {
        val box = card()

        box.minimumHeight = 85
        box.gravity = Gravity.CENTER_VERTICAL

        box.addView(label(
            emoji, 23f, blue, false
        ))

        box.addView(label(
            title, 13f, darkBlue, true
        ))

        return box
    }

    // ================= BACKGROUND =================

    private fun rounded(
        color: Int,
        radius: Int
    ): GradientDrawable {
        return GradientDrawable().apply {
            setColor(color)
            cornerRadius = radius.toFloat()
            setStroke(1, Color.rgb(225, 232, 243))
        }
    }

    // ================= LAYOUT =================

    private fun weight(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            0, -2, 1f
        )
    }

    private fun fullHeight(
        height: Int
    ): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            -1, height
        )
    }

    private fun space(
        parent: LinearLayout,
        height: Int
    ) {
        parent.addView(spaceView(height))
    }

    private fun spaceView(
        height: Int
    ): TextView {
        return TextView(this).apply {
            layoutParams = LinearLayout.LayoutParams(
                1, height
            )
        }
    }

    // ================= MESSAGE =================

    private fun toast(message: String) {
        Toast.makeText(
            this,
            message,
            Toast.LENGTH_SHORT
        ).show()
    }
}
