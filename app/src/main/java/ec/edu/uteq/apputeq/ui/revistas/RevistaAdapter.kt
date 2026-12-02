package ec.edu.uteq.apputeq.ui.revistas

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.BaseAdapter
import ec.edu.uteq.apputeq.R
import ec.edu.uteq.apputeq.data.model.Revista
import ec.edu.uteq.apputeq.databinding.ItemRevistaBinding
import ec.edu.uteq.apputeq.util.cargarImagen
import ec.edu.uteq.apputeq.util.mostrarEnlace

/** Adaptador personalizado: convierte cada Revista en una fila del ListView. */
class RevistaAdapter : BaseAdapter() {

    private var revistas: List<Revista> = emptyList()

    /** Reemplaza los datos y redibuja la lista. */
    fun actualizar(nuevas: List<Revista>) {
        revistas = nuevas
        notifyDataSetChanged()
    }

    override fun getCount() = revistas.size
    override fun getItem(position: Int) = revistas[position]
    override fun getItemId(position: Int) = revistas[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        val binding = convertView?.tag as? ItemRevistaBinding
            ?: ItemRevistaBinding.inflate(LayoutInflater.from(parent.context), parent, false)
                .also { it.root.tag = it }
        val revista = revistas[position]
        val context = parent.context

        with(binding) {
            imgPortada.cargarImagen(revista.imagen)
            txtTitulo.text = revista.titulo
            txtAnioMes.text = context.getString(R.string.anio_mes, revista.anio, revista.mes)
            txtEnlace.mostrarEnlace(revista.url)
        }
        return binding.root
    }
}
