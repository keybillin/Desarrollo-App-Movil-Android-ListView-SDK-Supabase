# 03 · Estructura del proyecto

## Datos del proyecto en Android Studio

Crea el proyecto con **File › New › New Project › Empty Views Activity**. No uses "Empty Activity", porque esa plantilla trae Compose.

| Campo | Valor |
|---|---|
| Name | `AppUTEQ` |
| Package name | `ec.edu.uteq.apputeq` |
| Save location | `/Users/keybidigital/UTQ_KEY/Android Studio/AppUTEQ` |
| Language | Kotlin |
| Minimum SDK | API 24 (Android 7.0) |
| Build configuration language | Kotlin DSL (`build.gradle.kts`) + Version Catalog |

## Árbol de archivos

Los archivos marcados con ★ los creas tú; el resto los genera la plantilla.

```text
AppUTEQ/
├── README.md                          ★ descripción del proyecto, capturas y cómo ejecutarlo
├── docs/                              ★ este plan, copiado aquí al final
├── local.properties                   (no se sube a git) aquí van SUPABASE_URL y SUPABASE_KEY
├── gradle/libs.versions.toml          versiones de todas las dependencias
├── build.gradle.kts                   plugins del proyecto
└── app/
    ├── build.gradle.kts               dependencias, BuildConfig y minSdk
    └── src/main/
        ├── AndroidManifest.xml        permiso INTERNET y MainActivity
        ├── java/ec/edu/uteq/apputeq/
        │   ├── MainActivity.kt                    ★ barra inferior y cambio de Fragments
        │   ├── data/
        │   │   ├── model/
        │   │   │   ├── Noticia.kt                 ★ @Serializable, columnas de "noticias"
        │   │   │   ├── Video.kt                   ★ @Serializable, columnas de "videos_youtube"
        │   │   │   └── Revista.kt                 ★ @Serializable, columnas de "revistas"
        │   │   ├── remote/
        │   │   │   └── SupabaseProvider.kt        ★ object con el cliente único de Supabase
        │   │   └── repository/
        │   │       └── UteqRepository.kt          ★ las 3 consultas (orden y límite 10)
        │   ├── ui/
        │   │   ├── common/
        │   │   │   ├── UiState.kt                 ★ Cargando / Exito / Error
        │   │   │   └── EnlaceExterno.kt           ★ función que abre una URL con un Intent
        │   │   ├── noticias/
        │   │   │   ├── NoticiasFragment.kt        ★
        │   │   │   ├── NoticiasViewModel.kt       ★
        │   │   │   └── NoticiaAdapter.kt          ★ BaseAdapter + ViewHolder
        │   │   ├── videos/
        │   │   │   ├── VideosFragment.kt          ★
        │   │   │   ├── VideosViewModel.kt         ★
        │   │   │   └── VideoAdapter.kt            ★
        │   │   └── revistas/
        │   │       ├── RevistasFragment.kt        ★
        │   │       ├── RevistasViewModel.kt       ★
        │   │       └── RevistaAdapter.kt          ★
        └── res/
            ├── layout/
            │   ├── activity_main.xml              ★ contenedor + BottomNavigationView
            │   ├── fragment_noticias.xml          ★ cabecera, ListView, pie, carga y error
            │   ├── fragment_videos.xml            ★
            │   ├── fragment_revistas.xml          ★
            │   ├── item_noticia.xml               ★ diseño de un ítem de noticia
            │   ├── item_video.xml                 ★
            │   ├── item_revista.xml               ★ portada a la izquierda, datos a la derecha
            │   ├── header_uteq.xml                ★ cabecera de noticias (un logo centrado)
            │   ├── header_youtube.xml             ★ cabecera de videos y revistas (escudo + YouTube)
            │   └── footer_uteq.xml                ★ "UTEQ 2025"
            ├── menu/bottom_nav.xml                ★ las 3 pestañas
            ├── drawable/                          ★ íconos vectoriales y logos (ver doc 06)
            └── values/
                ├── colors.xml                     ★ paleta institucional
                ├── strings.xml                    ★ todos los textos visibles
                └── themes.xml                     tema Material 3 con los colores UTEQ
```

## Qué hace cada pieza

### Datos (`data/`)

| Archivo | Responsabilidad | Depende de |
|---|---|---|
| `Noticia.kt`, `Video.kt`, `Revista.kt` | Representan una fila de su tabla. Los nombres coinciden con las columnas de la base (con `@SerialName` cuando el nombre en Kotlin es distinto). | kotlinx.serialization |
| `SupabaseProvider.kt` | Crea **una sola vez** el cliente de Supabase con la URL y la clave de `BuildConfig`, e instala el módulo Postgrest. | supabase-kt, BuildConfig |
| `UteqRepository.kt` | Tiene `obtenerNoticias()`, `obtenerVideos()` y `obtenerRevistas()`, todas `suspend`. En cada una define la tabla, las columnas, el orden y `limit(10)`. | SupabaseProvider, modelos |

### Interfaz (`ui/`)

| Archivo | Responsabilidad |
|---|---|
| `MainActivity.kt` | Infla `activity_main`, conecta la barra inferior y muestra Noticias al abrir la app. |
| `XxxFragment.kt` | Infla su layout, crea el adaptador, observa el `UiState` del ViewModel y cambia entre carga, lista y error. |
| `XxxViewModel.kt` | Al crearse llama al repositorio dentro de `viewModelScope`, guarda el resultado en un `StateFlow<UiState>` y tiene la función `reintentar()`. |
| `XxxAdapter.kt` | Hereda de `BaseAdapter`, usa el patrón ViewHolder, carga las imágenes con Glide y asigna los clics de los enlaces. |
| `EnlaceExterno.kt` | Función `abrirEnlace(context, url)` que lanza un `Intent.ACTION_VIEW` y muestra un `Toast` si no hay ninguna app que pueda abrirlo. |
| `UiState.kt` | Los tres estados posibles de una pantalla. |

## Convenciones

- **Nombres en español** para lo que es del dominio (`Noticia`, `obtenerRevistas`) y nombres estándar de Android para lo técnico (`Fragment`, `Adapter`, `ViewModel`).
- **Ningún texto visible escrito en el código:** todos van en `strings.xml`, como `publicada_el` = "Publicada el: %1$s".
- **Ningún color escrito en los layouts:** se usa `@color/...` de `colors.xml`.
- **Commits pequeños** con mensajes en imperativo, por ejemplo "Agrega pantalla de noticias".
- Las **credenciales no se suben nunca a GitHub** (ver [04](04-supabase.md)).
