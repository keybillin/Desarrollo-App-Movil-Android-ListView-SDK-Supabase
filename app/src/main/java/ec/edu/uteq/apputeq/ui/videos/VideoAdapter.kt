package ec.edu.uteq.apputeq.ui.videos

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import ec.edu.uteq.apputeq.R
import ec.edu.uteq.apputeq.data.model.Video
import ec.edu.uteq.apputeq.databinding.ItemVideoBinding
import ec.edu.uteq.apputeq.util.abrirEnlace
import ec.edu.uteq.apputeq.util.cargarImagen
import ec.edu.uteq.apputeq.util.mostrarEnlace

/** Adaptador personalizado: convierte cada Video en una fila del ListView. */
class VideoAdapter : BaseAdapter() {

    private var videos: List<Video> = emptyList()

    /** Reemplaza los datos y redibuja la lista. */
    fun actualizar(nuevos: List<Video>) {
        videos = nuevos
        notifyDataSetChanged()
    }

    override fun getCount() = videos.size
    override fun getItem(position: Int) = videos[position]
    override fun getItemId(position: Int) = videos[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val binding = convertView?.tag as? ItemVideoBinding
            ?: ItemVideoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                .also { it.root.tag = it }
        val video = videos[position]
        val context = parent.context

        with(binding) {
            txtTitulo.text = video.titulo
            imgPortada.cargarImagen(video.imagen)
            imgPortada.setOnClickListener { abrirEnlace(context, video.url) } // La portada también abre el video.
            txtFecha.text = context.getString(R.string.publicado_el, video.fechaPublicacion)
            txtEnlace.mostrarEnlace(video.url)
        }
        return binding.root
    }
}
