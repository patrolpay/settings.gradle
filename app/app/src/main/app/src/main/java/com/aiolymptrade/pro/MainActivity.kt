package com.aiolymptrade.pro

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.*
import android.webkit.WebView
import android.webkit.WebViewClient

class MainActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(16, 16, 16, 16)
        }

        val title = TextView(this).apply {
            text = "AI OLYMPTRADE PRO"
            textSize = 23f
            gravity = Gravity.CENTER
        }

        val subtitle = TextView(this).apply {
            text = "SMC + ACI | DEMO"
            textSize = 15f
            gravity = Gravity.CENTER
        }

        val status = TextView(this).apply {
            text = "STATUS: MENUNGGU DATA MARKET"
            textSize = 16f
            gravity = Gravity.CENTER
            setPadding(8, 20, 8, 20)
        }

        val analyze = Button(this).apply {
            text = "ANALISIS MARKET"
            setOnClickListener {
                status.text =
                    "WAIT - Data candle live belum terhubung."
            }
        }

        val browser = WebView(this).apply {
            settings.javaScriptEnabled = true
            webViewClient = WebViewClient()
            loadUrl("https://olymptrade.com/")
        }

        layout.addView(title)
        layout.addView(subtitle)
        layout.addView(status)
        layout.addView(analyze)
        layout.addView(
            browser,
            LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                0,
                1f
            )
        )

        setContentView(layout)
    }
}
