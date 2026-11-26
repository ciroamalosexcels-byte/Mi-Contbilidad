# Bitácora de Flyfinanzas

Registro cronológico de cambios, del más nuevo al más viejo. Reconstruida a partir del historial de git y del `CLAUDE.md`.
Cada entrada nueva debe llevar fecha y hora (ej: `2026-11-26 15:30`).

## Octubre 2026

- `2026-10-22 16:35` Panel de alertas con campanita, títulos de movimientos y resplandor suave al enfocar.
- `2026-10-22 16:21` App 100% offline: las fuentes de Google Fonts (Nunito, Poppins, JetBrains Mono, Press Start 2P, Plus Jakarta Sans) pasan a `www/assets/fonts/gf/` con `fonts.css` local. Antes, sin conexión la app quedaba en blanco. No volver a agregar recursos externos (CDN, fuentes remotas).

## Septiembre 2026

- `2026-09-25 22:16` Workflow: actualizar índices (`apt update`) antes de instalar ImageMagick.
- `2026-09-25 22:15` Actualización de Flyfinanzas y migración de la copia a Google Drive (guarda en `Mi Contabilidad/backup.json`; migra las hojas viejas `Movimientos` y `Config`).
- `2026-09-17 22:22` Fix build: evitar el paquete `tools` descontinuado en setup-android.
- `2026-09-17 22:21` Íconos de categoría, notificaciones inteligentes y widget de voz.
- `2026-09-17 20:38` Tema blob: se eliminó el bloque CSS `#coolvetica-font` que mezclaba "Simply Rounded" con "Plus Jakarta Sans". Blob vuelve a usar Plus Jakarta Sans en todo.

## Julio 2026

- `2026-07-22 16:54` Enlaces opcionales (`link`) en servicios recurrentes: botón de enlace junto a Editar; sólo HTTP/HTTPS, agrega `https://` si falta.
- `2026-07-22 12:18` Mejoras en carga por voz y corrección de montos: el intérprete elimina comas y puntos entre dígitos (`5,0000` y `5.0000` pasan a `50000`).

## Junio 2026

- `2026-06-30 09:49` Actualización del `CLAUDE.md` con las funciones nuevas.
- `2026-06-30 09:44` Slide de categorías en el onboarding (chips para agregar/quitar).
- `2026-06-30 09:25` Todos los emojis reemplazados por SVGs y texto limpio. Regla: sin emojis en código ni UI.
- `2026-06-30 09:12` Cinco funciones nuevas con toggles en Configuración → Funciones extras (`graficosExt`, `busqueda`, `pdf`, `notifInteligentes`, etc.).
- `2026-06-29 13:50` Fix mic: error persistente al fallar `SpeechRecognition`.
- `2026-06-29 13:40` Fix permiso de mic: `RECORD_AUDIO` en el manifest (vía workflow), mejora de `requestMicPermission()`.
- `2026-06-29 13:28` Modal de voz (layout, título, sin botón Cerrar), permisos de mic en Configuración, giroscopio, cierre de modales al tocar afuera.
- `2026-06-29 12:00` Tema Neo: colores claros en dots, KPIs y "Falta pagar". Fix de zoom automático en mobile.
- `2026-06-29 11:45` Fix: instalar ImageMagick antes de procesar íconos.
- `2026-06-29 11:43` Íconos de app y de notificación (mosca pixel art); fix del permiso de micrófono.
- `2026-06-27 00:03` Deshabilitar zoom (`user-scalable=no`), colores en el resumen anual (gastos rojo, ingresos verde) y fix de overflow en MOSCA.
- `2026-06-26 23:34` Corrección definitiva de overflow y nav en mosca.
- `2026-06-26 23:18` Overflow y scroll en tema mosca.
- `2026-06-26 23:11` Nav y FABs en tema mosca.
- `2026-06-26 20:49` Fix: la edición manual del excedente no persistía al reabrir (`excedenteManual:true`; `zeroExcedentesThroughJune2026()` ya no lo pisa).
- `2026-06-26 19:09` Se elimina `overflow-x:hidden` del body para no romper `position:fixed` (se usa `overflow-x:clip` en `body.mosca`).
- `2026-06-26 19:00` Ingresos en verde en el resumen anual de métricas.
- `2026-06-26 18:52` Se elimina la sección duplicada "Gastos por categoría" en métricas.
- `2026-06-26 18:47` Corrección de scroll horizontal y estabilización del nav en Android WebView.
- `2026-06-26 18:39` Eliminado el scroll horizontal en todos los temas.
- `2026-06-26 17:23` Workflow: verificación de APK y diagnóstico.
- `2026-06-26 17:07` Workflow: GitHub Release para descargar el APK directo, sin ZIP.
- `2026-06-26 15:13` Workflow: se quita `|| true` y se verifica el APK generado.
- `2026-06-26 11:15` Se agrega el resto de los archivos del proyecto.
- `2026-06-26 11:14` Primer commit: mejoras de UI (layout de items, métricas, calendario y nav).

## Pendiente / sin commitear

- `.github/workflows/build-apk.yml` tiene 11 líneas modificadas sin commitear (al 2026-11-26).
