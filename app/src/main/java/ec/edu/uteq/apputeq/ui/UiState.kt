package ec.edu.uteq.apputeq.ui

/** Los 3 estados posibles de una pantalla de lista. */
sealed interface UiState<out T> {
    data object Cargando : UiState<Nothing>
    data class Exito<T>(val datos: List<T>) : UiState<T>
    data object Error : UiState<Nothing>
}
