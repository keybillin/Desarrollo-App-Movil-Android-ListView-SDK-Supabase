package ec.edu.uteq.apputeq.util

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.graphics.Paint
import android.widget.TextView
import android.widget.Toast
import androidx.core.net.toUri
import ec.edu.uteq.apputeq.R

/**
 * Abre un enlace con un Intent implícito: Android elige la app adecuada
 * (navegador, YouTube o el visor de PDF).
 */
fun abrirEnlace(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, url.toUri())
    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        // Si no hay ninguna app que pueda abrirlo, se avisa en lugar de cerrar la app.
        Toast.makeText(context, R.string.sin_app_para_abrir, Toast.LENGTH_SHORT).show()
    }
}

/** Convierte un TextView en enlace: muestra la URL subrayada y la abre al tocarla. */
fun TextView.mostrarEnlace(url: String) {
    text = url
    paintFlags = paintFlags or Paint.UNDERLINE_TEXT_FLAG
    setOnClickListener { abrirEnlace(context, url) }
}
