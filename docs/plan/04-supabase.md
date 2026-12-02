# 04 · Backend en Supabase

La actividad **no da un Supabase del profesor**: el ZIP trae el SQL para que cada estudiante monte las tablas en su propio proyecto. Este documento explica cómo hacerlo y cómo comprobar que quedó bien.

## 1. Elegir y reactivar el proyecto

Tu cuenta tiene 2 proyectos y los dos están **pausados**, porque el plan gratuito pausa los proyectos que no se usan:

| Proyecto | ID (ref) | Región | Estado |
|---|---|---|---|
| keybillin's Project | `vqojbitapljkbuvvbskk` | us-east-2 | INACTIVE |
| keybillin's Project | `wdfiqhwmpxniylzrqvbd` | us-east-2 | INACTIVE |

**Pasos:**

1. Entra a supabase.com/dashboard, abre uno de los dos proyectos y pulsa **Restore project**. Tarda unos minutos.
2. Revisa que el proyecto no tenga ya tablas con los nombres `noticias`, `videos_youtube` o `revistas`. Si existen, el SQL del paso 2 falla con un error `already exists`.

> **Si el proyecto ya tiene tablas de otra práctica**, usa el otro proyecto, o crea uno nuevo si el plan gratuito te lo permite. No borres tablas sin revisar qué contienen.

## 2. Ejecutar el SQL del profesor

Ve a **SQL Editor › New query**, pega cada archivo **en este orden** y pulsa **Run** después de cada uno:

| Orden | Archivo | Qué hace | Resultado esperado |
|---|---|---|---|
| 1 | `01_uteq_tablas.sql` | Crea 6 tablas, activa la seguridad por filas (RLS) y una política de **solo lectura** pública. | `Success. No rows returned` |
| 2 | `uteq_insert_noticias_37.sql` | Inserta las noticias. | 37 filas |
| 3 | `uteq_insert_videos_youtube_100.sql` | Inserta los videos. | 100 filas |
| 4 | `uteq_insert_revistas_70.sql` | Inserta las revistas. | 70 filas |

Los archivos están copiados en [`sql/`](sql/), junto a este plan. Ahí también está `zz_correccion_fecha_video.sql`, con el `UPDATE` del paso 3. Los 4 scripts del profesor van dentro de `BEGIN … COMMIT`: si uno falla, no queda nada a medias. Además usan `ON CONFLICT DO NOTHING`, así que ejecutarlos dos veces no duplica filas.

Las tablas que usa la app tienen estas columnas:

| Tabla | Columnas que usa la app | Columnas que no usa |
|---|---|---|
| `noticias` | `id`, `titulo`, `categoria`, `fecha_publicacion` (date), `url`, `imagen` | `datos_api` |
| `videos_youtube` | `id`, `titulo`, `fecha_publicacion` (date), `url`, `imagen` | `datos_api` |
| `revistas` | `id`, `titulo`, `anio` (int), `mes` (int, de 1 a 12), `url`, `imagen` | `datos_api` |

## 3. Corregir la fecha mal escrita

El script de videos avisa que hay 2 fechas raras. Al revisar los 207 registros fila por fila aparecieron también otros detalles; ninguno afecta lo que muestra la app salvo el primero:

| Video | Fecha en el SQL | Qué pasa | Acción |
|---|---|---|---|
| "X Cohorte de imposición de cofias y brazales" | `0026-11-17` | Al año le falta el "20". Como queda en el año 26, nunca entraría entre los 10 más recientes, y es el video más nuevo. | **Corregir a `2026-11-17`.** |
| "Rendición de cuentas 2024" | `2005-07-01` | Es un **duplicado** de "Rendición de cuentas 2024 UTEQ", que ya está con su fecha correcta (`2025-07-02`) y la misma URL. Como es viejo, no aparece entre los 10 primeros. | Ninguna (borrarlo es opcional). |
| "FCE celebró 26 años de creación" | `2026-02-25` | Tiene **el mismo enlace** que "UTEQ, 3ra universidad SCIMAGO 2026" (`DwBN6hM1ElI`): error de copiado en el origen. No hay forma de saber el enlace correcto, y no está entre los 10 primeros. | Ninguna. |

Para corregir la primera, ejecuta esto en el SQL Editor:

```sql
UPDATE public.videos_youtube
SET fecha_publicacion = '2026-11-17'
WHERE fecha_publicacion = '0026-11-17';
-- Esperado: 1 fila actualizada
```

Otros detalles sin impacto: 2 titulares de noticias terminan en un espacio (no se nota en pantalla), 2 títulos de videos tienen saltos de línea solo dentro de `datos_api` (la app no lee esa columna) y hay 2 videos distintos con el mismo título "¡Inicia tu futuro! Proceso de matrícula 2024 - 2025".

## 4. Comprobar que quedó bien

Ejecuta estas consultas. Son las mismas 3 que hará la app:

```sql
-- Noticias: la primera debe ser del 2026-08-06
SELECT fecha_publicacion, categoria, titulo FROM noticias
ORDER BY fecha_publicacion DESC LIMIT 10;

-- Videos: la primera debe ser del 2026-11-17 ("X Cohorte…")
SELECT fecha_publicacion, titulo FROM videos_youtube
ORDER BY fecha_publicacion DESC LIMIT 10;

-- Revistas: de 2026 mes 10 a 2026 mes 1
SELECT anio, mes, url FROM revistas
ORDER BY anio DESC, mes DESC LIMIT 10;
```

Después prueba la API REST **con la clave pública**. Es lo mismo que hará la app, y si responde, las políticas de lectura están bien:

```bash
curl "https://<REF>.supabase.co/rest/v1/revistas?select=anio,mes&order=anio.desc,mes.desc&limit=3" \
  -H "apikey: <CLAVE_PUBLICA>"
```

La respuesta esperada es un JSON con 3 filas. Si devuelve `[]` o un error 401, revisa las políticas RLS en **Authentication › Policies**.

## 5. Credenciales para la app

En **Project Settings › API Keys** (o **Data API**) copia:

| Dato | Dónde se usa | ¿Es secreto? |
|---|---|---|
| **Project URL**, del tipo `https://<REF>.supabase.co` | `SUPABASE_URL` | No |
| **Clave pública**: `anon` (formato antiguo, empieza con `eyJ…`) o `publishable` (formato nuevo, empieza con `sb_publishable_…`) | `SUPABASE_KEY` | No es secreta, pero conviene no subirla (ver abajo). |
| `service_role` / `secret` | **No se usa nunca en la app** | **Sí, es secreta.** Salta todas las reglas de seguridad. |

### Dónde se guardan

En el archivo `local.properties` del proyecto Android. Android Studio ya lo excluye de git por defecto:

```properties
SUPABASE_URL=https://<REF>.supabase.co
SUPABASE_KEY=<CLAVE_PUBLICA>
```

El archivo `app/build.gradle.kts` las lee y las expone como `BuildConfig.SUPABASE_URL` y `BuildConfig.SUPABASE_KEY` (el código está en [05](05-capa-datos.md)).

**Por qué no se suben aunque la clave sea pública:** la clave pública solo permite lo que dejan las políticas RLS, y aquí solo se permite leer. Aun así, es buena práctica que no esté en el repositorio. En el `README.md` del repo se explica cómo configurarla para que el profesor pueda ejecutar la app.

> El token personal `claude-remoto` que está en `../.env` es otra cosa: sirve para administrar tu cuenta de Supabase desde la terminal. **No va dentro de la app.**
