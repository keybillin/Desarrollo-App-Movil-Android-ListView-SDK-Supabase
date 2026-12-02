package ec.edu.uteq.apputeq.ui

import android.widget.ListView
import androidx.core.view.isVisible
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import ec.edu.uteq.apputeq.databinding.LayoutEstadoBinding
import kotlinx.coroutines.launch

/**
 * Conecta un [ListaViewModel] con su [ListView]: muestra la carga, la lista o el error.
 * Se llama desde onViewCreated de cada Fragment.
 */
fun <T> Fragment.observarLista(
    viewModel: ListaViewModel<T>,
    lista: ListView,
    estado: LayoutEstadoBinding,
    mostrar: (List<T>) -> Unit,
) {
    // El botón Reintentar vuelve a pedir los datos.
    estado.btnReintentar.setOnClickListener { viewModel.cargar() }

    viewLifecycleOwner.lifecycleScope.launch {
        // Solo escucha mientras la pantalla está visible; se detiene sola al salir.
        viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
            viewModel.estado.collect { ui ->
                estado.progreso.isVisible = ui is UiState.Cargando
                estado.vistaError.isVisible = ui is UiState.Error
                lista.isVisible = ui is UiState.Exito
                if (ui is UiState.Exito) mostrar(ui.datos)
            }
        }
    }
}

