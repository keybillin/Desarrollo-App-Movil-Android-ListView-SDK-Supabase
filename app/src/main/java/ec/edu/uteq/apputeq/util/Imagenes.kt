package ec.edu.uteq.apputeq.util

import android.widget.ImageView
import com.bumptech.glide.Glide
import ec.edu.uteq.apputeq.R

/** Descarga una imagen de internet con Glide y la muestra en este ImageView. */
fun ImageView.cargarImagen(url: String) {
    Glide.with(this)
        .load(url)
        .placeholder(R.drawable.placeholder_imagen) // Mientras descarga.
        .error(R.drawable.placeholder_imagen)       // Si la imagen no existe.
        .into(this)
}
