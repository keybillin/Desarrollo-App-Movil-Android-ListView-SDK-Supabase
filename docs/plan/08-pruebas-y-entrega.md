# 08 · Pruebas y entrega

## 1. Pruebas manuales

Hazlas en el emulador, en el AVD que ya tienes creado, con conexión a Internet. Cada prueba indica qué requisito comprueba.

| # | Prueba | Resultado esperado | Req. |
|---|---|---|---|
| P1 | Abrir la app | Se abre en Noticias, se ve la carga y después la lista. | R7 |
| P2 | Contar los ítems de noticias | Son 10. El primero es del 2026-08-06 y las fechas bajan. | R7 |
| P3 | Revisar un ítem de noticia | Se ven la categoría con su color, el titular, la imagen, la fecha y el enlace. | R8 |
| P4 | Tocar el enlace de una noticia | Se abre esa noticia en el navegador. | R9, R6 |
| P5 | Pestaña Videos | 10 ítems. El primero es "X Cohorte…" del 2026-11-17. | R10, R11 |
| P6 | Tocar la portada de un video | Se abre el video. | R12 |
| P7 | Tocar el enlace de un video | Se abre el video. | R12 |
| P8 | Pestaña Revistas | 10 ítems, de "Año: 2026 Mes 10" a "Año: 2026 Mes 1". Portada a la izquierda y fondo lila. | R13–R15 |
| P9 | Tocar el enlace de una revista | Se abre el PDF de esa edición. | R16 |
| P10 | Desplazar rápido las 3 listas | Las imágenes no se mezclan entre ítems y el scroll no se traba. | R3, R4 |
| P11 | Girar el teléfono en cualquier pantalla | Los datos siguen ahí sin volver a mostrar la carga. | ViewModel |
| P12 | Modo avión y abrir una pestaña | Aparecen el mensaje de error y el botón Reintentar. Al quitar el modo avión y pulsar Reintentar, carga la lista. | Robustez |
| P13 | Comparar cada pantalla con su imagen de referencia | Colores, orden de los elementos, cabecera, divisores y pie coinciden. | R5 |

## 2. Capturas para el PDF

- Toma **3 capturas obligatorias**, una por pantalla, con la lista cargada y las imágenes visibles. Usa el botón de cámara del emulador o `Cmd + S`.
- Es **opcional pero recomendable** agregar 2 o 3 más: una noticia abierta en el navegador, un video abierto y un PDF de revista abierto. Así se ve que los enlaces funcionan (E3).
- Guarda las capturas en `docs/capturas/` del repositorio, con nombres como `01-noticias.png`, `02-videos.png` y `03-revistas.png`.

## 3. Repositorio en GitHub

> La sesión de GitHub en esta Mac es de la cuenta `abalorioagente`. La actividad pide **"el repositorio GitHub del estudiante"**: confirma que esa cuenta es la tuya antes de crear el repo.

**Nombre sugerido:** `app-uteq-listview-supabase`, público, para que el profesor pueda abrirlo.

**Antes del push, comprueba que:**

- [ ] `git status` **no** muestra `local.properties`.
- [ ] No hay claves escritas en ningún `.kt`. Puedes buscarlas con `git grep -n "supabase.co"`; solo debería aparecer el README con `<REF>`.
- [ ] El `README.md` del repo incluye:
  1. Título y descripción de una línea.
  2. Las 3 capturas.
  3. Tecnologías: Kotlin, ListView, supabase-kt 3.9.0, Glide 5 y MVVM.
  4. **Cómo ejecutarlo:** ejecutar los SQL de `docs/sql/`, poner `SUPABASE_URL` y `SUPABASE_KEY` en `local.properties` y luego *Run*.
  5. Un enlace a `docs/` con este plan.
- [ ] Están copiados `docs/` (este plan) y `docs/sql/` (los 4 SQL del profesor más el `UPDATE` de la fecha).

## 4. PDF de entrega

**Requisitos:** solo PDF, de **4 MB como máximo**.

**Contenido sugerido:**

1. **Portada:** universidad, carrera, asignatura (Sistemas Móviles y Ubicuos), título de la actividad, estudiante, docente, paralelo B y fecha. Puede seguir el estilo del PDF de tu práctica anterior.
2. **Objetivo:** el texto de la actividad.
3. **Enlace al repositorio de GitHub**, que se pueda pulsar.
4. **Capturas de las 3 interfaces**, cada una con un pie breve que diga qué muestra.
5. **Opcional:** capturas de los enlaces abiertos y un párrafo de arquitectura con el diagrama del doc 02.

**Para que pese menos de 4 MB:**

- Exporta las capturas en JPG con calidad del 80 % o redúcelas a unos 1080 px de alto.
- Comprueba el peso **antes** de las 00:00. Si pasa de 4 MB, en Vista previa usa **Archivo › Exportar › Filtro Quartz › Reduce File Size**.

## 5. Ventana de entrega

| Hora | Acción |
|---|---|
| 23:50 | PDF terminado y pesado. SGA abierto en la actividad con la sesión iniciada. |
| **00:00** | Pulsar **Agregar actividad**, adjuntar el PDF y enviar. |
| 00:02 | Recargar la página y confirmar que el estado ya no dice "Sin entrega". |
| **00:10** | Cierre. Después de esta hora ya no se acepta. |

> La ventana dura solo 10 minutos. No dejes la subida para el final: si el SGA va lento a las 00:00, ese margen es el que salva la entrega.
