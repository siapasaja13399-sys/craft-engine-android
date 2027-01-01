
package com.craftengine.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {

    private val navy = Color.rgb(20, 39, 70)
    private val blue = Color.rgb(42, 105, 190)
    private val paleBlue = Color.rgb(239, 245, 253)
    private val backgroundColor = Color.rgb(247, 249, 252)
    private val white = Color.WHITE
    private val textDark = Color.rgb(35, 48, 68)
    private val muted = Color.rgb(119, 132, 151)
    private val green = Color.rgb(35, 145, 105)
    private val red = Color.rgb(190,  seventy, 70)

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
        window.statusBarColor = navy
        window.navigationBarColor = white

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(25, 25, 25, 25)
            setBackgroundColor(backgroundColor)
        }

        root.addView(TextView(this).apply {
            text = "CRAFT ENGINE"
            textSize = 29f
            setTextColor(navy)
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
        })

        root.addView(label(
            "TRADING MANAGEMENT SYSTEM",
            10f, muted, true
        ).apply {
            gravity = Gravity.CENTER
        })

        space(root, 35)

        val loginCard = card()

        loginCard.addView(label(
            "Welcome Back",
            24f, textDark, true
        ))

        loginCard.addView(label(
            "Masuk menggunakan akun Telegram Anda",
            13f, muted, false
        ))

        space(loginCard, 22)

        loginCard.addView(label(
            "TELEGRAM ID",
            11f, navy, true
        ))

        val telegramId = EditText(this).apply {
            hint = "Masukkan Telegram ID"
            textSize = 14f
            inputType = 2
            setSingleLine(true)
            setTextColor(textDark)
            setHintTextColor(muted)
            setPadding(14, 10, 14, 10)
            background = rounded(paleBlue, 10)
        }

        loginCard.addView(telegramId, fullHeight(52))
        space(loginCard, 15)

        loginCard.addView(label(
            "VERIFICATION CODE",
            11f, navy, true
        ))

        val verificationCode = EditText(this).apply {
            hint = "Masukkan kode dari bot Telegram"
            textSize = 14f
            inputType = 2
            setSingleLine(true)
            setTextColor(textDark)
            setHintTextColor(muted)
            setPadding(14, 10, 14, 10)
            background = rounded(paleBlue, 10)
        }

        loginCard.addView(
            verificationCode,
            fullHeight(52)
        )

        space(loginCard, 20)

        val requestButton = Button(this).apply {
            text = "KIRIM KODE VERIFIKASI"
            isAllCaps = false
            textSize = 14f
            setTextColor(white)
            background = rounded(blue, 10)

            setOnClickListener {
                if (telegramId.text.isBlank()) {
                    toast("Masukkan Telegram ID terlebih dahulu")
                } else {
                    toast("API pengiriman OTP belum dihubungkan")
                }
            }
        }

        loginCard.addView(
            requestButton,
            fullHeight(50)
        )

        space(loginCard, 10)

        val loginButton = Button(this).apply {
            text = "VERIFIKASI & LOGIN"
            isAllCaps = false
            textSize = 14f
            setTextColor(blue)
            background = rounded(paleBlue, 10)

            setOnClickListener {
                if (telegramId.text.isBlank() ||
                    verificationCode.text.isBlank()
                ) {
                    toast("Lengkapi Telegram ID dan kode")
                } else {
                    toast("API verifikasi login belum dihubungkan")
                }
            }
        }

        loginCard.addView(
            loginButton,
            fullHeight(50)
        )

        space(loginCard, 12)

        loginCard.addView(TextView(this).apply {
            text = "Pratinjau Dashboard"
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(blue)
            setPadding(0, 10, 0, 10)

            setOnClickListener {
                showDashboard()
            }
        })

        root.addView(loginCard, fullHeight(-2))

        space(root, 25)

        root.addView(label(
            "SECURE ACCESS  •  CRAFT TRADER COMMUNITY",
            10f, muted, false
        ).apply {
            gravity = Gravity.CENTER
        })

        setContentView(root)
    }

    // ================= DASHBOARD =================

    private fun showDashboard() {
        window.statusBarColor = navy
        window.navigationBarColor = white

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setBackgroundColor(backgroundColor)
        }

        val scroll = ScrollView(this)

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(18, 20, 18, 25)
        }

        // HEADER

        val header = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(16, 15, 16, 15)
            background = rounded(navy, 14)
        }

        val logo = ImageView(this).apply {
            setImageResource(R.mipmap.ic_launcher)
            scaleType = ImageView.ScaleType.FIT_CENTER
        }

        header.addView(logo, LinearLayout.LayoutParams(52, 52))

        val headerText = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(12, 0, 0, 0)
        }

        headerText.addView(label(
            "CRAFT ENGINE",
            19f, white, true
        ))

        headerText.addView(label(
            "TRADING MANAGEMENT SYSTEM",
            9f, Color.rgb(205, 218, 237), true
        ))

        header.addView(headerText)

        content.addView(header)
        space(content, 22)

        content.addView(label(
            "Trading Overview",
            19f, textDark, true
        ))

        content.addView(label(
            "Ringkasan informasi akun trading",
            12f, muted, false
        ))

        space(content, 13)

        val statsTop = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        statsTop.addView(statCard(
            "ACCOUNT BALANCE", "$0.00"
        ), weight())

        statsTop.addView(spaceView(10),
            LinearLayout.LayoutParams(10, 1))

        statsTop.addView(statCard(
            "TOTAL PROFIT", "$0.00"
        ), weight())

        content.addView(statsTop)
        space(content, 10)

        val statsBottom = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        statsBottom.addView(statCard(
            "EQUITY", "$0.00"
        ), weight())

        statsBottom.addView(spaceView(10),
            LinearLayout.LayoutParams(10, 1))

        statsBottom.addView(statCard(
            "TODAY PROFIT", "$0.00"
        ), weight())

        content.addView(statsBottom)

        space(content, 20)

        // BAGIAN SELANJUTNYA ADA DI BAGIAN 2
        // ================= DAILY PROFIT =================

        val dailyCard = card()

        dailyCard.addView(label(
            "Daily Profit Management",
            16f, textDark, true
        ))

        dailyCard.addView(label(
            "Pantau pencapaian target profit harian",
            12f, muted, false
        ))

        space(dailyCard, 12)

        dailyCard.addView(label(
            "PROFIT HARI INI",
            10f, muted, true
        ))

        dailyCard.addView(label(
            "$0.00",
            28f, green, true
        ))

        space(dailyCard, 10)

        dailyCard.addView(label(
            "TARGET DAILY PROFIT",
            10f, muted, true
        ))

        val targetInput = EditText(this).apply {
            hint = "Contoh: 5.00"
            textSize = 15f
            inputType = 8194
            setTextColor(textDark)
            setPadding(13, 10, 13, 10)
            background = rounded(paleBlue, 10)
            setText(prefs.getString("daily_target", "5.00"))
        }

        dailyCard.addView(targetInput, fullHeight(50))
        space(dailyCard, 10)

        val saveTarget = Button(this).apply {
            text = "Simpan Target"
            isAllCaps = false
            setTextColor(white)
            background = rounded(blue, 10)

            setOnClickListener {
                val target = targetInput.text.toString()
                    .toDoubleOrNull()

                if (target == null || !target.isFinite() || target <= 0) {
                    toast("Masukkan target yang valid")
                } else {
                    prefs.edit()
                        .putString("daily_target", target.toString())
                        .apply()

                    toast("Target berhasil disimpan")
                }
            }
        }

        dailyCard.addView(saveTarget, fullHeight(46))

        space(dailyCard, 12)

        dailyCard.addView(label(
            "SISA TARGET: Menunggu data MT5",
            12f, muted, false
        ))

        dailyCard.addView(label(
            "AUTO STOP: BELUM TERHUBUNG",
            12f, blue, true
        ))

        content.addView(dailyCard)
        space(content, 15)

        // ================= EA CONTROL =================

        val eaCard = card()

        eaCard.addView(label(
            "EA Control",
            16f, textDark, true
        ))

        eaCard.addView(label(
            "Kelola status Expert Advisor",
            12f, muted, false
        ))

        space(eaCard, 10)

        val eaStatus = label(
            "", 14f, green, true
        )

        fun updateEaStatus() {
            if (eaEnabled) {
                eaStatus.text = "STATUS: ON"
                eaStatus.setTextColor(green)
            } else {
                eaStatus.text = "STATUS: OFF"
                eaStatus.setTextColor(red)
            }
        }

        updateEaStatus()
        eaCard.addView(eaStatus)

        val eaSwitch = Switch(this).apply {
            text = "Aktifkan Expert Advisor"
            textSize = 14f
            setTextColor(textDark)
            isChecked = eaEnabled

            setOnCheckedChangeListener { _, checked ->
                eaEnabled = checked

                prefs.edit()
                    .putBoolean("ea_enabled", checked)
                    .apply()

                updateEaStatus()

                toast(
                    if (checked)
                        "Status EA disimpan: ON"
                    else
                        "Status EA disimpan: OFF"
                )
            }
        }

        eaCard.addView(eaSwitch)

        space(eaCard, 8)

        eaCard.addView(label(
            "Kontrol ini masih lokal dan belum mengirim perintah ke EA MT5.",
            11f, muted, false
        ))

        content.addView(eaCard)
        space(content, 15)

        // ================= LOT SETTINGS =================

        val lotCard = card()

        lotCard.addView(label(
            "Lot Settings",
            16f, textDark, true
        ))

        lotCard.addView(label(
            "Atur ukuran lot untuk Expert Advisor",
            12f, muted, false
        ))

        space(lotCard, 12)

        lotCard.addView(label(
            "UKURAN LOT",
            10f, muted, true
        ))

        val lotInput = EditText(this).apply {
            hint = "Contoh: 0.01"
            textSize = 15f
            inputType = 8194
            setTextColor(textDark)
            setPadding(13, 10, 13, 10)
            background = rounded(paleBlue, 10)
            setText(prefs.getString("ea_lot", "0.01"))
        }

        lotCard.addView(lotInput, fullHeight(50))
        space(lotCard, 10)

        val saveLot = Button(this).apply {
            text = "Simpan Pengaturan Lot"
            isAllCaps = false
            setTextColor(white)
            background = rounded(blue, 10)

            setOnClickListener {
                val lot = lotInput.text.toString()
                    .toDoubleOrNull()

                if (lot == null || !lot.isFinite() || lot <= 0) {
                    toast("Ukuran lot tidak valid")
                } else {
                    prefs.edit()
                        .putString("ea_lot", lot.toString())
                        .apply()

                    toast("Pengaturan lot berhasil disimpan")
                }
            }
        }

        lotCard.addView(saveLot, fullHeight(46))

        space(lotCard, 8)

        lotCard.addView(label(
            "Pengaturan ini tersimpan di perangkat. Sinkronisasi ke MT5 akan dibuat pada tahap integrasi.",
            11f, muted, false
        ))

        content.addView(lotCard)
        space(content, 15)

        // ================= MT5 CONNECTION =================

        val connectionCard = card()

        connectionCard.addView(label(
            "MT5 Connection",
            16f, textDark, true
        ))

        space(connectionCard, 5)

        connectionCard.addView(label(
            "STATUS: NOT CONNECTED",
            12f, red, true
        ))

        connectionCard.addView(label(
            "Hubungkan akun MetaTrader 5 untuk memulai monitoring.",
            12f, muted, false
        ))

        content.addView(connectionCard)
        space(content, 18)

        // ================= MANAGEMENT CENTER =================

        content.addView(label(
            "Management Center",
            18f, textDark, true
        ))

        content.addView(label(
            "Akses seluruh fitur CRAFT ENGINE",
            12f, muted, false
        ))

        space(content, 12)

        val features = listOf(
            "Dashboard",
            "EA Control",
            "License",
            "Trading History"
        )

        for (i in features.indices step 2) {
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }

            row.addView(featureCard(
                features[i]
            ), weight())

            row.addView(spaceView(10),
                LinearLayout.LayoutParams(10, 1))

            if (i + 1 < features.size) {
                row.addView(featureCard(
                    features[i + 1]
                ), weight())
            }

            content.addView(row)
            space(content, 10)
        }

        space(content, 15)

        content.addView(label(
            "CRAFT TRADER COMMUNITY",
            11f, muted, true
        ).apply {
            gravity = Gravity.CENTER
        })

        scroll.addView(content)
        root.addView(scroll)

        setContentView(root)
    }

    // BAGIAN 3 AKAN MELENGKAPI KOMPONEN PENDUKUNG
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

            typeface = if (bold) {
                Typeface.DEFAULT_BOLD
            } else {
                Typeface.DEFAULT
            }

            setPadding(0, 5, 0, 5)
        }
    }

    // ================= CARD =================

    private fun card(): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(17, 16, 17, 16)
            background = rounded(white, 15)
        }
    }

    private fun statCard(
        title: String,
        value: String
    ): LinearLayout {
        val box = card()

        box.addView(label(
            title,
            10f,
            muted,
            true
        ))

        box.addView(label(
            value,
            22f,
            navy,
            true
        ))

        return box
    }

    // ================= FEATURE MENU =================

    private fun featureCard(
        title: String
    ): LinearLayout {
        val box = card()

        box.minimumHeight = 82
        box.gravity = Gravity.CENTER_VERTICAL

        box.addView(label(
            title,
            14f,
            textDark,
            true
        ))

        box.addView(label(
            "Buka menu",
            10f,
            muted,
            false
        ))

        box.isClickable = true
        box.isFocusable = true

        box.setOnClickListener {
            when (title) {
                "Dashboard" -> showDashboard()

                "EA Control" ->
                    toast("Pengaturan EA tersedia di Dashboard")

                "License" ->
                    toast("Informasi lisensi belum dihubungkan")

                "Trading History" ->
                    toast("Riwayat trading menunggu data MT5")
            }
        }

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
            setStroke(
                1,
                Color.rgb(228, 234, 243)
            )
        }
    }

    // ================= LAYOUT =================

    private fun weight(): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            0,
            -2,
            1f
        )
    }

    private fun fullHeight(
        height: Int
    ): LinearLayout.LayoutParams {
        return LinearLayout.LayoutParams(
            -1,
            height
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
                1,
                height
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
