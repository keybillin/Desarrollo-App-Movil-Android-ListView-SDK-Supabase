# Plan de desarrollo · App UTEQ (ListView + SDK Supabase)

Plan para la tarea **"Desarrollo de una aplicación móvil Android con ListView y SDK Supabase"** de Sistemas Móviles y Ubicuos (9.º nivel, paralelo B, UTEQ).

- **Estudiante:** Keybillin Caña Zamora
- **Docente:** Cristian Zambrano Vega, PhD
- **Entrega:** un PDF de 4 MB como máximo, el **miércoles 02/12/2026 entre las 00:00 y las 00:10**.

Cada archivo cubre un solo tema. Para trabajar, lee primero el plan de trabajo (07); los demás documentos tienen el detalle de cada parte.

## Índice

| # | Documento | Qué responde |
|---|---|---|
| 01 | [Requisitos](01-requisitos.md) | Qué pide exactamente la actividad y cómo se comprueba cada punto. |
| 02 | [Arquitectura](02-arquitectura.md) | Cómo se organiza la app por dentro y por qué. |
| 03 | [Estructura del proyecto](03-estructura-proyecto.md) | Qué archivos y carpetas hay, y qué hace cada uno. |
| 04 | [Backend en Supabase](04-supabase.md) | Cómo preparar la base de datos con el SQL del profesor. |
| 05 | [Capa de datos](05-capa-datos.md) | Dependencias, modelos, cliente de Supabase y consultas. |
| 06 | [Interfaz gráfica](06-interfaz.md) | Colores, layouts, adaptadores, Glide e Intents de cada pantalla. |
| 07 | [Plan de trabajo](07-plan-trabajo.md) | Orden de las tareas, tiempos y lista de verificación. |
| 08 | [Pruebas y entrega](08-pruebas-y-entrega.md) | Cómo probar, publicar en GitHub y armar el PDF. |

## La app en una frase

Una app nativa en Kotlin con **tres pestañas**: Noticias, Videos y Revistas. Cada pestaña lee de Supabase los **10 registros más recientes** de su tabla y los muestra en un **ListView con un adaptador propio**. Las imágenes se cargan con **Glide** y cada enlace se abre con un **Intent**.

```mermaid
flowchart LR
    U[Usuario] --> APP[App Android<br/>3 pestañas con ListView]
    APP -- "SDK supabase-kt<br/>(consulta de solo lectura)" --> SB[(Supabase<br/>noticias · videos_youtube · revistas)]
    APP -- Glide --> IMG[Imágenes en uteq.edu.ec]
    APP -- Intent ACTION_VIEW --> EXT[Navegador / YouTube / PDF]
```

## Decisiones que ya están tomadas

| Tema | Decisión | Dónde se explica |
|---|---|---|
| Arquitectura | MVVM ligera: Fragment → ViewModel → Repositorio → Supabase | [02](02-arquitectura.md) |
| Navegación | Una sola Activity con barra inferior de 3 pestañas (la actividad no dice cómo navegar) | [02](02-arquitectura.md) |
| Listas | `ListView` + `BaseAdapter` con patrón ViewHolder (lo exige la actividad) | [06](06-interfaz.md) |
| Datos | supabase-kt 3.9.0 con el módulo Postgrest y el motor Ktor OkHttp | [05](05-capa-datos.md) |
| Credenciales | URL y clave pública en `local.properties`, que se exponen en el código con `BuildConfig` | [04](04-supabase.md) |
| Fechas | Se guardan como `String` "AAAA-MM-DD" y se muestran tal cual, igual que en los diseños | [05](05-capa-datos.md) |

## Fuentes de este plan

- La página de la actividad en el SGA, revisada completa el 01/12/2026, incluidas las 3 imágenes de diseño.
- El ZIP de instrucciones `archivo2026112523750.zip`, que trae 4 scripts SQL.
- El entorno de esta Mac: Android Studio 2026.2 (Rabbit), SDK de Android 37, AGP 9.4.1 y Gradle 9.6.0.
- Las versiones de las librerías, consultadas en Maven Central y en Google Maven el 01/12/2026.
