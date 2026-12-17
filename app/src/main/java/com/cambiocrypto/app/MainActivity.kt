package com.cambiocripto.app

import android.annotation.SuppressLint
import android.os.Bundle
import android.util.Log
import android.webkit.WebView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {

    @SuppressLint("SetJavaScriptEnabled")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        try {
            WindowCompat.setDecorFitsSystemWindows(window, true)

            val webView = WebView(this)
            setContentView(webView)

            ViewCompat.setOnApplyWindowInsetsListener(webView) { view, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                view.setPadding(
                    systemBars.left,
                    systemBars.top,
                    systemBars.right,
                    systemBars.bottom
                )
                insets
            }

            webView.settings.javaScriptEnabled = true
            webView.settings.domStorageEnabled = true

            val testHtml = """
                <!DOCTYPE html>
                <html lang="es">
                <body style="background:#0b0e14;color:#f8fafc;font-family:sans-serif;padding:24px;">
                  <h2>Prueba WebView OK</h2>
                  <p>Si ves esto sin cerrarse, el contenedor WebView funciona.</p>
                </body>
                </html>
            """.trimIndent()

            webView.loadDataWithBaseURL(null, testHtml, "text/html", "utf-8", null)
        } catch (ex: Throwable) {
            Log.e("CambioCryptoCrash", "Error al iniciar MainActivity/WebView", ex)
            val fallbackView = TextView(this).apply {
                setPadding(48, 96, 48, 48)
                text = "Error en arranque:\n${ex.javaClass.simpleName}: ${ex.message}"
            }
            setContentView(fallbackView)
        }
    }
}
