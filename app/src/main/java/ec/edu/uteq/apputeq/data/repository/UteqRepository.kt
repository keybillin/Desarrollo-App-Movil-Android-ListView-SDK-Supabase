package ec.edu.uteq.apputeq.data.repository

import ec.edu.uteq.apputeq.data.model.Noticia
import ec.edu.uteq.apputeq.data.model.Revista
import ec.edu.uteq.apputeq.data.model.Video
import ec.edu.uteq.apputeq.data.remote.SupabaseProvider
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.postgrest.from
import io.github.jan.supabase.postgrest.query.Columns
import io.github.jan.supabase.postgrest.query.Order

/** Única puerta de acceso a los datos de la UTEQ en Supabase. */
class UteqRepository(
    private val supabase: SupabaseClient = SupabaseProvider.client,
) {

    /** Las 10 noticias más recientes, de la más nueva a la más antigua. */
    suspend fun obtenerNoticias(): List<Noticia> =
        supabase.from(TABLA_NOTICIAS)
            .select(Columns.list("id", "titulo", "categoria", "fecha_publicacion", "url", "imagen")) {
                order("fecha_publicacion", Order.DESCENDING)
                limit(LIMITE)
            }
            .decodeList()

    /** Los 10 videos más recientes, del más nuevo al más antiguo. */
    suspend fun obtenerVideos(): List<Video> =
        supabase.from(TABLA_VIDEOS)
            .select(Columns.list("id", "titulo", "fecha_publicacion", "url", "imagen")) {
                order("fecha_publicacion", Order.DESCENDING)
                limit(LIMITE)
            }
            .decodeList()

    /** Las 10 revistas más recientes, ordenadas por año y, dentro del año, por mes. */
    suspend fun obtenerRevistas(): List<Revista> =
        supabase.from(TABLA_REVISTAS)
            .select(Columns.list("id", "titulo", "anio", "mes", "url", "imagen")) {
                order("anio", Order.DESCENDING)
                order("mes", Order.DESCENDING)
                limit(LIMITE)
            }
            .decodeList()

    private companion object {
        const val TABLA_NOTICIAS = "noticias"
        const val TABLA_VIDEOS = "videos_youtube"
        const val TABLA_REVISTAS = "revistas"
        const val LIMITE = 10L
    }
}
