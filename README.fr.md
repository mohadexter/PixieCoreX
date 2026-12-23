<p align="center">
  <a href="README.md">English</a> •
  <a href="README.ar.md">العربية</a> •
  <a href="README.de.md">Deutsch</a> •
  <a href="README.es.md">Español</a> •
  <b>Français</b> •
  <a href="README.id.md">Bahasa Indonesia</a> •
  <a href="README.it.md">Italiano</a> •
  <a href="README.ja.md">日本語</a> •
  <a href="README.pt.md">Português</a> •
  <a href="README.ru.md">Русский</a> •
  <a href="README.tr.md">Türkçe</a> •
  <a href="README.zh-CN.md">简体中文</a>
</p>

# PixieCoreX — Tester son Wi‑Fi et capturer des handshakes depuis Android

<p align="center">
  <a href="https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2">
    <img src="https://img.shields.io/badge/Release-1.1.2-blue" alt="Release 1.1.2">
  </a>
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Android">
  <img src="https://img.shields.io/badge/License-GPL--2.0-blue" alt="GPL-2.0">
</p>

<p align="center">
  <a href="ARTICLE.md">📄 Article technique (EN)</a> •
  <a href="README-BUILD.md">🔧 Guide de compilation (AR)</a> •
  <a href="https://t.me/PixieDustapp">💬 Telegram</a>
</p>

## Télécharger l'APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Fichier : `PixieCoreX-1.1.2.apk` — 33 445 608 octets
- SHA-256 : `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Paquet : `ma.pixiedust.app` — s'installe par-dessus 1.1.1 et garde vos réglages et votre historique

## Nouveautés de 1.1.2

**Nouveau**
- **Envoi vers OnlineHashCrack** — envoyez un handshake ou un PMKID capturé directement depuis l'app : mettez une fois l'e-mail de votre compte gratuit dans Settings, confirmez, et le résultat s'affiche sur votre tableau de bord OnlineHashCrack. Sans mot de passe ni clé API.
- **Wi‑Fi du téléphone avec root** *(en option)* — un téléphone rooté peut utiliser son propre Wi‑Fi : au premier lancement, choisissez une fois « Wi‑Fi du téléphone (root) » ou « USB OTG uniquement », et le Wi‑Fi s'allume tout seul si besoin. Modifiable dans Settings. Les téléphones non rootés ne sont pas concernés.
- **Mises à jour dans l'app** — le téléchargement se fait dans PixieCoreX avec barre de progression et notification, puis vérification (SHA-256 + certificat de signature) et installation par l'installateur intégré — rien ne part dans l'app Téléchargements.
- **Soutenir le projet** — bouton cœur à côté de Telegram sur l'écran de scan, carte Support dans Settings, lien de soutien une seule fois après le premier résultat réussi, et USDT (TRC20) ajouté aux adresses de don. Aucune fonction n'est bloquée par un paiement.

**Améliorations**
- **Copy log** — après un échec, copie un petit bloc de diagnostic (appareil, adaptateur, étape, fin du journal ; PIN/PSK masqués) pour le coller dans le chat d'aide.
- **Bouton WPA Cracker** — maintenant ambre et placé juste sous **Upload to OnlineHashCrack** quand un handshake ou un PMKID est capturé.
- **PixieDust plus rapide** — moteur pixiewps natif intégré (`libpixie_crack.so`), avec repli forward-Ralink.
- **Captures PMKID** — la récolte enregistre aussi un `.pcap` à côté du `.hc22000`.

**Corrections**
- **Démarrage des adaptateurs USB sur Android** — nouvelles tentatives pour MT7601U et meilleure gestion du RTL8812AU.
- **Scan des canaux** — un saut de canal bloqué ne coupe plus le scan.
- **Sessions WPS** — gestion et fermeture des sessions plus propres.
- **USB et diagnostics** — rapports d'erreur et récupération plus clairs.

## En bref

**PixieCoreX** est un outil Android pour tester la sécurité de votre Wi‑Fi. Il marche avec un adaptateur **USB OTG**, sans root, et sur un téléphone rooté il peut aussi utiliser **le Wi‑Fi du téléphone** :

1. Scanner les points d'accès autour de vous et choisir la cible.
2. Capturer un handshake WPA 4-way, ou **récolter un PMKID** sans attendre qu'un client se reconnecte.
3. Convertir la capture au format `hashcat` (`.hc22000`).
4. Casser le fichier hors ligne sur le téléphone : wordlist, liste intégrée, variantes du SSID ou masque.
5. Envoyer le handshake ou le PMKID à **OnlineHashCrack** (en option, sans mot de passe ni clé API).
6. Vérifier le réseau en trois contrôles : **PBC WPS**, **révéler un SSID caché** et **Evil twin**.

L'interface est en **Java + XML** ; le moteur radio est **Python 3.11** (Chaquopy) sur **libusb**. Le mode USB OTG ne demande ni root ni `wpa_supplicant` ; le mode Wi‑Fi du téléphone, en option, demande root et pilote le supplicant du téléphone. Pas besoin d'un deuxième appareil.

## Fonctionnalités

| Capacité | En détail |
|---|---|
| 🤝 **Capture de handshake WPA 4-way** | Le validateur intégré vérifie tout avant d'enregistrer un pcap |
| 🆔 **Récolte PMKID** | Une association forgée et lecture du PMKID dans le premier EAPOL — sans attendre un client. WPA2-PSK en 2,4 GHz. Enregistre aussi un `.pcap` (beacon + M1) à côté du `.hc22000` |
| ☁️ **Envoi OnlineHashCrack** *(en option)* | Ajoutez l'e-mail de votre compte gratuit dans Settings, confirmez, et la capture part vers onlinehashcrack.com ; le résultat s'affiche sur votre tableau de bord. Sans mot de passe ni clé API |
| 📱 **Wi‑Fi du téléphone avec root** *(en option)* | Choix unique au lancement (Wi‑Fi du téléphone ou USB OTG uniquement, modifiable dans Settings) : scan géré, PBC WPS et PixieDust via le Wi‑Fi du téléphone. Téléphones non rootés non concernés |
| ⚡ **Moteur PixieDust** | Récupération du PIN WPS avec le moteur **pixiewps** natif intégré (`libpixie_crack.so`), repli forward-Ralink, sans attaque PIN en ligne |
| 🔑 **Casseur WPA hors ligne** | Un `.hc22000` contre une wordlist sur l'appareil : listes GitHub, liste intégrée, variantes du SSID ou masque (jusqu'à 10 000 000 candidats) |
| ⚡ **Bouton WPA Cracker** | Après une capture réussie, bouton ambre sous **Upload to OnlineHashCrack** qui ouvre le casseur avec le fichier déjà chargé |
| 🔁 **Convertisseur de captures** | `.pcap`, `.pcapng` ou `.cap` vers `hashcat -m 22000` hors ligne ; le format est reconnu dans les octets |
| 🧰 **Gestionnaire de hash** | Fusionner des `.hc22000`, supprimer les doublons, voir les réseaux, exporter l'ensemble ou un CSV |
| 🚀 **Test de vitesse** | Mesure les essais PBKDF2/s sur ce téléphone sans toucher à la radio |
| 📶 **Audit PBC WPS** | Une session push-button après avoir appuyé sur le bouton WPS du routeur ; le PSK s'affiche avec Copy |
| 🕵️ **Révéler un SSID caché** | Campagne de probes limitée qui retrouve le nom du réseau caché |
| 👥 **Contrôle Evil twin** | Compare tous les AP du même nom dans le dernier scan et signale un clone plus faible ou un autre fabricant — sans rien émettre |
| 🛰️ **Contrôle Rogue AP** | Même comparaison sur tout le dernier scan, depuis Tools, rapport en lecture seule |
| 🟢 **Routeurs connus** | Base hors ligne de plus de 800 routeurs faibles en WPS (Ralink / Realtek / Broadcom) |
| 📡 **Table des clients en direct** | Suit les adresses MAC et la puissance du signal pendant le scan/la capture |
| 📶 **Liste triée par signal** | Les plus forts d'abord, avec fabricant et modèle si connus, mis en cache sur l'appareil |
| 📁 **Stockage des handshakes** | Dans `Download/Handshake` (pas `Android/data`), modifiable dans Settings |
| 📊 **Résultats et historique privé** | Deux onglets **Handshake** / **PixieDust**, stockés uniquement sur l'appareil |
| ❌ **Échecs honnêtes + Copy log** | Chaque échec affiche une croix rouge et la vraie raison ; **Copy log** copie un court diagnostic (appareil, adaptateur, étape, journal ; PIN/PSK masqués) |
| 🔄 **Mises à jour intégrées** | Vérification du changelog GitHub ; téléchargement dans l'app avec barre et notification ; vérification SHA-256 + certificat ; installation en un tap depuis l'installateur intégré |
| ❤️ **Soutenir le projet** | Bouton cœur dans l'en-tête du scan, carte Support dans Settings, lien de soutien unique après le premier succès, adresses BTC / ETH / LTC / SOL / TRX / USDT (TRC20) en un tap — aucune fonction payante |
| 🌍 **12 langues** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Police système** | Roboto (police Android) ; thème clair uniquement |

## Outils et audit Wi‑Fi

**Écran Tools** (sans adaptateur) : WPA Cracker par wordlist, convertisseur de captures, gestionnaire de hash, test de vitesse, contrôle Rogue AP, Settings et lien du projet GitHub.

**Audit Wi‑Fi** quand vous ouvrez un réseau :

| Contrôle | Ce qu'il fait | Limite |
|---|---|---|
| **PBC WPS** | Une session WPS push-button ; le routeur renvoie le PSK. Appuyez d'abord sur le bouton WPS | Un essai puis ça s'arrête |
| **Révéler un SSID caché** | Campagne de probes limitée et comparaison des réponses pour retrouver le nom | Nombre limité ; pas de flood |
| **Evil twin** | Compare tous les AP du même nom dans le dernier scan ; clone plus faible ou autre fabricant signalé | Lecture seule |

Sur les adaptateurs USB, **PBC WPS** est la seule voie WPS. Sur un téléphone rooté, le mode **Wi‑Fi du téléphone** ajoute **PixieDust** (façon OneShot) : deux échanges WPS via le supplicant du téléphone, puis récupération du PIN hors ligne avec pixiewps — sans attaque PIN en ligne ni flood de deauth. Les lignes qui viennent du Wi‑Fi du téléphone proposent **PBC WPS** et **PixieDust** ; capture, PMKID et SSID caché demandent toujours un adaptateur USB.

## Architecture technique

| Couche | Pile |
|---|---|
| Interface | Java + XML, 12 langues |
| Moteur | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Natif | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), pilotes par puce |
| Root (en option) | Wi‑Fi du téléphone : `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` intégré pour PixieDust |
| ABIs | `arm64-v8a`, `armeabi-v7a` *(pas de x86, pas d'émulateur)* |
| Signature | Release, v2 — SHA-256 du certificat `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Mises à jour | `docs/update.json` au lancement (silencieux hors ligne) → téléchargement dans l'app avec barre et notification → vérification SHA-256 + certificat → installateur intégré |

## Compatibilité Android

| Propriété | Valeur |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABIs | `arm64-v8a`, `armeabi-v7a` |
| Langues | 12 |
| Thème | Clair uniquement |
| Root | En option — uniquement pour le mode Wi‑Fi du téléphone ; USB OTG sans root |
| Permission Internet | Seulement pour la vérification/téléchargement des mises à jour, les wordlists et l'envoi OnlineHashCrack en option |

Marche sur Android 5.0 et plus avec USB OTG (les adaptateurs gourmands peuvent demander un hub alimenté) ; un téléphone rooté peut utiliser son propre Wi‑Fi en option.

## Sécurité et confidentialité

- **USB OTG sans root** — pas de `wpa_supplicant`, pas de second appareil. Le root n'est demandé que si vous choisissez le mode Wi‑Fi du téléphone.
- **PBC WPS : un seul essai** — pas de nouvelle tentative, pas d'attaque PIN en ligne, pas de liste de PIN.
- **PixieDust sur le Wi‑Fi du téléphone (root, en option)** — deux échanges WPS via le supplicant du téléphone pour retrouver le PIN hors ligne et lire le PSK. Ne tourne qu'après avoir choisi le mode Wi‑Fi du téléphone et accepté la fenêtre de consentement. Pas de WEP.
- **Révéler un SSID caché** — campagne de probes limitée, puis arrêt et rapport.
- **Evil twin** et **Rogue AP** — lecture seule du dernier scan ; rien n'est émis.
- **Deauth en option pendant la capture** — limité et ciblé, jamais un flood. À utiliser seulement sur des réseaux autorisés.
- **Récolte PMKID** — une association forgée et lecture de la réponse ; aucun deauth vers les clients.
- **Données sur l'appareil** : handshakes, PINs et mots de passe restent dans le stockage privé de l'app ; effacer l'historique les supprime. **Rien ne part tout seul.** La seule sortie est l'envoi OnlineHashCrack en option que vous confirmez (il envoie la capture choisie à onlinehashcrack.com pour l'e-mail saisi) ; **Copy log** ne copie qu'un diagnostic masqué (PIN/PSK cachés).
- **Appels réseau** : vérification/téléchargement des mises à jour, catalogue et téléchargement des wordlists, et envoi OnlineHashCrack en option.

## Comment ça marche

### 1. Capture du handshake WPA 4-way
L'app se cale sur le réseau cible et écoute le handshake d'un client (M1–M4). Si aucun client ne se reconnecte tout seul, des rafales de deauth **limitées et ciblées** partent vers les clients déjà vus sur ce BSSID (3 clients max × 3 tours, 4 rafales max). Le pcap n'est enregistré **que** si le validateur trouve une paire exploitable.

### 2. Récolte PMKID
Une association forgée et lecture du PMKID dans le premier EAPOL. Si l'AP ne le donne pas, c'est dit franchement. WPA2-PSK en 2,4 GHz. Le `.hc22000` et le `.pcap` (beacon + M1) sont enregistrés ensemble.

### 3. Audit PBC WPS
Appuyez sur le bouton WPS du routeur, l'app ouvre l'adaptateur et lance **une seule session**. Réussi = carte PSK avec Copy ; raté = croix rouge avec la raison, sans boucle de nouvel essai.

### 4. Révéler un SSID caché
Campagne de probes limitée vers le BSSID caché et comparaison des réponses ; le résultat donne le nom, ou le nombre de probes et la raison.

### 5. Contrôle Evil twin
Regroupe tous les AP du même nom dans le dernier scan ; un clone plus faible ou un OUI différent est signalé. Lecture seule.

### 6. Envoi OnlineHashCrack (en option)
1. Dans **Settings → OnlineHashCrack**, saisissez l'e-mail de votre compte gratuit (aucun mot de passe ni clé API n'est stocké).
2. Après un handshake ou un PMKID capturé, touchez **Upload to OnlineHashCrack** et confirmez.
3. Le fichier (`.pcap`, `.cap` ou `.pcapng`, jusqu'à 100 Mo) part vers onlinehashcrack.com ; la carte résultat indique les hash acceptés, déjà envoyés ou refusés.
4. La tâche et son état apparaissent sur votre tableau de bord OnlineHashCrack, et la notification arrive à l'e-mail du compte.

### 7. Wi‑Fi du téléphone avec root (en option)
Sur un téléphone rooté, le premier lancement propose **Use the phone's own Wi-Fi (root)** ou **USB OTG only** (avec « Don't ask again ») ; modifiable dans **Settings → Phone Wi-Fi (root)**.

- **Scan** — le `wpa_supplicant` d'Android fait un scan géré (les résultats portent le drapeau WPS), sans adaptateur OTG.
- **PBC WPS** — un échange push-button via le supplicant du téléphone.
- **PixieDust** — façon OneShot : un supplicant privé (`-dd -K`) et le `tcpdump` intégré capturent M1–M3, le moteur pixiewps retrouve le PIN hors ligne, puis un deuxième échange avec le vrai PIN lit la Network Key. Le supplicant système est arrêté puis relancé.
- Capture, PMKID et SSID caché demandent toujours un adaptateur USB ; les téléphones non rootés ne voient jamais la demande de root.

## Matériel pris en charge

La colonne **Bandes** dit si l'adaptateur va jusqu'au 5/6 GHz ou reste en 2,4 GHz.

| Groupe | Puce | Adaptateur / variante | Bandes |
|---|---|---|---|
| Ralink | RT5370 | — | 2,4 GHz uniquement |
| Ralink | RT5372 | — | 2,4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2,4 / 5 GHz |
| Ralink | RT3070 | high power | 2,4 GHz uniquement |
| Ralink | RT2570 | legacy | 2,4 GHz uniquement |
| MediaTek | MT7601U | (Ralink id) | 2,4 GHz uniquement |
| MediaTek | MT7610U | AC600 | 2,4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2,4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2,4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | 2,4 GHz uniquement |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | 2,4 GHz uniquement |
| Realtek | RTL8188FTV | — | 2,4 GHz uniquement |
| Realtek | RTL8192EU | DWA-131 rev. E | 2,4 GHz uniquement |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(expérimental)* | AWUS036NHR, EW-7811Un, WNA1000M | 2,4 GHz uniquement |
| Realtek | RTL8812AU | AWUS036ACH | 2,4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2,4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2,4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2,4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2,4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | 2,4 GHz uniquement |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | 2,4 GHz uniquement |
| TP-Link | Archer T2U Plus | — | 2,4 / 5 GHz |

ARM uniquement — `arm64-v8a` et `armeabi-v7a`.

## Captures d'écran (1.1.2)

Ces captures ont été faites sur un vrai téléphone sous **1.1.2** — elles montrent l'écran Tools, l'audit Wi‑Fi, le cracker hors ligne, l'envoi OnlineHashCrack, le Wi‑Fi du téléphone avec root et les mises à jour in‑app.

| Fiche réseau | Écran de capture | Résultat | Écran de scan |
|---|---|---|---|
| ![Fiche réseau](docs/screenshots/screen1.jpg) | ![Écran de capture](docs/screenshots/screen2.jpg) | ![Résultat](docs/screenshots/screen3.jpg) | ![Écran de scan](docs/screenshots/screen4.jpg) |

| Écran Tools | WPA Cracker |
|---|---|
| ![Écran Tools](docs/screenshots/screen5.jpg) | ![WPA Cracker](docs/screenshots/IMG_20261204_225415.jpg) |

- **Fiche réseau** — cartes d'action pour capturer le handshake et l'attaque PixieDust, avec sécurité, canal et WPS du réseau.
- **Écran de capture** — vue de capture en cinq étapes avec la boîte « Handshake saved » et le chemin du fichier.
- **Résultat** — récapitulatif du PIN et du PSK récupérés avec boutons de copie et « New scan ».
- **Écran de scan** — liste des réseaux avec signal, badges WPS, nombre de clients et boutons Adapter/Scan.
- **Écran Tools** — WPA Cracker, Convertisseur de captures, Gestionnaire de hash, Test de crack, Vérification Rogue AP, Réglages, lien GitHub.
- **WPA Cracker** — cassage hors ligne par dictionnaire : choix du hash et de la wordlist, pourcentage en direct, vitesse et temps restant.

## Interface et mises à jour

- **Scan** — points d'accès autour, les plus forts d'abord, avec fabricant et modèle ; bouton cœur et Telegram dans l'en-tête.
- **Réseau** — fiche avec BSSID, canal, chiffrement, version WPS, nombre de clients, puis **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — cinq étapes expliquées simplement et un seul bouton Start/Stop.
- **Réussi/raté** — le chemin avec Open/Copy, ou une croix rouge et la raison avec **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, lien du projet.
- **Settings** — stockage des handshakes, durée du scan, e-mail OnlineHashCrack, mises à jour, langue, pilote d'adaptateur, mode Wi‑Fi du téléphone (root), carte Support, « afficher tous les réseaux ».
- **Historique** — onglets **Handshake** / **PixieDust** ; Clear n'efface que l'onglet affiché.
- **Support** — bouton cœur, carte dans Settings, lien unique après le premier succès.

**Mises à jour :**
1. Au lancement, avec du réseau, l'app lit `docs/update.json` sur GitHub (silencieux hors ligne).
2. Nouvelle version → petite notification + fenêtre : **What's new / Later / Download**.
3. **Download** télécharge l'APK dans l'app (service au premier plan + barre de progression + notification — pas de `DownloadManager`), puis vérifie SHA-256 + certificat de signature ; la moindre différence supprime le fichier et bloque l'installation.
4. La notification « prêt à installer » ouvre l'installateur intégré, qui revérifie et passe la main à l'installateur système quand vous touchez Install.
5. **Later** cache cette version jusqu'à la suivante ; **What's new** marche hors ligne après la mise à jour grâce au changelog intégré, et depuis **About → Release notes**.

## Limites honnêtes

- Un modèle de la liste est un **indice**, pas une promesse — puces et firmwares varient, et l'app ne promet jamais une faille avant d'avoir essayé.
- **Pas d'attaque PIN en ligne** — la liste de PIN et les essais en ligne ont été retirés en 1.1.x. Sur USB, PBC WPS est la seule voie. Sur un téléphone rooté, le mode Wi‑Fi du téléphone ajoute PixieDust : deux échanges WPS puis récupération du PIN hors ligne avec pixiewps.
- **Pas de contournement du lockout** — un essai PBC, puis ça s'arrête et ça le dit.
- **PMKID** demande un réseau WPA2-PSK en 2,4 GHz qui expose vraiment le PMKID.
- **Le masque est plafonné** à 10 000 000 candidats ; un téléphone est plus lent qu'une GPU.
- **2,4 GHz uniquement** sur la plupart des adaptateurs pas chers — le 5/6 GHz demande les adaptateurs ci-dessus ; les canaux non gérés sont refusés, pas simulés.
- **USB OTG sans root** — la voie USB passe par l'adaptateur et les pilotes intégrés. Le root et le `wpa_supplicant` du téléphone ne servent que si vous activez le mode Wi‑Fi du téléphone sur un appareil rooté ; toutes les radios internes ne gèrent pas le mode monitor, et PixieDust demande un supplicant compilé avec le support WPS.
- **Aucun test sur vrai appareil n'est affirmé ici** — compilez et testez sur votre téléphone, votre adaptateur et votre réseau.

## FAQ

<details>
<summary><strong>C'est légal ?</strong></summary>
Tester votre propre réseau, ou un réseau pour lequel vous avez une autorisation écrite, c'est l'usage prévu. Attaquer un réseau qui n'est pas le vôtre est illégal dans la plupart des pays.
</details>

<details>
<summary><strong>Pourquoi l'APK est si gros ?</strong></summary>
Il contient Python 3.11 (Chaquopy), libusb, le moteur, les firmwares, pixiewps natif et les outils root (`tcpdump`), extraits à l'installation.
</details>

<details>
<summary><strong>Il faut Internet ?</strong></summary>
Non — scan, capture, PMKID, audit et casseur marchent hors ligne. Seuls la vérification/téléchargement des mises à jour, les wordlists et l'envoi OnlineHashCrack en option touchent au réseau.
</details>

<details>
<summary><strong>Mes mots de passe sont envoyés ?</strong></summary>
Non. Handshakes, PINs et mots de passe restent dans le stockage privé de l'app sur l'appareil. Rien ne part tout seul ; le seul envoi est l'OnlineHashCrack en option que vous confirmez (il envoie la capture choisie, pas vos PINs ni mots de passe, à onlinehashcrack.com).
</details>

<details>
<summary><strong>Je peux casser une capture d'un autre outil ?</strong></summary>
Oui. Ouvrez le `.hc22000` directement dans le casseur, ou importez un `.pcap` / `.pcapng` / `.cap` et laissez le convertisseur le préparer.
</details>

## Soutenir le projet

PixieCoreX est gratuit et indépendant. Si ça vous aide, n'importe quel montant fait plaisir — copiez une adresse depuis votre portefeuille :

| Monnaie | Adresse |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Adresses données juste pour info — PixieCoreX ne demande jamais de paiement pour débloquer une fonction. Contact : [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Code et licence

Code complet, instructions de compilation, notes de version et APK signé : **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML pour l'interface, Python pour le moteur, libusb pour la radio. USB OTG sans root ; root en option uniquement pour le mode Wi‑Fi du téléphone. Voir [LICENSE](LICENSE) et [NOTICE](NOTICE).
