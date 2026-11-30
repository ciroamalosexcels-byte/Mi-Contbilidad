# Flyfinanzas (Bois)

> Llamar al usuario por su nombre: **Ciro**. Cada tanto, usar **Cirito**.

App de finanzas personales de Ciro. PWA + APK Android con Capacitor.

## Arquitectura
- Todo en un solo archivo: `www/index.html` (HTML + CSS + JS, vanilla, sin framework)
- Storage: `localStorage` key `bois_conta_blank_v1`. En APK también backup a carpeta `MiContabilidad/` del dispositivo via Capacitor Filesystem.
- APK: GitHub Actions compila y publica al hacer push a `main`. Dev server: `npx serve www` en `localhost:8765`.

## Funciones clave
- Movimientos: `ingreso`, `gasto`, `deuda`, `medeben`
- Gastos fijos/recurrentes, metas, calendario, métricas, voz, notificaciones, sacudida, copia automática en Google Drive, export/import JSON
- Los servicios recurrentes aceptan un `link` opcional; si existe, la lista muestra un botón de enlace junto a Editar. Sólo se admiten URLs HTTP/HTTPS y se agrega `https://` cuando falta
- Excedente del mes: lleva el sobrante al mes siguiente. Si el usuario lo edita, tiene `excedenteManual:true`.
- Búsqueda en tiempo real sobre la lista (filtra por desc/cat)
- Métricas mensuales: modal para generar un PDF real del mes, descargarlo y abrirlo. En Android se guarda en la carpeta pública Descargas mediante el puente nativo `DownloadsPlugin`
- Recordatorio configurable por día y hora para generar la métrica mensual; al tocar la notificación abre directamente el modal
- Gráficos extendidos: Métricas muestra 6 meses en vez de 3 cuando está activado
- Recordatorios inteligentes: notificación si pasan 3+ días sin movimientos; aviso de fin de mes si hay gastos fijos sin registrar (IDs 9001/9002)
- Onboarding: modal de 4 slides al primer uso (`localStorage` key `bois_onboarded_v1`); slide 4 permite agregar/quitar categorías con chips interactivos
- Cada función extra tiene toggle on/off en **Configuración → Funciones extras** (`state.features.{graficosExt,busqueda,pdf,notifInteligentes}`)

## Temas: `light`, `dark`, `win`, `matrix`, `neo`, `blob`, `mosca` (8-bit)
- `neo` se llama **Kyro Neo**, es el tema por defecto y sigue el branding de KyroNeoBoard / KyroZineGenerator / Kyro Reloj (ver BITACORA 2026-11-27). Su CSS está en el bloque `<style id="neo-kyro">` al final de los estilos de `www/index.html`. Sin bordes (solo sombra dura de tinta), colchoneta verde con cuadrícula, píldoras, Archivo + Bowlby One SC, etiquetas sin mayúsculas, botones redondos de 34 px para acciones

## App ID
- `com.ciro.flyfinanzas` (Capacitor, `appName`: "Flyfinanzas", `webDir`: `www`)

## Nombres
- Lo que antes se llamaba "Falta pagar" / "A pagar" / "Pendiente de pago" ahora se llama siempre **Deuda** (bloque del resumen, panel de avisos, PDF mensual)

## Navegación
- Barra inferior fija: Lista, Calendario, Métricas, Configuración
- FABs (botones flotantes) quedan por encima de la barra

## Sacudida / Giroscopio
- En Configuración el botón se llama "Activar giroscopio" (antes "sacudida"), sin texto explicativo
- Abre modal con acceso rápido a cargar movimiento o por voz
- Solo funciona en APK instalada (no en PWA)

## Notificaciones
- Plugin: `@capacitor/local-notifications` (Capacitor 6)
- Se programan 3 días antes y el mismo día para deudas, cuotas, gastos fijos y cobros
- También aviso de resumen mensual si está activado
- Avisos de inactividad: si hoy no hay movimientos, notificaciones a las 12:00, 18:00 y 21:00 (IDs 9100-9111, 4 días); se reprograman al guardar. Tocar un aviso de deuda llama `focusMovement(id)` (brillo amarillo, 3 pulsaciones)
- Ícono: `www/assets/ic_notification.png` (mosca pixel art, negro sobre blanco)
  - El workflow lo convierte a blanco sobre transparente con ImageMagick y lo copia a `android/app/src/main/res/drawable/`
  - Configurado en `capacitor.config.json` → `LocalNotifications.smallIcon: "ic_notification"`

## Sonidos
- Archivos en `www/assets/sounds/`: `movement-added.mp3`, `action-open.mp3`, `navigation.mp3`, `delete.wav` (borrar). Pagar/cobrar usa `movement`, abrir avisos usa `action`
- No requieren plugins, reproducción nativa del browser

## Google Drive
- Script en `GOOGLE-DRIVE-APPS-SCRIPT.gs`, se despliega como web app con URL terminada en `/exec`
- Guarda el estado completo en `Mi Contabilidad/backup.json` dentro del Drive del usuario
- Si existen las hojas anteriores `Movimientos` y `Config`, las migra al primer uso sin modificarlas
- La app tiene botón "Copiar código de Drive" que copia el script al portapapeles
- Antes de desplegar, ejecutar `setupDriveStorage()` y autorizar Drive
- NO usar URL `/dev`, siempre `/exec`; crear nueva versión al modificar el script

## Archivos adicionales
- `GOOGLE-DRIVE-APPS-SCRIPT.gs` — script Apps Script para copia automática en Google Drive
- `www/assets/` — recursos estáticos (íconos, sonidos, etc.)
- `www/minijuego/` — minijuego incluido en la app
- `Logo-App.jpg` — ícono launcher de la aplicación Android
- `native/downloads/` — puente Android para guardar y abrir los PDF desde Descargas

## Convenciones
- `save()` → persiste state a localStorage
- `render()` + `buildMonths()` → redibujan la UI
- `money(n)` → `$1.234` (es-AR)
- `monthKey(fecha)` → `'YYYY-MM'`, `todayYM()` → mes actual

## Micrófono / Voz
- Modal se llama "Carga por voz"; campo de texto grande sin placeholder; botones Hablar e Interpretar del mismo tamaño; sin botón Cerrar (solo la X)
- `openVoiceAndListen` inicia `SpeechRecognition` directamente dentro del toque, igual que `mobile-crm`; no interponer `getUserMedia`, promesas ni `setTimeout` porque se pierde el contexto de gesto en Android
- Mientras escucha muestra un indicador circular con pulso y barras; `onsoundstart`/`onspeechstart` activan el estado de voz y `onend` interpreta automáticamente la transcripción final
- En Configuración hay botón "Permiso de micrófono" → llama `requestMicPermission()` que dispara `getUserMedia` y como fallback inicia `SpeechRecognition` para forzar el diálogo nativo de Android
- `RECORD_AUDIO` se agrega al `AndroidManifest.xml` en el workflow (sin esto Android no muestra el diálogo de permiso)

## UX general
- Todas las modales se cierran al tocar fuera (un solo `querySelectorAll('.ov')` con `closeOverlay`)
- `-webkit-text-size-adjust:100%` en body para evitar zoom automático en mobile (afectaba a todos los temas excepto blob)
- Neo: colores claros (`#c1efb4`, `#ffdad6`, `#bee9ff`, `#ffdb6e`) en dots, KPI vals y "Deuda"
- En Funciones extras y Métricas mensuales no usar texto completamente en mayúsculas; mantener tipografía compacta y márgenes laterales cómodos en mobile
- Sin emojis en ninguna parte del código ni la UI — usar SVGs o texto plano

## Copias y Drive
- Drive: `DownloadsPlugin` (`pickBackupFolder`, `saveToBackupFolder`, `getBackupFolder`) guarda `Mi Contabilidad/backup.json` en la carpeta elegida; Apps Script queda como método avanzado
- Copias locales en `Documentos/MiContabilidad`; `openBackupList()` las lista y restaura
- Onboarding único (`ovOnboarding`): permisos, copias (si existen), tutorial, categorías
- Al pagar (`togglePago`) `fecha` pasa a la fecha de pago y se guarda `fechaOrig`

## Bitácora
- Historial completo de cambios en `BITACORA.md`. Agregar ahí cada cambio nuevo con fecha y hora.

## Fixes importantes ya hechos
> Cada entrada nueva que se agregue acá debe incluir fecha y hora (ej: `2026-09-17 14:30`).
- `2026-10-22 16:20` App 100% offline: las fuentes de Google Fonts (Nunito, Poppins, JetBrains Mono, Press Start 2P, Plus Jakarta Sans) ahora están en `www/assets/fonts/gf/` con `fonts.css` local. Antes se cargaban desde internet en el `<head>` y sin conexión la app quedaba en blanco. No volver a agregar recursos externos (CDN, fuentes remotas).
- `2026-09-17 20:38` Tema blob: se eliminó un bloque de CSS sin commitear (`#coolvetica-font`) que forzaba "Simply Rounded" solo en botones/inputs/títulos de blob, mezclándose con "Plus Jakarta Sans" en el resto del texto. Blob vuelve a usar Plus Jakarta Sans en todo, como antes.
- `overflow-x:clip` en `body.mosca` (no `hidden`, rompería `position:fixed`)
- `overflow:clip` en `.app-bottom-nav` MOSCA (evita BFC que interfería con `will-change:transform`)
- `user-scalable=no` en viewport meta (zoom accidental en mobile)
- `zeroExcedentesThroughJune2026()` ya no pisa excedentes con `excedenteManual:true`
- Resumen anual: gastos en rojo `-$X`, ingresos en verde `+$X`
- El intérprete elimina cualquier coma o punto entre dígitos antes de leer montos (`5,0000` y `5.0000` → `50000`)
