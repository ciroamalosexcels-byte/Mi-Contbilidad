# Bitácora de Flyfinanzas

Registro cronológico de cambios, del más nuevo al más viejo. Reconstruida a partir del historial de git y del `CLAUDE.md`.
Cada entrada nueva debe llevar fecha y hora (ej: `2026-11-26 15:30`).

## Noviembre 2026

- `2026-11-27 22:30` **Kyro Neo, tema principal.** Neo se rehizo con el branding de Kyro Neo (KyroNeoBoard, KyroZineGenerator, Kyro Reloj): colchoneta de corte verde con cuadrícula, tarjetas crema sin bordes y con sombra dura de tinta, botones y campos en píldora, Archivo y Bowlby One SC (fuentes locales en `www/assets/fonts/archivo/`), paleta verde `#2b6b58`, rojo `#d9381a`, amarillo `#ffe14d`/`#ffd400`, azul `#3d7be0`, papel `#e2d9c3`/`#efe8d8`. Pasa a llamarse "Kyro Neo", es el primero del menú y el tema por defecto en instalaciones nuevas.
- `2026-11-27 22:30` Lista de movimientos: cada día es su propia tarjeta con cabecera de papel (la colchoneta se ve entre días); monto con editar/borrar/link debajo; hora y fecha de vencimiento en píldoras gemelas (el ícono de repetir va dentro de la píldora de la fecha); gastos en rojo e ingresos en verde; círculos de ícono con sombra; insignia de pago verde con tilde blanco.
- `2026-11-27 22:30` Pantalla principal: los 4 bloques (Ingresos, Salidas, Balance, **Deuda**) en una fila, Objetivo de ingresos con puntito en la barra y botón de lápiz, Presupuesto diario con barra y puntito, separaciones de 18 px. Calendario, Métricas, Configuración y el panel de Deuda solo muestran lo que corresponde: sin bloques, objetivo ni avisos fuera de Lista. Al cambiar de pestaña vuelve al tope.
- `2026-11-27 22:30` "Falta pagar", "A pagar" y "Pendiente de pago" pasan a llamarse **Deuda** en toda la app. Los negativos se escriben `-$1.234`.
- `2026-11-27 22:30` Calendario: días de la semana en píldoras, mosaicos más altos, días sin movimientos en gris, días del mes anterior y siguiente en gris claro, un círculo por tipo con el número adentro cuando hay varios, monto de deuda abreviado (`$120k`).
- `2026-11-27 22:30` Métricas: tres datos en fila, "Categoría más usada" con el ícono y el nombre sin cortar palabras, resumen anual con 12 mosaicos cuadrados y meses abreviados.
- `2026-11-27 22:30` Modales: cabecera de papel con título y X, etiquetas sin mayúsculas, signo `$` a la izquierda de todos los montos, selects con flecha propia, Editar movimiento con fecha y hora editables y fila de botones (guardar, cancelar y "repetir" con switch). Repetir también es botón en Cargar movimiento.
- `2026-11-27 22:30` Sonidos: pagar o cobrar suena como cargar un movimiento; abrir la campanita suena como abrir; borrar suena `assets/sounds/delete.wav` (nuevo, sintetizado).
- `2026-11-27 22:30` Notificaciones: si hoy no cargaste ningún movimiento llegan avisos a las 12:00, 18:00 y 21:00 (y lo mismo los 3 días siguientes; se reprograman al guardar un movimiento). Tocar un aviso de deuda abre la lista y señala la deuda con tres pulsaciones amarillas; tocar el de inactividad abre Cargar movimiento.
- `2026-11-27 22:30` Pendiente: `.github/workflows/build-apk.yml` (llave de firma fija) exige el secreto `ANDROID_KEYSTORE_BASE64`, que todavía no existe en el repositorio; por eso ese cambio no se subió.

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

- `.github/workflows/build-apk.yml` tiene cambios sin subir (llave de firma fija); falta crear el secreto `ANDROID_KEYSTORE_BASE64` en GitHub (al 2026-11-27).
