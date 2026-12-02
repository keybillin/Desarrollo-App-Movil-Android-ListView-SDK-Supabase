package ec.edu.uteq.apputeq.data.remote

import ec.edu.uteq.apputeq.BuildConfig
import io.github.jan.supabase.SupabaseClient
import io.github.jan.supabase.createSupabaseClient
import io.github.jan.supabase.postgrest.Postgrest

/** Cliente único de Supabase para toda la app. */
object SupabaseProvider {

    /** Se crea la primera vez que se usa y después se reutiliza. */
    val client: SupabaseClient by lazy {
        createSupabaseClient(
            supabaseUrl = BuildConfig.SUPABASE_URL,
            supabaseKey = BuildConfig.SUPABASE_KEY,
        ) {
            install(Postgrest) // Solo se consultan tablas: no hace falta Auth, Storage ni Realtime.
        }
    }
}
