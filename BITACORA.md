# Bitácora de Flyfinanzas

Registro cronológico de cambios, del más nuevo al más viejo. Reconstruida a partir del historial de git y del `CLAUDE.md`.
Cada entrada nueva debe llevar fecha y hora (ej: `2026-11-26 15:30`).

## Noviembre 2026

- `2026-11-29 17:00` Presupuesto diario: interruptor "Activado" en Configuración (`state.dailyBudgetOff`). Desactivado se oculta la barra de la pantalla principal y los avisos; el límite guardado se conserva.
- `2026-11-29 16:30` Lista: el bloque de ícono y hora se corrió más a la izquierda (padding de 8 px) y el precio con los botones de editar y borrar bajan al nivel de la etiqueta de hora.
- `2026-11-29 16:00` Métricas en bloques: "Últimos 6 meses", "Gastos del mes" y "Año" son tarjetas separadas, cada una con su encabezado de papel como los días de la lista. Tocar un mes del resumen anual abre un desglose (`openMonthDetail`): ingresos, salidas, balance, deuda, cantidad de movimientos, gasto promedio por día, categorías con porcentaje y los 5 mayores gastos, con botón para ver el mes en la lista.
- `2026-11-29 15:00` Categorías: los círculos de color volvieron a verse (el estilo Neo los pisaba con crema). Paleta nueva `CAT_COLORS` en las tonalidades de la marca: verdes, rojos y corales, ámbar y mostaza, azules, más violeta, rosa, marrón, tinta y gris cálido. Los colores viejos ya guardados se convierten al equivalente nuevo (`CAT_COLOR_MIGRATE`).
- `2026-11-29 14:30` Métricas: las tres tarjetas de arriba tienen la misma altura y el dato centrado (el mes va como "Jun" con el año debajo). El gráfico de los últimos meses pasa de columnas chicas a filas con barras horizontales y el monto abreviado al lado de cada una.
- `2026-11-29 14:00` Swipe entre pestañas con animación: el contenido sigue al dedo, y al soltar pasado el 28% del ancho (o con un golpe rápido) sale hacia un lado y la pantalla nueva entra desde el otro; si no, vuelve a su lugar. Encabezado y barra inferior quedan fijos. Iconos de la barra a 26 px.
- `2026-11-29 13:30` Barra inferior de 52 px (antes 46), igual de alta que el selector de mes. Las listas desplegables (`select`) en Kyro Neo abren un menú propio (`.kmenu`, crema con sombra dura y opción actual en amarillo) en vez del selector de Android/Chrome.
- `2026-11-29 13:00` **Ícono squircle y widgets.** El ícono de la app (`Logo-App-squircle.png`, generado desde `Logo-App.jpg`) tiene esquinas de squircle pronunciado y transparentes; el workflow lo usa para los mipmaps. El widget de micrófono pasa a usar siempre el branding Kyro Neo (rojo, sombra dura de tinta). Nuevo widget de resumen 4x2 con Ingresos, Salidas, Balance y Deuda del mes actual (`SummaryWidgetProvider`), que la app actualiza al guardar vía `setWidgetData`. Sin probar en un teléfono.
- `2026-11-29 12:00` **Pagar con fecha de pago.** Al tildar un servicio como pagado, el movimiento pasa a la fecha en que se pagó (no queda el día 1 del mes); el vencimiento no cambia. Al destildar vuelve a la fecha original (`fechaOrig`).
- `2026-11-29 12:00` **Barra inferior.** Más baja (42 px), sin la línea gruesa de arriba; se oculta al deslizar hacia abajo y reaparece al subir; el swipe lateral cambia de pestaña (Lista, Calendario, Métricas, Configuración).
- `2026-11-29 12:00` **Drive simple.** "Elegir carpeta de Drive" abre el selector de carpetas de Android; la app crea sola `Mi Contabilidad/backup.json` y lo actualiza al guardar. El método de la URL de Apps Script queda como "Avanzado". Requiere probar en la APK (nuevos métodos en `DownloadsPlugin.java`).
- `2026-11-29 12:00` **Copias de seguridad.** "Abrir carpeta de copias" lista las copias de `Documentos/MiContabilidad` para restaurar con un toque, con acceso a abrir la carpeta en Archivos.
- `2026-11-29 12:00` **Tutorial único.** Primero permisos (micrófono, avisos, giroscopio), después, si hay copias guardadas, la opción de abrir la carpeta, y al final el recorrido y las categorías. El tutorial viejo de Configuración se eliminó.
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

## 2026-11-30 12:00
- Primera pantalla del tutorial: "Abrir carpeta de copias" o "Empezar de cero" (siempre se muestra, ya no depende de listar archivos).
- Nuevo metodo nativo `pickBackupFile` (DownloadsPlugin): abre el selector de Android ya parado en Documentos/MiContabilidad; al elegir el archivo se restaura directo (`restoreFromText`).

## 2026-11-30 12:30
- Llave de firma fija: keystore guardado como secreto `ANDROID_KEYSTORE_BASE64`; el workflow lo instala como debug.keystore. Copia local en `~/.android/flyfinanzas-debug.keystore` (guardarla, no subirla al repo). Desde esta APK las actualizaciones se instalan encima sin desinstalar.
- Repintado forzado (`forceRepaint`) al volver a la app, tras el tutorial y al abrir: evita zonas en blanco del WebView.

## 2026-11-30 13:00
- "Abrir carpeta de copias" ahora usa selector de CARPETA (`pickBackupTree`) posicionado en Documentos/MiContabilidad (el selector de archivos abria Recientes). Si hay una sola copia .json se restaura directo; si hay varias, se listan.

## 2026-11-30 13:30
- Carteles con el branding de Flyfinanzas: `alert`, `kconfirm` y `kprompt` reemplazan los dialogos genericos de Android (restaurar copia, borrar todo, elegir Drive, nueva categoria). El aviso de copia restaurada indica movimientos y categorias incorporadas.

## 2026-11-30 14:00
- Permiso de microfono: nuevo metodo nativo `getMicPermission` (RECORD_AUDIO real); la fila de estado ya no dice "No solicitado" cuando esta permitido y se refresca al volver a la app.
- Los estilos hover amarillos de Neo ahora van dentro de `@media (hover:hover)`: en el celular ya no queda el boton amarillo despues de tocarlo.
