# 07 · Plan de trabajo

Está ordenado para que **lo indispensable funcione primero**: datos en pantalla, luego el diseño, luego los detalles. Si el tiempo no alcanza, se recortan los detalles, nunca lo indispensable.

## Línea de tiempo para el 01/12

La entrega se abre a las 00:00 y se cierra a las **00:10**. Los tiempos suponen empezar a las 21:00:

```mermaid
gantt
    title Noche del 01/12/2026
    dateFormat HH:mm
    axisFormat %H:%M
    section Base
    F1 Supabase listo            :f1, 21:00, 20m
    F2 Proyecto y dependencias   :f2, after f1, 20m
    section Funcional
    F3 Capa de datos             :f3, after f2, 25m
    F4 Las 3 pantallas con datos :f4, after f3, 45m
    section Acabado
    F5 Diseño fiel a referencia  :f5, after f4, 30m
    F6 Pruebas y capturas        :f6, after f5, 15m
    section Entrega
    F7 GitHub                    :f7, after f6, 10m
    F8 PDF                       :f8, after f7, 15m
```

El PDF tiene que estar terminado a las 00:00, para subirlo al SGA en cuanto se abra la entrega.

Total: unas 3 horas. Los tiempos se pueden mover entre fases, pero **a las 23:35 hay que pasar a la F7** aunque el diseño no esté perfecto.

## Fases

### F1 · Supabase listo (20 min) → [04](04-supabase.md)
- [ ] Reactivar un proyecto (*Restore project*) y esperar a que esté activo.
- [ ] Ejecutar los 4 SQL en orden.
- [ ] Ejecutar el `UPDATE` de la fecha `0026-11-17`.
- [ ] Ejecutar las 3 consultas de verificación y el `curl` con la clave pública.
- [ ] Copiar la URL y la clave pública.

**Terminado cuando:** el `curl` devuelve 3 revistas en JSON.

### F2 · Proyecto y dependencias (20 min) → [03](03-estructura-proyecto.md), [05](05-capa-datos.md)
- [ ] Crear el proyecto con **Empty Views Activity**, con el nombre y el paquete del doc 03.
- [ ] Agregar las dependencias al catálogo y a `app/build.gradle.kts`.
- [ ] Agregar las credenciales a `local.properties` y los `buildConfigField`.
- [ ] Agregar el permiso `INTERNET`.
- [ ] Hacer **Sync** y ejecutar la app vacía en el emulador.
- [ ] `git init` y primer commit.

**Terminado cuando:** la app vacía abre en el emulador sin errores de Gradle.

### F3 · Capa de datos (25 min) → [05](05-capa-datos.md)
- [ ] Crear los modelos `Noticia`, `Video` y `Revista`.
- [ ] Crear `SupabaseProvider` y `UteqRepository`.
- [ ] Prueba rápida: llamar a `obtenerRevistas()` desde `MainActivity` y ver el resultado en **Logcat**.

**Terminado cuando:** Logcat muestra las 10 revistas, empezando por 2026 mes 10.

### F4 · Las 3 pantallas con datos (45 min) → [02](02-arquitectura.md), [06](06-interfaz.md)
- [ ] `UiState`, `abrirEnlace`, el menú inferior y `MainActivity` con los 3 Fragments.
- [ ] Noticias: ViewModel, Fragment, layout, ítem y adaptador.
- [ ] Videos: lo mismo, copiando el patrón de noticias.
- [ ] Revistas: lo mismo, con el ítem en horizontal.
- [ ] Los enlaces abren con el Intent.

**Terminado cuando:** las 3 pestañas muestran 10 ítems con imagen y los enlaces abren. **Este es el mínimo que se entrega.**

### F5 · Diseño fiel a la referencia (30 min) → [06](06-interfaz.md)
- [ ] Colores en `colors.xml` y tema con `uteq_verde`.
- [ ] Logos recortados y las 2 cabeceras.
- [ ] Íconos vectoriales en cada ítem.
- [ ] Colores por categoría, fondo lila en revistas, divisores y pie "UTEQ 2025".
- [ ] Vistas de carga y de error con **Reintentar**.

**Terminado cuando:** al ponerlas lado a lado, cada pantalla se parece a su imagen de referencia.

### F6 · Pruebas y capturas (15 min) → [08](08-pruebas-y-entrega.md)
- [ ] Recorrer la lista de pruebas del doc 08.
- [ ] Tomar las capturas de las 3 pantallas.

### F7 · GitHub (10 min) → [08](08-pruebas-y-entrega.md)
- [ ] Escribir el `README.md` del repositorio y copiar este plan a `docs/`.
- [ ] Confirmar que `local.properties` **no** está entre los archivos del commit.
- [ ] Crear el repositorio y hacer push.

### F8 · PDF y entrega (15 min + ventana de entrega) → [08](08-pruebas-y-entrega.md)
- [ ] Armar el PDF y comprobar que pesa menos de 4 MB.
- [ ] **00:00:** subirlo en el SGA con **Agregar actividad**.

## Si el tiempo no alcanza

| Hora | Situación | Qué hacer |
|---|---|---|
| 22:30 | La F3 no funciona todavía | Revisar la tabla de problemas frecuentes de abajo. No pasar al diseño sin tener datos. |
| 23:15 | La F4 no está completa | Terminar al menos noticias y videos y dejar revistas con un diseño simple. |
| 23:35 | La F5 está a medias | Detenerla. Pasar a capturas, GitHub y PDF con lo que haya. |
| 23:55 | El PDF no está listo | Entregar un PDF mínimo: portada, 3 capturas y el enlace al repo. |

## Problemas frecuentes

| Síntoma | Causa probable | Solución |
|---|---|---|
| La lista sale vacía y no hay error | Las políticas RLS no dejan leer, o el proyecto sigue pausado. | Probar el `curl` del doc 04. |
| `UnknownHostException` | Falta el permiso `INTERNET` o el emulador no tiene red. | Revisar el manifiesto o abrir Chrome en el emulador. |
| `SerializationException` | Un campo del modelo no coincide con la columna. | Revisar los `@SerialName` y la lista de `Columns`. |
| Error 401 o `Invalid API key` | La clave está mal copiada o `local.properties` está vacío. | Volver a copiarla y hacer *Rebuild* para regenerar BuildConfig. |
| Las imágenes no aparecen | La URL es `http` o la imagen ya no existe. | Revisar Logcat (tag `Glide`); el placeholder debe verse igual. |
| `Unresolved reference: BuildConfig` | Falta `buildConfig = true`. | Agregarlo en `buildFeatures` y sincronizar. |
| La app se cierra al tocar un enlace | No hay `try/catch` en `abrirEnlace`. | Usar la función del doc 06. |
