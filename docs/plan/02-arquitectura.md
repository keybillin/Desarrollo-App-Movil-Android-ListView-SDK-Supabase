# 02 · Arquitectura

## Idea general

La app usa **MVVM ligera** organizada en **tres capas**. Cada capa tiene un solo trabajo y solo habla con la capa de al lado:

```mermaid
flowchart TB
    subgraph UI["Capa de interfaz (ui/)"]
        F[Fragment<br/>muestra la lista] --> A[Adapter<br/>dibuja cada ítem]
    end
    subgraph VM["Capa de estado (ui/…/ViewModel)"]
        V[ViewModel<br/>pide los datos y guarda el estado]
    end
    subgraph DATA["Capa de datos (data/)"]
        R[UteqRepository<br/>las 3 consultas]
        C[SupabaseProvider<br/>cliente único]
        M[Modelos<br/>Noticia · Video · Revista]
    end
    F -- observa el estado --> V
    V -- llama a --> R
    R -- usa --> C
    R -- devuelve --> M
    C -- HTTPS --> S[(Supabase)]
```

| Capa | Qué hace | Qué NO hace |
|---|---|---|
| **Interfaz** (Fragment + Adapter) | Muestra los datos, reacciona a los toques y abre los enlaces. | No consulta Supabase directamente. |
| **Estado** (ViewModel) | Pide los datos al repositorio, guarda si está cargando, si hay datos o si hubo un error, y mantiene esos datos si se gira el teléfono. | No conoce las vistas ni el `Context` de la pantalla. |
| **Datos** (Repositorio + cliente) | Arma las consultas (tabla, columnas, orden, límite) y convierte la respuesta en objetos Kotlin. | No sabe cómo se va a mostrar nada. |

### Por qué esta arquitectura

- **Cumple lo que se pide sin agregar trabajo de más.** Son 3 pantallas que solo leen datos: no hace falta Hilt, ni casos de uso, ni base de datos local.
- **Se entiende al leer el código.** Cada carpeta corresponde a una responsabilidad, y quien revise el repositorio en GitHub ve el orden enseguida.
- **Usa el ViewModel donde aporta.** Si se gira el teléfono, la lista no se vuelve a descargar.
- **Facilita los cambios.** Si cambia una tabla o una columna, solo se toca la capa de datos.

## Navegación

```mermaid
flowchart LR
    MA[MainActivity<br/>BottomNavigationView] --> N[NoticiasFragment]
    MA --> V[VideosFragment]
    MA --> R[RevistasFragment]
```

- Hay **una sola Activity** (`MainActivity`) con una barra inferior de 3 pestañas: Noticias, Videos y Revistas.
- Cada pestaña es un **Fragment** con su propia cabecera, su `ListView` y su pie, como en los diseños.
- Al cambiar de pestaña se hace `replace` del Fragment. Cada pestaña tiene su ViewModel, así que los datos ya descargados se conservan durante la sesión.

**Por qué una barra inferior:** la actividad pide 3 interfaces pero no dice cómo llegar a ellas. Con una barra inferior las 3 quedan a un toque, no hay que diseñar una pantalla extra de menú y es la forma estándar de Material Design.

## Flujo de una pantalla, de principio a fin

```mermaid
sequenceDiagram
    participant F as NoticiasFragment
    participant VM as NoticiasViewModel
    participant R as UteqRepository
    participant S as Supabase
    F->>VM: se abre la pantalla
    VM->>VM: estado = Cargando
    VM->>R: obtenerNoticias()
    R->>S: GET noticias (orden fecha desc, límite 10)
    S-->>R: JSON con 10 filas
    R-->>VM: List<Noticia>
    VM->>VM: estado = Exito(lista)
    VM-->>F: el estado cambia
    F->>F: adapter.actualizar(lista)
    Note over F: Al tocar el enlace → Intent ACTION_VIEW
```

## Estado de cada pantalla

Cada ViewModel expone un solo estado, con uno de estos tres valores:

```kotlin
sealed interface UiState<out T> {
    data object Cargando : UiState<Nothing>
    data class Exito<T>(val datos: List<T>) : UiState<T>
    data class Error(val mensaje: String) : UiState<Nothing>
}
```

| Estado | Qué ve el usuario |
|---|---|
| `Cargando` | Un `ProgressBar` en el centro. |
| `Exito` | La lista con sus ítems. |
| `Error` | Un mensaje ("No se pudo cargar. Revisa tu conexión.") y un botón **Reintentar**. |

El Fragment observa el estado con `lifecycleScope` + `repeatOnLifecycle(STARTED)` y un `StateFlow`.

## Decisiones técnicas

| # | Decisión | Alternativa descartada | Motivo |
|---|---|---|---|
| D1 | `ListView` + `BaseAdapter` con ViewHolder | RecyclerView, Compose | La actividad exige ListView. El ViewHolder evita llamar a `findViewById` en cada scroll. |
| D2 | Una Activity con 3 Fragments | 3 Activities separadas | La barra inferior se dibuja una sola vez y pasar de una pestaña a otra es más fluido. |
| D3 | Un cliente de Supabase único (`object`) | Crear un cliente por pantalla | Así se comparte la conexión y la configuración. |
| D4 | Pedir solo las columnas necesarias | `select *` | `datos_api` es un JSON grande que la app no usa; pedirlo haría la descarga más pesada. |
| D5 | Fechas como `String` | `LocalDate` con kotlinx-datetime | El diseño muestra "AAAA-MM-DD", que es justo lo que devuelve Supabase. Así no hace falta otra librería. |
| D6 | Credenciales en `local.properties` y `BuildConfig` | Escribirlas en el código | Así no se suben a GitHub por descuido ([04](04-supabase.md)). |
| D7 | Motor Ktor **OkHttp** | Motor Android | Es el que recomienda la documentación de supabase-kt para Android. |
