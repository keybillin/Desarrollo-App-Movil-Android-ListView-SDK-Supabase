package ec.edu.uteq.apputeq.ui.noticias

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import androidx.annotation.ColorRes
import androidx.core.content.ContextCompat
import ec.edu.uteq.apputeq.R
import ec.edu.uteq.apputeq.data.model.Noticia
import ec.edu.uteq.apputeq.databinding.ItemNoticiaBinding
import ec.edu.uteq.apputeq.util.cargarImagen
import ec.edu.uteq.apputeq.util.mostrarEnlace
import java.text.Normalizer

/** Adaptador personalizado: convierte cada Noticia en una fila del ListView. */
class NoticiaAdapter : BaseAdapter() {

    private var noticias: List<Noticia> = emptyList()

    /** Reemplaza los datos y redibuja la lista. */
    fun actualizar(nuevas: List<Noticia>) {
        noticias = nuevas
        notifyDataSetChanged()
    }

    override fun getCount() = noticias.size
    override fun getItem(position: Int) = noticias[position]
    override fun getItemId(position: Int) = noticias[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        // Patrón ViewHolder: se infla el diseño una sola vez y se reutiliza al desplazar.
        val binding = convertView?.tag as? ItemNoticiaBinding
            ?: ItemNoticiaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                .also { it.root.tag = it }
        val noticia = noticias[position]
        val context = parent.context

        with(binding) {
            txtCategoria.text = noticia.categoria
            txtCategoria.setTextColor(ContextCompat.getColor(context, colorDeCategoria(noticia.categoria)))
            txtTitulo.text = noticia.titulo.trim()
            imgPortada.cargarImagen(noticia.imagen)
            txtFecha.text = context.getString(R.string.publicada_el, noticia.fechaPublicacion)
            txtEnlace.mostrarEnlace(noticia.url)
        }
        return binding.root
    }

    /** Elige el color de la categoría sin importar mayúsculas ni tildes. */
    @ColorRes
    private fun colorDeCategoria(categoria: String): Int =
        when (normalizar(categoria)) {
            "institucional" -> R.color.cat_institucional
            "academica" -> R.color.cat_academica
            "investigacion" -> R.color.cat_investigacion
            "social/cultural" -> R.color.cat_social
            else -> R.color.texto_titulo
        }

    /** "Académica" -> "academica": quita tildes y pasa a minúsculas. */
    private fun normalizar(texto: String) =
        Normalizer.normalize(texto.trim().lowercase(), Normalizer.Form.NFD)
            .replace(Regex("\\p{Mn}+"), "")
}
