# 06 · Interfaz gráfica

Este documento explica cómo replicar los 3 diseños de referencia: `noticias.png`, `videos.png` y `revistas.png`.

## 1. Paleta de colores (`res/values/colors.xml`)

Los 4 colores de categoría son **exactos**: vienen del campo `datos_api` de las noticias (`objCategoriaNotc.gtColorIdentf`), que es el color oficial del sitio de la UTEQ. El resto sale de las capturas de referencia y es **aproximado**: confírmalo con el cuentagotas de Android Studio o de Vista previa.

| Nombre | Hex aprox. | Uso |
|---|---|---|
| `uteq_verde` | `#1E7B34` | Color principal del tema y de la pestaña activa. |
| `cat_institucional` | `#5A884B` | Categoría "Institucional" (verde). **Exacto**, viene del SQL. |
| `cat_academica` | `#D3D006` | Categoría "Académica" (amarillo). **Exacto**, viene del SQL. |
| `cat_investigacion` | `#CA9E12` | Categoría "Investigación" (mostaza). **Exacto**, viene del SQL. |
| `cat_social` | `#15633C` | Categoría "Social/Cultural" (verde oscuro). **Exacto**, viene del SQL. |
| `revista_titulo` | `#4CAF50` | "Revista Mensual UTEQ". |
| `texto_titulo` | `#424242` | Titulares en negrita. |
| `texto_secundario` | `#616161` | Fecha y pie. |
| `enlace` | `#5B3FA8` | Enlaces subrayados (morado). |
| `icono_azul` | `#4A55C8` | Íconos de calendario, globo y PDF. |
| `youtube_rojo` | `#FF0000` | Ícono de YouTube. |
| `fondo_revistas` | `#FDF3FB` | Fondo lila claro de la pantalla de revistas. |
| `divisor` | `#E0E0E0` | Línea entre ítems. |

**Colores por categoría:** el adaptador elige el color con un `when` que compara la categoría sin importar mayúsculas ni tildes. Si llega una categoría que no conoce, usa `texto_titulo`. Así ninguna noticia se queda sin color.

## 2. Recursos gráficos (`res/drawable/`)

| Recurso | Tipo | De dónde sale |
|---|---|---|
| `logo_uteq_edu.png` | Imagen | Escudo y "UTEQ .edu.ec · Avanzamos junto a ti". Recórtalo de `noticias.png` o descárgalo del sitio uteq.edu.ec. |
| `escudo_uteq.png` | Imagen | Escudo solo. Se recorta de `videos.png`. |
| `logo_youtube_uteq.png` | Imagen | "YouTube UTEQ Noticias". Se recorta de `videos.png`. |
| `ic_calendario.xml` | Vector | Material Icons `calendar_month`, con **File › New › Vector Asset**. |
| `ic_web.xml` | Vector | Material Icons `language` (el globo). |
| `ic_youtube.xml` | Vector | Ícono de YouTube en rojo. Material Icons `smart_display` pintado de `youtube_rojo` sirve. |
| `ic_pdf.xml` | Vector | Material Icons `picture_as_pdf`. |
| `ic_noticias.xml`, `ic_videos.xml`, `ic_revistas.xml` | Vector | Íconos de la barra inferior: `newspaper`, `play_circle` y `menu_book`. |
| `placeholder_imagen.xml` | Vector | Fondo gris que se ve mientras Glide carga la imagen o si la imagen falla. |

## 3. Estructura común de cada pantalla

En los 3 diseños, la cabecera y el pie quedan quietos y solo se desplaza la lista:

```text
┌──────────────────────────────┐
│  Cabecera (fija)             │  <include> de header_uteq o header_youtube
├──────────────────────────────┤
│                              │
│  ListView (se desplaza)      │  ProgressBar y vista de error encima, en el mismo espacio
│                              │
├──────────────────────────────┤
│  UTEQ 2025 (fijo)            │  <include> de footer_uteq
└──────────────────────────────┘
│  Noticias · Videos · Revistas│  BottomNavigationView (en activity_main)
```

- La raíz del fragment es un `LinearLayout` vertical: cabecera (`wrap_content`), un `FrameLayout` con `layout_weight=1` que contiene el `ListView`, el `ProgressBar` y la vista de error, y por último el pie (`wrap_content`).
- En el `ListView` se usa `android:divider="@color/divisor"` y `android:dividerHeight="1dp"`, que es el divisor de los diseños.
- Para la pantalla de revistas, el fondo del fragment es `@color/fondo_revistas`.

## 4. Diseño de cada ítem

### Noticias (`item_noticia.xml`)

```text
Institucional                              ← categoria · 14sp · negrita · color según la categoría
Potencia tu futuro profesional: las…       ← titulo · 16sp · negrita · texto_titulo
        ┌──────────────────┐
        │     portada      │               ← imagen · centrada · 70 % del ancho · 16:9 · centerCrop
        └──────────────────┘
📅 Publicada el: 2026-08-06                ← ic_calendario + fecha · 14sp · negrita
🌐 https://uteq.edu.ec/es/comunicacion/…   ← ic_web + url · 12sp · subrayado · color enlace
```

### Videos (`item_video.xml`)

```text
X Cohorte de imposición de cofias…         ← titulo · 16sp · negrita
        ┌──────────────────┐
        │    miniatura     │               ← imagen · centrada · 70 % del ancho · también se puede tocar
        └──────────────────┘
📅 Publicado el: 2026-11-17                ← "Publicado" (masculino), no "Publicada"
▶ https://www.youtube.com/shorts/…        ← ic_youtube en rojo + url subrayada
```

### Revistas (`item_revista.xml`)

```text
┌──────────┐   Revista Mensual UTEQ        ← titulo · 18sp · negrita · verde · centrado
│          │   📅 Año: 2026 Mes 10         ← "Año: %1$d Mes %2$d"
│ portada  │   📄 https://www.uteq.edu…    ← ic_pdf + url subrayada
│ (vertical)│
└──────────┘
 ~40 % ancho      ~60 % ancho
```

- La raíz es un `LinearLayout` horizontal. A la izquierda, la portada (`ImageView`, de unos 140×190 dp, `centerCrop`); a la derecha, un `LinearLayout` vertical con `layout_weight=1`.
- El mes se muestra como número ("Mes 10"), igual que en el diseño.

## 5. Adaptador (el mismo patrón en las 3 pantallas)

```kotlin
class NoticiaAdapter(
    private val context: Context,
    private var noticias: List<Noticia> = emptyList(),
) : BaseAdapter() {

    fun actualizar(nuevas: List<Noticia>) {
        noticias = nuevas
        notifyDataSetChanged()
    }

    override fun getCount() = noticias.size
    override fun getItem(position: Int) = noticias[position]
    override fun getItemId(position: Int) = noticias[position].id

    override fun getView(position: Int, convertView: View?, parent: ViewGroup): View {
        // Patrón ViewHolder: el layout se infla una sola vez y la vista se reutiliza al hacer scroll
        val vista = convertView ?: LayoutInflater.from(context)
            .inflate(R.layout.item_noticia, parent, false)
            .also { it.tag = ViewHolder(it) }
        val h = vista.tag as ViewHolder
        val n = noticias[position]

        h.categoria.text = n.categoria
        h.categoria.setTextColor(ContextCompat.getColor(context, colorDeCategoria(n.categoria)))
        h.titulo.text = n.titulo
        h.fecha.text = context.getString(R.string.publicada_el, n.fechaPublicacion)
        h.enlace.text = n.url
        h.enlace.setOnClickListener { abrirEnlace(context, n.url) }

        Glide.with(context)
            .load(n.imagen)
            .placeholder(R.drawable.placeholder_imagen)
            .error(R.drawable.placeholder_imagen)
            .centerCrop()
            .into(h.portada)

        return vista
    }

    private class ViewHolder(v: View) {
        val categoria: TextView = v.findViewById(R.id.txtCategoria)
        val titulo: TextView = v.findViewById(R.id.txtTitulo)
        val portada: ImageView = v.findViewById(R.id.imgPortada)
        val fecha: TextView = v.findViewById(R.id.txtFecha)
        val enlace: TextView = v.findViewById(R.id.txtEnlace)
    }
}
```

| Detalle | Motivo |
|---|---|
| `convertView` + `tag` con el ViewHolder | Es la forma correcta de usar ListView: reutiliza vistas y el scroll va fluido. |
| `placeholder` y `error` en Glide | Mientras carga, o si una imagen no existe, se ve un recuadro gris en vez de un hueco. |
| `setOnClickListener` en el enlace y **también en la portada** en videos | Así se cumple R12: el video se abre tocando el enlace o la portada. |
| `ListView.setOnItemClickListener` | No se usa. Se pide tocar **el enlace**, no todo el ítem, y así se evitan conflictos de clic. |

## 6. Abrir enlaces con un Intent (`EnlaceExterno.kt`)

```kotlin
fun abrirEnlace(context: Context, url: String) {
    val intent = Intent(Intent.ACTION_VIEW, url.toUri())
    try {
        context.startActivity(intent)
    } catch (e: ActivityNotFoundException) {
        Toast.makeText(context, R.string.sin_app_para_abrir, Toast.LENGTH_SHORT).show()
    }
}
```

| Tipo de enlace | Qué abre Android |
|---|---|
| Noticia (`https://uteq.edu.ec/...`) | El navegador. |
| Video (`https://www.youtube.com/shorts/...`, `https://youtu.be/...`) | La app de YouTube si está instalada; si no, el navegador. |
| Revista (`https://www.uteq.edu.ec/...pdf`) | El navegador, que muestra o descarga el PDF. |

No se usa `intent.resolveActivity(...)` antes de abrir: desde Android 11 devuelve `null` si no se declara `<queries>` en el manifiesto, y el enlace no se abriría nunca. Con `try/catch` funciona en todas las versiones.

## 7. Textos (`res/values/strings.xml`)

```xml
<string name="app_name">App UTEQ</string>
<string name="tab_noticias">Noticias</string>
<string name="tab_videos">Videos</string>
<string name="tab_revistas">Revistas</string>
<string name="publicada_el">Publicada el: %1$s</string>
<string name="publicado_el">Publicado el: %1$s</string>
<string name="anio_mes">Año: %1$d Mes %2$d</string>
<string name="pie">UTEQ 2025</string>
<string name="error_carga">No se pudo cargar. Revisa tu conexión.</string>
<string name="reintentar">Reintentar</string>
<string name="sin_app_para_abrir">No hay una app para abrir este enlace.</string>
```
