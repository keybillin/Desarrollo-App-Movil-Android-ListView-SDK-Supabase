# 01 · Requisitos

Esta es la lista de todo lo que pide la actividad. Cada requisito tiene un código (R1, R2…) que los demás documentos usan para referirse a él. La última columna dice cómo comprobar que está cumplido.

## Requisitos técnicos generales

| Código | Requisito | Cómo se comprueba |
|---|---|---|
| R1 | App nativa hecha en Android Studio con **Kotlin**. | El proyecto solo tiene código `.kt`. |
| R2 | Consumir Supabase con el **SDK de Kotlin** (supabase-kt). El enunciado dice "kitlin" por error. | Las consultas usan `supabase.from(...).select`, no peticiones HTTP armadas a mano. |
| R3 | **ListView con adaptadores personalizados.** | Cada pantalla tiene un `ListView` y una clase que hereda de `BaseAdapter`. No se usan RecyclerView ni Compose. |
| R4 | Cargar las imágenes desde Internet con **Glide**. | Las portadas aparecen en las 3 pantallas y el código llama a `Glide.with(...)`. |
| R5 | Seguir los diseños de referencia y los **colores institucionales**. | Comparar las capturas finales con las 3 imágenes de referencia (ver [06](06-interfaz.md)). |
| R6 | Abrir los enlaces con un **Intent**. | Al tocar un enlace se abre el navegador, YouTube o el visor de PDF. |

## Pantalla de noticias

| Código | Requisito | Cómo se comprueba |
|---|---|---|
| R7 | Leer de la tabla `noticias` las **10 últimas**, ordenadas por `fecha_publicacion` de más nueva a más vieja. | Aparecen 10 ítems y el primero es el de fecha 2026-08-06. |
| R8 | Cada ítem muestra **categoría, titular, imagen de portada, fecha de publicación y enlace**. | Los 5 datos se ven en cada ítem. |
| R9 | Al tocar el enlace, la noticia se abre en el navegador. | Prueba manual con 2 noticias. |

## Pantalla de videos

| Código | Requisito | Cómo se comprueba |
|---|---|---|
| R10 | Leer de la tabla `videos_youtube` los **10 últimos**, por `fecha_publicacion` descendente. | Aparecen 10 ítems; el primero es de 2026-11-17, una vez corregida esa fecha en la base (ver [04](04-supabase.md)). |
| R11 | Cada ítem muestra **título, imagen de portada, fecha de publicación y enlace**. | Los 4 datos se ven en cada ítem. |
| R12 | Al tocar **el enlace o la portada**, el video se abre en YouTube o en el navegador. | Prueba manual tocando el enlace y también la portada. |

## Pantalla de revistas

| Código | Requisito | Cómo se comprueba |
|---|---|---|
| R13 | Leer de la tabla `revistas` las **10 últimas ediciones**, ordenadas por `anio` y luego por `mes`, las dos descendentes. | El primer ítem es "Año: 2026 Mes 10" y el último "Año: 2026 Mes 1". |
| R14 | Cada ítem muestra **portada, título, año, mes y enlace**. | Los 5 datos se ven en cada ítem. |
| R15 | Portada a la izquierda e información a la derecha. | Comparar con la imagen `revistas.png`. |
| R16 | Al tocar el enlace, el PDF de la edición se abre en el navegador. | Prueba manual con 2 revistas. |

## Producto que se entrega

| Código | Entregable | Dónde se prepara |
|---|---|---|
| E1 | App con las 3 interfaces funcionando. | [07](07-plan-trabajo.md) |
| E2 | Registros leídos desde Supabase, no escritos en el código. | [05](05-capa-datos.md) |
| E3 | Imágenes y enlaces externos funcionando. | [06](06-interfaz.md) |
| E4 | Capturas de las 3 interfaces en funcionamiento. | [08](08-pruebas-y-entrega.md) |
| E5 | Código fuente en el repositorio GitHub del estudiante. | [08](08-pruebas-y-entrega.md) |
| E6 | Un PDF de 4 MB como máximo, subido entre las 00:00 y las 00:10 del 02/12. | [08](08-pruebas-y-entrega.md) |

## Lo que la actividad no define

La actividad no habla de estos puntos, así que el plan toma una decisión en cada uno:

| Tema | Decisión del plan |
|---|---|
| Arquitectura y estructura de paquetes | MVVM ligera por capas ([02](02-arquitectura.md), [03](03-estructura-proyecto.md)). |
| Navegación entre pantallas | Barra inferior con 3 pestañas. |
| Versión mínima de Android | `minSdk 24` (Android 7.0), igual que tu proyecto de prueba. |
| Qué mostrar mientras carga o si falla la conexión | Un indicador de carga y un mensaje con botón **Reintentar**. |
| Color de las categorías que no salen en el diseño | "Investigación" y "Social/Cultural" usan colores propios de la paleta ([06](06-interfaz.md)). |

## Lo que muestran los diseños y el texto no dice

Esto sale de mirar las 3 imágenes de referencia:

- La **cabecera y el pie quedan fijos**; solo se desplaza la lista del medio.
- En noticias y videos, la **imagen va centrada** y ocupa más o menos el 70 % del ancho, no todo.
- En noticias, la cabecera es **un solo logo centrado** que junta el escudo y "UTEQ .edu.ec · Avanzamos junto a ti".
- En videos y revistas, la cabecera tiene **el escudo a la izquierda** y **el logo "YouTube UTEQ Noticias" a la derecha**.
- La pantalla de revistas tiene el **fondo lila claro**, y el título "Revista Mensual UTEQ" va **en verde y centrado**.
- Entre un ítem y otro hay una **línea divisoria gris**, y abajo de todo está el pie **"UTEQ 2025"**.
