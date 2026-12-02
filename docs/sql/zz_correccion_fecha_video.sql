-- Corrige el año mal escrito del video más reciente ("X Cohorte de imposición de cofias y brazales").
-- Ejecutar después de uteq_insert_videos_youtube_100.sql. Esperado: 1 fila actualizada.
UPDATE public.videos_youtube
SET fecha_publicacion = '2026-11-17'
WHERE fecha_publicacion = '0026-11-17';
