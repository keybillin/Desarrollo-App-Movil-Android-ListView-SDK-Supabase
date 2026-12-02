package ec.edu.uteq.apputeq.data.model

import kotlinx.serialization.Serializable

/** Una fila de la tabla `revistas` de Supabase. */
@Serializable
data class Revista(
    val id: Long,
    val titulo: String,
    val anio: Int,
    val mes: Int,
    val url: String,
    val imagen: String,
)
