package ec.edu.uteq.apputeq.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

/** Una fila de la tabla `videos_youtube` de Supabase. */
@Serializable
data class Video(
    val id: Long,
    val titulo: String,
    @SerialName("fecha_publicacion") val fechaPublicacion: String,
    val url: String,
    val imagen: String,
)
