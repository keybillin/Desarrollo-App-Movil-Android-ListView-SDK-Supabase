# App UTEQ — ListView y SDK de Supabase

App Android nativa en Kotlin que muestra las noticias, los videos y las revistas de la Universidad Técnica Estatal de Quevedo, leídos desde Supabase.

| Noticias | Videos | Revistas |
|---|---|---|
| ![](docs/capturas/01-noticias.png) | ![](docs/capturas/02-videos.png) | ![](docs/capturas/03-revistas.png) |

## Tecnologías

Kotlin · ListView con adaptadores personalizados (BaseAdapter + ViewHolder) · supabase-kt 3.9.0 (Postgrest) · Glide 5 · MVVM con ViewModel y StateFlow · View Binding · Intent para abrir enlaces.

## Cómo ejecutarlo

1. En un proyecto de Supabase, ejecuta en el SQL Editor los scripts de [`docs/sql/`](docs/sql/) en este orden: `01_uteq_tablas.sql`, `uteq_insert_noticias_37.sql`, `uteq_insert_videos_youtube_100.sql`, `uteq_insert_revistas_70.sql` y `zz_correccion_fecha_video.sql`.
2. Agrega a `local.properties` (no se sube a git):
   ```properties
   SUPABASE_URL=https://<REF>.supabase.co
   SUPABASE_KEY=<CLAVE_PUBLICA>
   ```
3. Abre el proyecto en Android Studio y pulsa **Run**.

## Documentación

- [Guía paso a paso del código (PDF)](docs/Guia_Codigo_AppUTEQ.pdf): cada función, botón, texto, enlace y lista con su fragmento de código y para qué sirve.
- [Plan de desarrollo](docs/plan/README.md).
