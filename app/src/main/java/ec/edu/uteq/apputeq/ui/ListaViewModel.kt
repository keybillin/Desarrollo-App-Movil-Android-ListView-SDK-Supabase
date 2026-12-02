package ec.edu.uteq.apputeq.ui

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

/**
 * Base común de los 3 ViewModel: carga una lista y expone su estado.
 * Cada pantalla solo indica de dónde salen sus datos con [consultar].
 */
abstract class ListaViewModel<T> : ViewModel() {

    private val _estado = MutableStateFlow<UiState<T>>(UiState.Cargando)
    val estado: StateFlow<UiState<T>> = _estado.asStateFlow()

    /** Consulta concreta de cada pantalla (noticias, videos o revistas). */
    protected abstract suspend fun consultar(): List<T>

    /** Pide los datos a Supabase y actualiza el estado. */
    fun cargar() {
        _estado.value = UiState.Cargando
        viewModelScope.launch {
            _estado.value = try {
                UiState.Exito(consultar())
            } catch (e: CancellationException) {
                throw e // Si se cierra la pantalla, la corrutina se cancela con normalidad.
            } catch (e: Exception) {
                Log.e(javaClass.simpleName, "No se pudieron cargar los datos", e)
                UiState.Error
            }
        }
    }
}
