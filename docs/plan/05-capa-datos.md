# 05 · Capa de datos

Este documento cubre las dependencias, la configuración de Gradle, los modelos, el cliente de Supabase y el repositorio.

## 1. Dependencias

Versiones estables consultadas en Maven Central y Google Maven el 01/12/2026. Los números de AGP y Gradle son los de tu proyecto de prueba `MyApplication`.

| Librería | Versión | Para qué |
|---|---|---|
| Android Gradle Plugin | 9.4.1 | Compilar. Trae soporte de Kotlin integrado. |
| Gradle | 9.6.0 | Herramienta de compilación. |
| Plugin `kotlin.plugin.serialization` | 2.4.21 | Generar el código de `@Serializable`. |
| `io.github.jan-tennert.supabase:bom` | 3.9.0 | Fija la misma versión para todos los módulos de Supabase. |
| `io.github.jan-tennert.supabase:postgrest-kt` | (BOM) | Consultar tablas. |
| `io.ktor:ktor-client-okhttp` | 3.6.2 | Motor HTTP que usa el SDK. |
| `com.github.bumptech.glide:glide` | 5.0.10 | Cargar imágenes. |
| `androidx.lifecycle:lifecycle-viewmodel-ktx` | 2.11.1 | `ViewModel` y `viewModelScope`. |
| `androidx.lifecycle:lifecycle-runtime-ktx` | 2.11.1 | `repeatOnLifecycle`. |
| `androidx.fragment:fragment-ktx` | 1.9.1 | Fragments y `by viewModels()`. |
| `com.google.android.material:material` | 1.14.0 | Barra inferior y tema Material 3. |
| `androidx.appcompat:appcompat` | 1.8.0 | Base de la Activity. |
| `androidx.core:core-ktx` | 1.19.1 | Extensiones de Kotlin, como `toUri()`. |

> **Si Gradle se queja** de que el plugin de serialización no coincide con la versión de Kotlin integrada en AGP, usa la versión de Kotlin que indique el error. El resto de la tabla no cambia.

### `gradle/libs.versions.toml` (lo que se agrega)

```toml
[versions]
kotlin = "2.4.21"
supabase = "3.9.0"
ktor = "3.6.2"
glide = "5.0.10"
lifecycle = "2.11.1"
fragment = "1.9.1"

[libraries]
supabase-bom = { group = "io.github.jan-tennert.supabase", name = "bom", version.ref = "supabase" }
supabase-postgrest = { group = "io.github.jan-tennert.supabase", name = "postgrest-kt" }
ktor-client-okhttp = { group = "io.ktor", name = "ktor-client-okhttp", version.ref = "ktor" }
glide = { group = "com.github.bumptech.glide", name = "glide", version.ref = "glide" }
lifecycle-viewmodel-ktx = { group = "androidx.lifecycle", name = "lifecycle-viewmodel-ktx", version.ref = "lifecycle" }
lifecycle-runtime-ktx = { group = "androidx.lifecycle", name = "lifecycle-runtime-ktx", version.ref = "lifecycle" }
fragment-ktx = { group = "androidx.fragment", name = "fragment-ktx", version.ref = "fragment" }

[plugins]
kotlin-serialization = { id = "org.jetbrains.kotlin.plugin.serialization", version.ref = "kotlin" }
```

### `app/build.gradle.kts` (lo importante)

```kotlin
import java.util.Properties

plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.kotlin.serialization)
}

// Lee las credenciales de local.properties (archivo que no se sube a git)
val localProps = Properties().apply {
    rootProject.file("local.properties").takeIf { it.exists() }?.inputStream()?.use { load(it) }
}

android {
    namespace = "ec.edu.uteq.apputeq"
    defaultConfig {
        minSdk = 24
        targetSdk = 37
        buildConfigField("String", "SUPABASE_URL", "\"${localProps.getProperty("SUPABASE_URL", "")}\"")
        buildConfigField("String", "SUPABASE_KEY", "\"${localProps.getProperty("SUPABASE_KEY", "")}\"")
    }
    buildFeatures {
        viewBinding = true   // acceso seguro a las vistas, sin findViewById en los Fragments
        buildConfig = true   // genera la clase BuildConfig con las credenciales
    }
}

dependencies {
    implementation(platform(libs.supabase.bom))
    implementation(libs.supabase.postgrest)
    implementation(libs.ktor.client.okhttp)
    implementation(libs.glide)
    implementation(libs.lifecycle.viewmodel.ktx)
    implementation(libs.lifecycle.runtime.ktx)
    implementation(libs.fragment.ktx)
    // + las que trae la plantilla: core-ktx, appcompat, material, constraintlayout
}
```

### `AndroidManifest.xml`

```xml
<uses-permission android:name="android.permission.INTERNET" />
```

Sin este permiso la app no puede conectarse ni a Supabase ni a las imágenes. Es el error más común.

## 2. Modelos

Cada modelo es una fila de su tabla. Los nombres que difieren de la columna llevan `@SerialName`:

```kotlin
@Serializable
data class Noticia(
    val id: Long,
    val titulo: String,
    val categoria: String,
    @SerialName("fecha_publicacion") val fechaPublicacion: String, // "AAAA-MM-DD"
    val url: String,
    val imagen: String,
)

@Serializable
data class Video(
    val id: Long,
    val titulo: String,
    @SerialName("fecha_publicacion") val fechaPublicacion: String,
    val url: String,
    val imagen: String,
)

@Serializable
data class Revista(
    val id: Long,
    val titulo: String,
    val anio: Int,
    val mes: Int,
    val url: String,
    val imagen: String,
)
```

En la base, las columnas de texto admiten valores nulos, pero los datos del ZIP no traen ninguno (se revisaron los 207 registros). Por eso los campos no son opcionales.

## 3. Cliente de Supabase

```kotlin
object SupabaseProvider {
    val client: SupabaseClient by lazy {
        createSupabaseClient(
            supabaseUrl = BuildConfig.SUPABASE_URL,
            supabaseKey = BuildConfig.SUPABASE_KEY,
        ) {
            install(Postgrest)
        }
    }
}
```

- Se crea con `by lazy`, es decir, la primera vez que se usa, y después se reutiliza.
- Solo se instala **Postgrest**: la app no usa login, archivos ni tiempo real.

## 4. Repositorio

```kotlin
class UteqRepository(
    private val supabase: SupabaseClient = SupabaseProvider.client,
) {
    suspend fun obtenerNoticias(): List<Noticia> =
        supabase.from("noticias")
            .select(Columns.list("id", "titulo", "categoria", "fecha_publicacion", "url", "imagen")) {
                order("fecha_publicacion", Order.DESCENDING)
                limit(LIMITE)
            }
            .decodeList()

    suspend fun obtenerVideos(): List<Video> =
        supabase.from("videos_youtube")
            .select(Columns.list("id", "titulo", "fecha_publicacion", "url", "imagen")) {
                order("fecha_publicacion", Order.DESCENDING)
                limit(LIMITE)
            }
            .decodeList()

    suspend fun obtenerRevistas(): List<Revista> =
        supabase.from("revistas")
            .select(Columns.list("id", "titulo", "anio", "mes", "url", "imagen")) {
                order("anio", Order.DESCENDING)   // primero por año…
                order("mes", Order.DESCENDING)    // …y dentro del año, por mes
                limit(LIMITE)
            }
            .decodeList()

    private companion object { const val LIMITE = 10L }
}
```

| Consulta | Requisito | Por qué así |
|---|---|---|
| `order(...DESCENDING)` + `limit(10)` | R7, R10, R13 | El servidor ordena y recorta, así solo se descargan 10 filas. |
| Dos `order` en revistas | R13 | La actividad pide ordenar por **año y mes**. Si solo se ordena por mes, las ediciones de distintos años se mezclan. |
| `Columns.list(...)` | D4 | Así no se descarga `datos_api`, que es la columna más pesada. |

## 5. ViewModel (el mismo patrón en las 3 pantallas)

```kotlin
class NoticiasViewModel(
    private val repo: UteqRepository = UteqRepository(),
) : ViewModel() {

    private val _estado = MutableStateFlow<UiState<Noticia>>(UiState.Cargando)
    val estado: StateFlow<UiState<Noticia>> = _estado

    init { cargar() }

    fun reintentar() = cargar()

    private fun cargar() {
        _estado.value = UiState.Cargando
        viewModelScope.launch {
            _estado.value = try {
                UiState.Exito(repo.obtenerNoticias())
            } catch (e: Exception) {
                Log.e("NoticiasVM", "Error al cargar noticias", e)
                UiState.Error("No se pudo cargar. Revisa tu conexión.")
            }
        }
    }
}
```

Los ViewModel de videos y revistas son iguales; solo cambia la función del repositorio a la que llaman.
