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

# PixieCoreX — Auditoría de seguridad Wi‑Fi y captura de handshakes desde Android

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

**Escanea, captura, rompe y audita Wi‑Fi desde un teléfono Android por USB OTG — sin root, con un modo opcional de Wi‑Fi del teléfono en equipos con root.**

## Descargar APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Archivo: `PixieCoreX-1.1.2.apk` — 33 445 608 bytes
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Paquete: `ma.pixiedust.app` — se instala sobre 1.1.1 y conserva ajustes e historial

## Novedades de 1.1.2

**Nuevo**
- **Subida a OnlineHashCrack** — envía un handshake o PMKID capturado directamente desde la app: añade una vez el correo de tu cuenta gratuita en Settings, confirma, y el resultado aparece en tu panel de OnlineHashCrack. Sin contraseña ni clave API.
- **Wi‑Fi del teléfono con root** *(opcional)* — un teléfono con root puede usar su propio Wi‑Fi: elige una vez al iniciar Wi‑Fi del teléfono (root) o solo USB OTG, con Wi‑Fi activado automáticamente si hace falta. Se cambia en Settings. Los teléfonos sin root no se ven afectados.
- **Actualizaciones dentro de la app** — la descarga ocurre en PixieCoreX con barra de progreso y notificación, luego se verifica (SHA-256 + certificado de firma) y se instala desde el instalador interno — nada queda en la app de Descargas.
- **Apoyar el proyecto** — botón de corazón junto a Telegram en la pantalla de escaneo, tarjeta Support en Settings, enlace de apoyo único tras el primer resultado exitoso, y USDT (TRC20) añadido a las direcciones de donación. Ninguna función está bloqueada tras un pago.

**Mejoras**
- **Copy log** — tras un fallo, copia un bloque corto de diagnóstico (dispositivo, adaptador, etapa, final del registro; PIN/PSK ocultos).
- **Botón WPA Cracker** — ahora es ámbar y está justo debajo de **Upload to OnlineHashCrack** en un handshake o PMKID capturado.
- **PixieDust más rápido** — motor pixiewps nativo incluido (`libpixie_crack.so`), con respaldo forward-Ralink.
- **Capturas PMKID** — la cosecha también guarda un `.pcap` junto al `.hc22000`.

**Correcciones**
- **Inicio de adaptadores USB en Android** — reintentos de MT7601U y manejo de RTL8812AU.
- **Escaneos de canal** — un salto de canal atascado ya no aborta el escaneo.
- **Sesiones WPS** — manejo y cierre de sesión más limpios.
- **Manejo USB y diagnósticos** — informes de error y recuperación más claros.

## Descripción corta

**PixieCoreX** es un taller Android de auditoría Wi‑Fi. Funciona con un adaptador **USB OTG** sin root, y en un teléfono con root puede usar opcionalmente **el Wi‑Fi del propio teléfono**:

1. **Escanea** puntos de acceso cercanos y elige un objetivo.
2. **Captura** un handshake WPA de 4 vías, o **cosecha un PMKID** sin esperar a un cliente.
3. **Convierte** una captura al formato `hashcat` (`.hc22000`).
4. **Rompe** el archivo sin conexión en el teléfono con una wordlist, la lista integrada, variantes del SSID o una máscara.
5. **Sube** el handshake o PMKID a **OnlineHashCrack** (opcional, sin contraseña ni clave API).
6. **Audita** la red con tres comprobaciones: **PBC WPS**, **revelar SSID oculto** y **Evil twin**.

La interfaz es **Java + XML**; el motor de radio es **Python 3.11** (Chaquopy) sobre **libusb**. El modo USB OTG no necesita root ni `wpa_supplicant`; el modo Wi‑Fi del teléfono opcional requiere root y controla el supplicant del teléfono. Sin un segundo equipo.

## Funciones

| Capacidad | Detalles |
|---|---|
| 🤝 **Captura de handshake WPA 4-way** | Validada por el validador integrado antes de guardar un pcap |
| 🆔 **Cosecha PMKID** | Una asociación falsificada y lectura del PMKID en el primer EAPOL — sin esperar a un cliente. WPA2-PSK en 2,4 GHz. También guarda un `.pcap` (beacon + M1) junto al `.hc22000` |
| ☁️ **Subida a OnlineHashCrack** *(opcional)* | Añade el correo de tu cuenta gratuita en Settings, confirma, y la captura se sube a onlinehashcrack.com; resultado en tu panel. Sin contraseña ni clave API |
| 📱 **Wi‑Fi del teléfono con root** *(opcional)* | Elección única al iniciar (Wi‑Fi del teléfono o solo USB OTG, cambiable en Settings): escaneo gestionado, PBC WPS y PixieDust por el Wi‑Fi del teléfono. Teléfonos sin root no afectados |
| ⚡ **Motor PixieDust** | Recuperación de PIN WPS con el motor **pixiewps** nativo incluido (`libpixie_crack.so`), respaldo forward-Ralink, sin ataque PIN en línea |
| 🔑 **Cracker WPA sin conexión** | Un `.hc22000` contra una wordlist en el dispositivo: listas de GitHub, lista integrada, variantes del SSID o máscara (hasta 10 000 000 candidatos) |
| ⚡ **Botón WPA Cracker** | Tras una captura exitosa, botón ámbar justo debajo de **Upload to OnlineHashCrack** que abre el cracker con el archivo cargado |
| 🔁 **Conversor de capturas** | `.pcap`, `.pcapng` o `.cap` a `hashcat -m 22000` sin conexión; formato detectado en los bytes |
| 🧰 **Gestor de hash** | Fusiona `.hc22000`, elimina duplicados, inspecciona redes, exporta el conjunto o un CSV |
| 🚀 **Test de velocidad** | Mide intentos PBKDF2/s en este teléfono sin tocar la radio |
| 📶 **Auditoría PBC WPS** | Una sesión push-button tras pulsar el botón WPS del router; el PSK aparece con Copy |
| 🕵️ **Revelar SSID oculto** | Campaña de probes acotada que recupera el nombre de la red oculta |
| 👥 **Comprobación Evil twin** | Compara todos los AP con el mismo nombre del último escaneo y marca un clon más débil o de otro fabricante — sin transmitir nada |
| 🛰️ **Comprobación Rogue AP** | La misma comparación en todo el último escaneo, desde Tools, informe de solo lectura |
| 🟢 **Routers conocidos** | Base sin conexión de más de 800 routers débiles en WPS (Ralink / Realtek / Broadcom) |
| 📡 **Tabla de clientes en vivo** | Sigue direcciones MAC y potencia de señal durante escaneo/captura |
| 📶 **Lista ordenada por señal** | Más fuertes primero, con fabricante y modelo si se conocen, en caché |
| 📁 **Almacenamiento de handshakes** | En `Download/Handshake` (no `Android/data`), configurable en Settings |
| 📊 **Resultados e historial privado** | Dos pestañas **Handshake** / **PixieDust**, solo en local |
| ❌ **Fallos honestos + Copy log** | Cada fallo muestra una X roja y la razón real; **Copy log** copia un diagnóstico corto (dispositivo, adaptador, etapa, registro; PIN/PSK ocultos) |
| 🔄 **Actualizaciones integradas** | Comprobación del changelog en GitHub; descarga interna con barra y notificación; verificación SHA-256 + certificado; instalación con un toque desde el instalador interno |
| ❤️ **Apoyar el proyecto** | Botón de corazón en la cabecera del escaneo, tarjeta Support en Settings, enlace de apoyo único tras el primer éxito, direcciones BTC / ETH / LTC / SOL / TRX / USDT (TRC20) con copia en un toque — ninguna función de pago |
| 🌍 **12 idiomas** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Tipografía del sistema** | Roboto (fuente de Android); solo tema claro |

## Herramientas y auditoría Wi‑Fi

**Pantalla Tools** (sin adaptador): WPA Cracker por wordlist, conversor de capturas, gestor de hash, test de velocidad, comprobación Rogue AP, Settings y enlace del proyecto en GitHub.

**Auditoría Wi‑Fi** al abrir una red:

| Comprobación | Qué hace | Límite |
|---|---|---|
| **PBC WPS** | Una sesión WPS push-button; el router devuelve el PSK. Pulsa primero el botón WPS | Un intento y se detiene |
| **Revelar SSID oculto** | Campaña de probes acotada y comparación de respuestas para recuperar el nombre | Número acotado; sin flood |
| **Evil twin** | Compara todos los AP con el mismo nombre en el último escaneo; clon más débil u otro fabricante se marca | Solo lectura |

En adaptadores USB, **PBC WPS** es la única vía WPS. En un teléfono con root, el modo **Wi‑Fi del teléfono** añade **PixieDust** (estilo OneShot): dos intercambios WPS por el supplicant del teléfono y luego recuperación del PIN sin conexión con el motor pixiewps — sin ataque PIN en línea ni flood de deauth. Las filas del Wi‑Fi del teléfono ofrecen **PBC WPS** y **PixieDust**; captura, PMKID y SSID oculto siguen necesitando un adaptador USB.

## Arquitectura técnica

| Capa | Pila |
|---|---|
| Interfaz | Java + XML, 12 idiomas |
| Motor | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Nativo | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), drivers por chipset |
| Root (opcional) | Wi‑Fi del teléfono: `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` integrado para PixieDust |
| ABIs | `arm64-v8a`, `armeabi-v7a` *(sin x86 ni emulador)* |
| Firma | Release, v2 — SHA-256 del certificado `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Actualizaciones | `docs/update.json` al iniciar (silencioso sin conexión) → descarga interna con barra y notificación → verificación SHA-256 + certificado → instalador interno |

## Compatibilidad con Android

| Propiedad | Valor |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABIs | `arm64-v8a`, `armeabi-v7a` |
| Idiomas | 12 |
| Tema | Solo claro |
| Root | Opcional — solo para el modo Wi‑Fi del teléfono; USB OTG sin root |
| Permiso de Internet | Solo para comprobar/descargar actualizaciones, wordlists y la subida opcional a OnlineHashCrack |

Funciona en Android 5.0 y posteriores con USB OTG (los adaptadores de alta potencia pueden necesitar un hub alimentado); un teléfono con root puede usar opcionalmente su propio Wi‑Fi.

## Seguridad y privacidad

- **USB OTG sin root** — sin `wpa_supplicant` y sin segundo equipo. Root solo se pide si eliges el modo Wi‑Fi del teléfono.
- **PBC WPS: un solo intento** — sin reintentos, sin ataque PIN en línea, sin lista de PIN.
- **PixieDust en el Wi‑Fi del teléfono (root, opcional)** — dos intercambios WPS por el supplicant del teléfono para recuperar el PIN sin conexión y leer el PSK. Solo se ejecuta tras elegir el modo Wi‑Fi del teléfono y aceptar el diálogo de consentimiento. Sin WEP.
- **Revelar SSID oculto** — campaña de probes acotada, luego se detiene e informa.
- **Evil twin** y **Rogue AP** — solo lectura del último escaneo; no transmiten.
- **Deauth opcional durante la captura** — acotado y dirigido, nunca un flood. Úsalo solo en redes autorizadas.
- **Cosecha PMKID** — una asociación falsificada y lectura de la respuesta; no hace deauth a clientes.
- **Datos en el dispositivo**: handshakes, PINs y contraseñas viven en almacenamiento privado de la app; borrar el historial los elimina. **Nada se sube automáticamente.** La única salida es la subida opcional a OnlineHashCrack que confirmas (envía la captura elegida a onlinehashcrack.com para el correo introducido); **Copy log** solo copia diagnósticos ocultos (PIN/PSK).
- **Llamadas de red**: comprobación/descarga de actualizaciones, catálogo y descarga de wordlists, y la subida opcional a OnlineHashCrack.

## Cómo funciona

### 1. Captura del handshake WPA 4-way
La app sintoniza la red objetivo y escucha un handshake de cliente (M1–M4). Si ningún cliente se reconecta, se envían ráfagas de deauth **acotadas y dirigidas** a clientes ya vistos en ese BSSID (hasta 3 clientes × 3 rondas, 4 ráfagas máx.). El pcap se guarda **solo** si el validador encuentra un par rompible.

### 2. Cosecha PMKID
Asociación falsificada única y lectura del PMKID en el primer EAPOL. Si el AP no lo expone, se informa con honestidad. WPA2-PSK en 2,4 GHz. Se guardan `.hc22000` y `.pcap` (beacon + M1) juntos.

### 3. Auditoría PBC WPS
Pulsa el botón WPS del router, la app abre el adaptador y lanza **una sesión**. Éxito = tarjeta PSK con Copy; fallo = X roja con la razón, sin bucle de reintentos.

### 4. Revelar SSID oculto
Campaña de probes acotada al BSSID oculto y comparación de respuestas; el resultado es el nombre o el número de probes y la razón.

### 5. Comprobación Evil twin
Agrupa todos los AP con el mismo nombre en el último escaneo; un clon más débil u OUI distinto se marca. Solo lectura.

### 6. Subida a OnlineHashCrack (opcional)
1. En **Settings → OnlineHashCrack**, escribe el correo de tu cuenta gratuita (no se guarda contraseña ni clave API).
2. Tras un handshake o PMKID capturado, toca **Upload to OnlineHashCrack** y confirma.
3. El archivo (`.pcap`, `.cap` o `.pcapng`, hasta 100 MB) se sube a onlinehashcrack.com; el resultado indica hashes aceptados, ya enviados o rechazados.
4. La tarea y su estado aparecen en tu panel de OnlineHashCrack y la notificación llega al correo de la cuenta.

### 7. Wi‑Fi del teléfono con root (opcional)
En un teléfono con root, el primer inicio ofrece **Use the phone's own Wi-Fi (root)** o **USB OTG only** (con «Don't ask again»); se cambia en **Settings → Phone Wi-Fi (root)**.

- **Escaneo** — el `wpa_supplicant` de Android hace un escaneo gestionado (resultados con marca WPS), sin adaptador OTG.
- **PBC WPS** — un intercambio push-button por el supplicant del teléfono.
- **PixieDust** — estilo OneShot: un supplicant privado (`-dd -K`) y el `tcpdump` integrado capturan M1–M3, el motor pixiewps recupera el PIN sin conexión, y luego un segundo intercambio con el PIN real lee la Network Key. El supplicant del sistema se detiene y se reinicia después.
- Captura, PMKID y SSID oculto siguen necesitando un adaptador USB; los teléfonos sin root nunca ven el aviso de root.

## Hardware compatible

La columna **Bandas** indica si el adaptador llega a 5/6 GHz o se limita a 2,4 GHz.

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

## Interfaz y actualizaciones

- **Scan** — puntos de acceso cercanos, señal más fuerte primero, con fabricante y modelo; botón de corazón y Telegram en la cabecera.
- **Red** — ficha con BSSID, canal, cifrado, versión WPS, número de clientes, luego **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — cinco etapas con explicación sencilla y un solo botón Start/Stop.
- **Éxito/fallo** — ruta con Open/Copy, o X roja y razón con **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, enlace del proyecto.
- **Settings** — almacenamiento de handshakes, duración del escaneo, correo de OnlineHashCrack, actualizaciones, idioma, driver del adaptador, modo Wi‑Fi del teléfono (root), tarjeta Support, «mostrar todas las redes».
- **Historial** — pestañas **Handshake** / **PixieDust**; Clear solo borra la pestaña visible.
- **Support** — botón de corazón, tarjeta en Settings, enlace único tras el primer éxito.

**Actualizaciones:**
1. Al iniciar, con conexión, la app lee `docs/update.json` de GitHub (silencioso sin conexión).
2. Versión más nueva → notificación discreta + diálogo: **What's new / Later / Download**.
3. **Download** descarga el APK dentro de la app (servicio en primer plano + barra de progreso + notificación — sin `DownloadManager`), luego verifica SHA-256 + certificado de firma; cualquier diferencia borra el archivo y bloquea la instalación.
4. La notificación «listo para instalar» abre el instalador interno, que reverifica y pasa al instalador del sistema cuando tocas Install.
5. **Later** oculta esa versión hasta la siguiente; **What's new** funciona sin conexión tras actualizar desde el changelog integrado, y desde **About → Release notes**.

## Límites honestos

- Un modelo de la lista es una **pista**, no una promesa — chips y firmwares varían, y la app nunca afirma una vulnerabilidad antes del intento.
- **Sin ataque PIN en línea** — la lista de PIN y el brute force en línea se quitaron en 1.1.x. En USB, PBC WPS es la única vía. En un teléfono con root, el modo Wi‑Fi del teléfono añade PixieDust: dos intercambios WPS y recuperación del PIN sin conexión con pixiewps.
- **Sin saltar el lockout** — un intento PBC y luego se detiene e informa.
- **PMKID** necesita una red WPA2-PSK en 2,4 GHz que realmente exponga el PMKID.
- **La máscara está limitada** a 10 000 000 candidatos; un teléfono es más lento que una GPU.
- **Solo 2,4 GHz** en la mayoría de adaptadores baratos; 5/6 GHz necesita los adaptadores de arriba; los canales no soportados se rechazan, no se simulan.
- **USB OTG sin root** — la vía USB pasa por el adaptador y los drivers integrados. Root y el `wpa_supplicant` del teléfono solo se usan si activas el modo Wi‑Fi del teléfono en un equipo con root; no todas las radios internas soportan modo monitor, y PixieDust necesita un supplicant compilado con WPS.
- **No se afirma ninguna prueba en dispositivo real aquí** — compílalo y pruébalo en tu teléfono, adaptador y red.

## FAQ

<details>
<summary><strong>¿Es legal?</strong></summary>
Auditar tu propia red, o una red para la que tienes permiso escrito, es el uso previsto. Atacar una red que no posees es ilegal en la mayoría de países.
</details>

<details>
<summary><strong>¿Por qué la APK es tan grande?</strong></summary>
Incluye Python 3.11 (Chaquopy), libusb, el motor, firmwares, el pixiewps nativo y las herramientas root (`tcpdump`), extraídos al instalar.
</details>

<details>
<summary><strong>¿Necesita Internet?</strong></summary>
No — escaneo, captura, PMKID, auditoría y cracker funcionan sin conexión. Solo la comprobación/descarga de actualizaciones, las wordlists y la subida opcional a OnlineHashCrack tocan la red.
</details>

<details>
<summary><strong>¿Envía mis contraseñas?</strong></summary>
No. Handshakes, PINs y contraseñas permanecen en el almacenamiento privado del dispositivo. Nada se sube automáticamente; la única subida es la de OnlineHashCrack opcional que confirmas (envía el archivo de captura elegido, no tus PINs ni contraseñas, a onlinehashcrack.com).
</details>

<details>
<summary><strong>¿Puedo romper una captura de otra herramienta?</strong></summary>
Sí. Abre el `.hc22000` directamente en el cracker, o importa un `.pcap` / `.pcapng` / `.cap` y deja que el conversor lo prepare.
</details>

## Apoyar el proyecto

PixieCoreX es gratuito e independiente. Si te resulta útil, cualquier cantidad ayuda — copia una dirección desde tu billetera:

| Moneda | Dirección |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Direcciones solo informativas — PixieCoreX nunca pide un pago para desbloquear una función. Contacto: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Código y licencia

Código fuente completo, instrucciones de compilación, notas de versión y APK firmado: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML para la interfaz, Python para el motor, libusb para la radio. USB OTG sin root; root opcional solo para el modo Wi‑Fi del teléfono. Ver [LICENSE](LICENSE) y [NOTICE](NOTICE).
