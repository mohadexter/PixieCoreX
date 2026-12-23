<p align="center">
  <a href="README.md">English</a> •
  <a href="README.ar.md">العربية</a> •
  <a href="README.de.md">Deutsch</a> •
  <b>Español</b> •
  <a href="README.fr.md">Français</a> •
  <a href="README.id.md">Bahasa Indonesia</a> •
  <a href="README.it.md">Italiano</a> •
  <a href="README.ja.md">日本語</a> •
  <a href="README.pt.md">Português</a> •
  <a href="README.ru.md">Русский</a> •
  <a href="README.tr.md">Türkçe</a> •
  <a href="README.zh-CN.md">简体中文</a>
</p>

# PixieCoreX — Revisa la seguridad de tu Wi‑Fi y captura handshakes desde Android

<p align="center">
  <a href="https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2">
    <img src="https://img.shields.io/badge/Release-1.1.2-blue" alt="Release 1.1.2">
  </a>
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Android">
  <img src="https://img.shields.io/badge/License-GPL--2.0-blue" alt="GPL-2.0">
</p>

<p align="center">
  <a href="ARTICLE.md">📄 Artículo técnico (EN)</a> •
  <a href="README-BUILD.md">🔧 Guía de compilación (AR)</a> •
  <a href="https://t.me/PixieDustapp">💬 Telegram</a>
</p>

## Descargar el APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Archivo: `PixieCoreX-1.1.2.apk` — 33 445 608 bytes
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Paquete: `ma.pixiedust.app` — se instala encima de 1.1.1 y conserva los ajustes y el historial

## Novedades de 1.1.2

**Nuevo**
- **Subida a OnlineHashCrack** — manda un handshake o PMKID capturado directo desde la app: pon una vez el correo de tu cuenta gratis en Settings, confirma, y el resultado sale en tu panel de OnlineHashCrack. Sin contraseña ni clave API.
- **Wi‑Fi del teléfono con root** *(opcional)* — un teléfono con root puede usar su propio Wi‑Fi: al arrancar eliges una vez Wi‑Fi del teléfono (root) o solo USB OTG, y el Wi‑Fi se enciende solo si hace falta. Se cambia en Settings. Los teléfonos sin root ni se enteran.
- **Actualizaciones dentro de la app** — la descarga se hace en PixieCoreX con barra de progreso y notificación, luego se comprueba (SHA-256 + certificado de firma) y se instala desde el instalador interno — no se queda nada en la app de Descargas del sistema.
- **Apoya el proyecto** — botón de corazón junto a Telegram en la pantalla de escaneo, tarjeta Support en Settings, enlace de apoyo una sola vez tras el primer resultado y USDT (TRC20) añadido a las direcciones de donación. Ninguna función queda bloqueada por pagar.

**Mejoras**
- **Copy log** — si algo falla, copia un bloque corto de diagnóstico (dispositivo, adaptador, etapa, final del registro; PIN/PSK ocultos) para pegarlo en el chat de soporte.
- **Botón WPA Cracker** — ahora es ámbar y sale justo debajo de **Upload to OnlineHashCrack** cuando capturas un handshake o PMKID.
- **PixieDust más rápido** — el motor pixiewps nativo que va incluido (`libpixie_crack.so`), con respaldo forward-Ralink.
- **Capturas PMKID** — la cosecha también guarda un `.pcap` junto al `.hc22000`.

**Correcciones**
- **Arranque de adaptadores USB en Android** — reintentos de MT7601U y mejor manejo del RTL8812AU.
- **Escaneo de canales** — si un salto de canal se queda colgado, ya no corta el escaneo.
- **Sesiones WPS** — se manejan y se cierran más limpiamente.
- **USB y diagnóstico** — informes de error y recuperación más claros.

## Descripción corta

**PixieCoreX** es una herramienta para Android para revisar la seguridad de tu Wi‑Fi. Funciona con un adaptador **USB OTG** sin root y, en un teléfono con root, puede usar además **el Wi‑Fi del propio teléfono**:

1. Escanea los puntos de acceso de alrededor y elige uno.
2. Captura un handshake WPA de 4 vías o **saca un PMKID** sin esperar a que se conecte un cliente.
3. Convierte la captura al formato de `hashcat` (`.hc22000`).
4. Rompe el archivo sin conexión en el teléfono: diccionario, lista integrada, variantes del SSID o máscara.
5. Sube el handshake o el PMKID a **OnlineHashCrack** (opcional, sin contraseña ni clave API).
6. Revisa la red con tres comprobaciones: **PBC WPS**, **descubrir SSID oculto** y **Evil twin**.

La interfaz es **Java + XML**; el motor de radio es **Python 3.11** (Chaquopy) sobre **libusb**. El modo USB OTG no necesita root ni toca `wpa_supplicant`; el modo Wi‑Fi del teléfono, opcional, sí necesita root y maneja el supplicant del teléfono. Sin un segundo equipo.

## Funciones

| Capacidad | Detalles |
|---|---|
| 🤝 **Captura de handshake WPA 4-way** | El validador integrado lo revisa antes de guardar cualquier pcap |
| 🆔 **Cosecha de PMKID** | Una asociación falsa y lectura del PMKID en el primer EAPOL — sin esperar a un cliente. WPA2-PSK en 2,4 GHz. También guarda un `.pcap` (beacon + M1) junto al `.hc22000` |
| ☁️ **Subida a OnlineHashCrack** *(opcional)* | Pon el correo de tu cuenta gratis en Settings, confirma, y la captura se va a onlinehashcrack.com; el resultado sale en tu panel. Sin contraseña ni clave API |
| 📱 **Wi‑Fi del teléfono con root** *(opcional)* | Una elección al arrancar (Wi‑Fi del teléfono o solo USB OTG, se cambia en Settings): escaneo gestionado, PBC WPS y PixieDust por el Wi‑Fi del teléfono. Los teléfonos sin root no se ven afectados |
| ⚡ **Motor PixieDust** | Recupera el PIN de WPS con el **pixiewps** nativo que va incluido (`libpixie_crack.so`), respaldo forward-Ralink, sin probar PINs por internet |
| 🔑 **Rompe WPA sin conexión** | Un `.hc22000` contra un diccionario en el propio teléfono: listas de GitHub, lista integrada, variantes del SSID o máscara (hasta 10 000 000 de candidatos) |
| ⚡ **Botón WPA Cracker** | Cuando la captura sale bien, el botón ámbar queda justo debajo de **Upload to OnlineHashCrack** y abre el cracker con el archivo ya cargado |
| 🔁 **Conversor de capturas** | Pasa `.pcap`, `.pcapng` o `.cap` a `hashcat -m 22000` sin conexión; el formato se reconoce por los bytes |
| 🧰 **Gestor de hashes** | Junta archivos `.hc22000`, quita duplicados, mira las redes y exporta el conjunto o un CSV |
| 🚀 **Prueba de velocidad** | Mide cuántos intentos PBKDF2 por segundo hace este teléfono sin tocar la radio |
| 📶 **Revisión PBC WPS** | Una sesión push-button después de pulsar el botón WPS del router; el PSK sale en una tarjeta con Copy |
| 🕵️ **Descubrir SSID oculto** | Una ronda limitada de probes que recupera el nombre de la red oculta |
| 👥 **Comprobación Evil twin** | Compara todos los AP con el mismo nombre del último escaneo y marca un clon más flojo o de otro fabricante — sin enviar nada |
| 🛰️ **Comprobación Rogue AP** | La misma comparación sobre todo el último escaneo, desde Tools, informe de solo lectura |
| 🟢 **Routers conocidos** | Base sin conexión con más de 800 routers flojos en WPS (Ralink / Realtek / Broadcom) |
| 📡 **Tabla de clientes al momento** | Sigue las direcciones MAC y la potencia de la señal mientras escaneas o capturas |
| 📶 **Lista ordenada por señal** | Lo más fuerte primero, con fabricante y modelo si se conocen, guardado en el teléfono |
| 📁 **Dónde se guardan los handshakes** | En `Download/Handshake` (no en `Android/data`), se cambia en Settings |
| 📊 **Resultados e historial privado** | Dos pestañas **Handshake** / **PixieDust**, todo se queda en el teléfono |
| ❌ **Fallos claros + Copy log** | Cada fallo enseña una X roja y el motivo de verdad; **Copy log** copia un diagnóstico corto (dispositivo, adaptador, etapa, registro; PIN/PSK ocultos) |
| 🔄 **Actualizaciones dentro de la app** | Mira el changelog en GitHub; descarga dentro de la app con barra y notificación; comprueba SHA-256 + certificado; instala con un toque desde el instalador interno |
| ❤️ **Apoya el proyecto** | Botón de corazón en la cabecera del escaneo, tarjeta Support en Settings, enlace de apoyo una vez tras el primer éxito y direcciones BTC / ETH / LTC / SOL / TRX / USDT (TRC20) con copia en un toque — ninguna función de pago |
| 🌍 **12 idiomas** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Fuente del sistema** | Roboto (la fuente de Android); solo tema claro |

## Herramientas y revisión Wi‑Fi

**Pantalla Tools** (no hace falta adaptador): WPA Cracker con diccionario, conversor de capturas, gestor de hashes, prueba de velocidad, comprobación Rogue AP, Settings y el enlace del proyecto en GitHub.

**Revisión Wi‑Fi** al abrir una red:

| Comprobación | Qué hace | Límite |
|---|---|---|
| **PBC WPS** | Una sesión WPS push-button; el router devuelve el PSK. Pulsa antes el botón WPS | Un intento y para |
| **Descubrir SSID oculto** | Ronda limitada de probes y comparación de respuestas para sacar el nombre | Número limitado; sin flood |
| **Evil twin** | Compara todos los AP con el mismo nombre del último escaneo; clon más flojo u otro fabricante se marca | Solo lectura |

En los adaptadores USB, **PBC WPS** es la única forma de usar WPS. En un teléfono con root, el modo **Wi‑Fi del teléfono** añade **PixieDust** (al estilo OneShot): dos intercambios WPS por el supplicant del teléfono y luego el PIN se recupera sin conexión con el motor pixiewps — sin probar PINs por internet ni flood de deauth. Las filas que vienen del Wi‑Fi del teléfono ofrecen **PBC WPS** y **PixieDust**; captura, PMKID y SSID oculto siguen pidiendo un adaptador USB.

## Arquitectura técnica

| Capa | Pila |
|---|---|
| Interfaz | Java + XML, 12 idiomas |
| Motor | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Nativo | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), drivers por chipset |
| Root (opcional) | Wi‑Fi del teléfono: `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` integrado para PixieDust |
| ABIs | `arm64-v8a`, `armeabi-v7a` *(sin x86 ni emulador)* |
| Firma | Release, v2 — SHA-256 del certificado `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Actualizaciones | `docs/update.json` al arrancar (si no hay conexión, se queda callada) → descarga dentro de la app con barra y notificación → comprobación SHA-256 + certificado → instalador interno |

## Compatibilidad con Android

| Propiedad | Valor |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABIs | `arm64-v8a`, `armeabi-v7a` |
| Idiomas | 12 |
| Tema | Solo claro |
| Root | Opcional — solo para el modo Wi‑Fi del teléfono; USB OTG sin root |
| Permiso de Internet | Solo para comprobar/descargar actualizaciones, diccionarios y la subida opcional a OnlineHashCrack |

Funciona en Android 5.0 o posterior con USB OTG (los adaptadores que chupan mucho pueden necesitar un hub con alimentación); un teléfono con root puede usar opcionalmente su propio Wi‑Fi.

## Seguridad y privacidad

- **USB OTG sin root** — sin `wpa_supplicant` y sin segundo equipo. Solo se pide root si eliges el modo Wi‑Fi del teléfono.
- **PBC WPS: un solo intento** — sin reintentos, sin probar PINs por internet, sin lista de PINs.
- **PixieDust por el Wi‑Fi del teléfono (root, opcional)** — dos intercambios WPS por el supplicant del teléfono para recuperar el PIN sin conexión y leer el PSK. Solo funciona después de elegir el modo Wi‑Fi del teléfono y aceptar el aviso de consentimiento. Sin WEP.
- **Descubrir SSID oculto** — ronda limitada de probes, luego para e informa.
- **Evil twin** y **Rogue AP** — solo leen el último escaneo; no envían nada.
- **Deauth opcional durante la captura** — limitado y dirigido, nunca un flood. Úsalo solo en redes con permiso.
- **Cosecha de PMKID** — una asociación falsa y leer la respuesta; no manda deauth a los clientes.
- **Datos en el teléfono**: los handshakes, PINs y contraseñas se quedan en el almacenamiento privado de la app; si borras el historial, se van. **Nada se sube solo.** La única forma de que algo salga es la subida opcional a OnlineHashCrack que tú confirmas (manda la captura elegida a onlinehashcrack.com con el correo que pusiste); **Copy log** solo copia un diagnóstico tapado (PIN/PSK ocultos).
- **Conexiones de red**: comprobar/descargar actualizaciones, catálogo y descarga de diccionarios y la subida opcional a OnlineHashCrack.

## Cómo funciona

### 1. Captura del handshake WPA 4-way
La app se sintoniza en la red objetivo y escucha el handshake de un cliente (M1–M4). Si ningún cliente se reconecta solo, se mandan ráfagas de deauth **limitadas y dirigidas** a los clientes ya vistos en ese BSSID (máximo 3 clientes × 3 rondas, 4 ráfagas como mucho). El pcap se guarda **solo** si el validador encuentra una pareja que se pueda romper.

### 2. Cosecha de PMKID
Una asociación falsa y lectura del PMKID en el primer EAPOL. Si el AP no lo enseña, se dice con claridad. WPA2-PSK en 2,4 GHz. El `.hc22000` y el `.pcap` (beacon + M1) se guardan juntos.

### 3. Revisión PBC WPS
Pulsa el botón WPS del router, la app abre el adaptador y lanza **una sola sesión**. Si sale bien = tarjeta con el PSK y Copy; si falla = X roja con el motivo, sin bucle de reintentos.

### 4. Descubrir SSID oculto
Ronda limitada de probes al BSSID oculto y comparación de respuestas; el resultado es el nombre o el número de probes y el motivo.

### 5. Comprobación Evil twin
Junta todos los AP con el mismo nombre del último escaneo; un clon más flojo o con otro OUI se marca. Solo lectura.

### 6. Subida a OnlineHashCrack (opcional)
1. En **Settings → OnlineHashCrack**, escribe el correo de tu cuenta gratis (no se guarda ni contraseña ni clave API).
2. Después de capturar un handshake o PMKID, toca **Upload to OnlineHashCrack** y confirma.
3. El archivo (`.pcap`, `.cap` o `.pcapng`, hasta 100 MB) se sube a onlinehashcrack.com; la tarjeta de resultado dice cuántos hashes se aceptaron, ya se habían enviado o se rechazaron.
4. La tarea y su estado salen en tu panel de OnlineHashCrack y el aviso llega al correo de la cuenta.

### 7. Wi‑Fi del teléfono con root (opcional)
En un teléfono con root, al abrir por primera vez sale **Use the phone's own Wi-Fi (root)** o **USB OTG only** (con «Don't ask again»); se cambia en **Settings → Phone Wi-Fi (root)**.

- **Escaneo** — el `wpa_supplicant` de Android hace un escaneo gestionado (los resultados llevan la marca WPS), sin adaptador OTG.
- **PBC WPS** — un intercambio push-button por el supplicant del teléfono.
- **PixieDust** — al estilo OneShot: un supplicant propio (`-dd -K`) y el `tcpdump` integrado capturan M1–M3, el motor pixiewps recupera el PIN sin conexión y luego un segundo intercambio con el PIN real lee la Network Key. El supplicant del sistema se para y después se vuelve a arrancar.
- Captura, PMKID y SSID oculto siguen necesitando USB; los teléfonos sin root nunca ven el aviso de root.

## Hardware compatible

La columna **Bandas** dice si el adaptador llega a 5/6 GHz o solo puede con 2,4 GHz.

| Grupo | Chipset | Adaptador / variante | Bandas |
|---|---|---|---|
| Ralink | RT5370 | — | Solo 2,4 GHz |
| Ralink | RT5372 | — | 2,4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2,4 / 5 GHz |
| Ralink | RT3070 | high power | Solo 2,4 GHz |
| Ralink | RT2570 | legacy | Solo 2,4 GHz |
| MediaTek | MT7601U | (Ralink id) | Solo 2,4 GHz |
| MediaTek | MT7610U | AC600 | 2,4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2,4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2,4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | Solo 2,4 GHz |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | Solo 2,4 GHz |
| Realtek | RTL8188FTV | — | Solo 2,4 GHz |
| Realtek | RTL8192EU | DWA-131 rev. E | Solo 2,4 GHz |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(experimental)* | AWUS036NHR, EW-7811Un, WNA1000M | Solo 2,4 GHz |
| Realtek | RTL8812AU | AWUS036ACH | 2,4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2,4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2,4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2,4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2,4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | Solo 2,4 GHz |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | Solo 2,4 GHz |
| TP-Link | Archer T2U Plus | — | 2,4 / 5 GHz |

Solo ARM — `arm64-v8a` y `armeabi-v7a`.

## Capturas de pantalla (1.1.2)

Estas capturas se hicieron en un teléfono real con **1.1.2** — muestran la pantalla Tools, la auditoría Wi‑Fi, el cracker offline, el envío a OnlineHashCrack, el Wi‑Fi del teléfono con root y las actualizaciones in‑app.

| Pantalla de escaneo | Ficha de red | Pantalla de captura | Marco de éxito |
|---|---|---|---|
| ![Pantalla de escaneo](docs/screenshots/screen1.jpg) | ![Ficha de red](docs/screenshots/screen2.jpg) | ![Pantalla de captura](docs/screenshots/screen3.jpg) | ![Marco de éxito](docs/screenshots/screen4.jpg) |

| Pantalla Tools | Auditoría Wi‑Fi / Wi‑Fi teléfono (root) |
|---|---|
| ![Pantalla Tools](docs/screenshots/screen5.jpg) | ![Wi‑Fi teléfono root](docs/screenshots/IMG_20261204_225415.jpg) |

- **Pantalla de escaneo** — icono de la app en la cabecera, conteo de redes, estado del adaptador, botones Telegram y soporte (corazón), estado vacío.
- **Ficha de red** — tarjetas de acción para captura y auditoría Wi‑Fi.
- **Pantalla de captura** — stepper de cinco pasos, registro de operación en vivo, un solo botón Start/Stop.
- **Marco de éxito** — pequeño overlay con la ruta del archivo en monoespacio más grueso.
- **Pantalla Tools** — WPA Cracker, Conversor de capturas, Gestor de hash, Test de crack, Comprobación Rogue AP, Ajustes, enlace GitHub.
- **Wi‑Fi teléfono (root)** — escaneo gestionado, PBC WPS, PixieDust vía Wi‑Fi propio del teléfono (solo root).

## Interfaz y actualizaciones

- **Scan** — puntos de acceso cerca, la señal más fuerte primero, con fabricante y modelo; botón de corazón y Telegram arriba.
- **Red** — ficha con BSSID, canal, cifrado, versión de WPS, número de clientes y luego **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — cinco etapas explicadas fácil y un solo botón Start/Stop.
- **Éxito/fallo** — ruta con Open/Copy, o X roja con el motivo y **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, enlace del proyecto.
- **Settings** — dónde se guardan los handshakes, duración del escaneo, correo de OnlineHashCrack, actualizaciones, idioma, driver del adaptador, modo Wi‑Fi del teléfono (root), tarjeta Support, «mostrar todas las redes».
- **Historial** — pestañas **Handshake** / **PixieDust**; Clear solo borra la pestaña que estás viendo.
- **Support** — botón de corazón, tarjeta en Settings, enlace una vez tras el primer éxito.

**Actualizaciones:**
1. Al arrancar y con conexión, la app lee `docs/update.json` de GitHub (sin conexión se queda callada).
2. Si hay versión nueva → aviso discreto + diálogo: **What's new / Later / Download**.
3. **Download** baja el APK dentro de la app (servicio en primer plano + barra de progreso + notificación — sin `DownloadManager`) y luego comprueba SHA-256 + certificado de firma; si algo no cuadra, borra el archivo y bloquea la instalación.
4. El aviso «listo para instalar» abre el instalador interno, que vuelve a comprobar y pasa al instalador del sistema cuando tocas Install.
5. **Later** esconde esa versión hasta la siguiente; **What's new** funciona sin conexión después de actualizar desde el changelog integrado y en **About → Release notes**.

## Límites honestos

- Un modelo de la lista es una **pista**, no una promesa — los chips y el firmware cambian, y la app nunca asegura un fallo antes de probarlo.
- **Sin probar PINs por internet** — la lista de PINs y las pruebas online se quitaron en 1.1.x. En USB, PBC WPS es la única vía. En un teléfono con root, el modo Wi‑Fi del teléfono añade PixieDust: dos intercambios WPS y luego el PIN se recupera sin conexión con pixiewps.
- **Sin saltarse el bloqueo** — un intento PBC y luego para e informa.
- **PMKID** necesita una red WPA2-PSK en 2,4 GHz que de verdad exponga el PMKID.
- **La máscara está limitada** a 10 000 000 de candidatos; un teléfono es más lento que una GPU.
- **Solo 2,4 GHz** en la mayoría de adaptadores baratos — 5/6 GHz pide los adaptadores de arriba; los canales que no se soportan se rechazan, no se hacen como que van.
- **USB OTG sin root** — el camino USB va por el adaptador y los drivers integrados. Root y el `wpa_supplicant` del teléfono solo se usan si activas el modo Wi‑Fi del teléfono en un equipo con root; no todas las radios internas soportan modo monitor, y PixieDust necesita un supplicant compilado con WPS.
- **Aquí no se afirma ninguna prueba en un dispositivo real** — compílalo y pruébalo en tu teléfono, tu adaptador y tu red.

## FAQ

<details>
<summary><strong>¿Es legal?</strong></summary>
Revisar tu propia red, o una red para la que tienes permiso por escrito, es para lo que sirve la app. Atacar una red que no es tuya es ilegal en la mayoría de países.
</details>

<details>
<summary><strong>¿Por qué la APK pesa tanto?</strong></summary>
Lleva Python 3.11 (Chaquopy), libusb, el motor, firmwares, el pixiewps nativo y las herramientas de root (`tcpdump`), que se extraen al instalar.
</details>

<details>
<summary><strong>¿Hace falta Internet?</strong></summary>
No — escanear, capturar, PMKID, revisión y cracker funcionan sin conexión. Solo tocan la red la comprobación/descarga de actualizaciones, los diccionarios y la subida opcional a OnlineHashCrack.
</details>

<details>
<summary><strong>¿Se envían mis contraseñas?</strong></summary>
No. Los handshakes, PINs y contraseñas se quedan en el almacenamiento privado de la app en el teléfono. Nada se sube solo; la única subida es la de OnlineHashCrack, opcional y confirmada por ti (manda el archivo de captura elegido, no tus PINs ni contraseñas, a onlinehashcrack.com).
</details>

<details>
<summary><strong>¿Puedo romper una captura de otra herramienta?</strong></summary>
Sí. Abre el `.hc22000` directo en el cracker o importa un `.pcap` / `.pcapng` / `.cap` y deja que el conversor lo prepare.
</details>

## Apoya el proyecto

PixieCoreX es gratis e independiente. Si te sirve, cualquier cantidad ayuda — copia una dirección de tu cartera:

| Moneda | Dirección |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Las direcciones son solo información — PixieCoreX nunca pide pagar para desbloquear nada. Contacto: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Código y licencia

Código fuente completo, instrucciones de compilación, notas de versión y APK firmado: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML para la interfaz, Python para el motor, libusb para la radio. USB OTG sin root; root opcional solo para el modo Wi‑Fi del teléfono. Mira [LICENSE](LICENSE) y [NOTICE](NOTICE).
