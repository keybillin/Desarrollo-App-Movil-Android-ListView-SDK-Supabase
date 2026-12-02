package ec.edu.uteq.apputeq.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Una fila de la tabla `noticias` de Supabase. */
@Serializable
data class Noticia(
    val id: Long,
    val titulo: String,
    val categoria: String,
    @SerialName("fecha_publicacion") val fechaPublicacion: String, // Formato AAAA-MM-DD
    val url: String,
    val imagen: String,
)
