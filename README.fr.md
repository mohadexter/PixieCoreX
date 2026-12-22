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

# PixieCoreX — Audit de sécurité Wi‑Fi et capture de handshakes depuis Android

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

**Scannez, capturez, cassez et auditez le Wi‑Fi depuis un téléphone Android via USB OTG — sans root, avec un mode Wi‑Fi du téléphone en option sur les appareils rootés.**

## Télécharger l'APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Fichier : `PixieCoreX-1.1.2.apk` — 33 445 608 octets
- SHA-256 : `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Paquet : `ma.pixiedust.app` — s'installe par-dessus 1.1.1 et conserve réglages et historique

## Nouveautés de 1.1.2

**Nouveau**
- **Envoi vers OnlineHashCrack** — envoyez un handshake ou un PMKID capturé directement depuis l'application : ajoutez une fois l'e-mail de votre compte gratuit dans Settings, confirmez, et le résultat apparaît sur votre tableau de bord OnlineHashCrack. Sans mot de passe ni clé API.
- **Wi‑Fi du téléphone avec root** *(option)* — un téléphone rooté peut utiliser son propre Wi‑Fi : choisissez une fois au lancement Wi‑Fi du téléphone (root) ou USB OTG uniquement, avec activation automatique du Wi‑Fi si besoin. Modifiable dans Settings. Les téléphones non rootés ne sont pas concernés.
- **Mises à jour dans l'application** — le téléchargement se fait dans PixieCoreX avec barre de progression et notification, puis vérification (SHA-256 + certificat de signature) et installation depuis l'installateur intégré — rien n'est mis en file dans l'application Téléchargements.
- **Soutenir le projet** — bouton cœur à côté de Telegram sur l'écran de scan, carte Support dans Settings, lien de soutien unique après le premier résultat réussi, et USDT (TRC20) ajouté aux adresses de don. Aucune fonction n'est verrouillée derrière un paiement.

**Améliorations**
- **Copy log** — après un échec, copie un court bloc de diagnostic (appareil, adaptateur, étape, fin du journal ; PIN/PSK masqués).
- **Bouton WPA Cracker** — désormais ambre et placé juste sous **Upload to OnlineHashCrack** sur un handshake ou PMKID capturé.
- **PixieDust plus rapide** — moteur pixiewps natif intégré (`libpixie_crack.so`), avec repli forward-Ralink.
- **Captures PMKID** — la récolte enregistre aussi un `.pcap` à côté du `.hc22000`.

**Corrections**
- **Initialisation des adaptateurs USB sur Android** — nouvelles tentatives MT7601U et gestion RTL8812AU.
- **Scans de canaux** — un saut de canal bloqué n'interrompt plus le scan.
- **Sessions WPS** — gestion et fermeture des sessions plus propres.
- **Gestion USB et diagnostics** — rapports d'erreur et récupération plus clairs.

## Description courte

**PixieCoreX** est un atelier Android d'audit Wi‑Fi. Il fonctionne via un adaptateur **USB OTG** sans root, et sur un téléphone rooté il peut utiliser en option **le Wi‑Fi du téléphone** :

1. **Scanner** les points d'accès proches et choisir la cible.
2. **Capturer** un handshake WPA 4-way, ou **récolter un PMKID** sans attendre de client.
3. **Convertir** une capture au format `hashcat` (`.hc22000`).
4. **Casser** le fichier hors ligne sur le téléphone : wordlist, liste intégrée, variantes du SSID ou masque.
5. **Envoyer** le handshake ou PMKID à **OnlineHashCrack** (option, sans mot de passe ni clé API).
6. **Auditer** le réseau en trois contrôles : **PBC WPS**, **révéler un SSID caché** et **Evil twin**.

L'interface est en **Java + XML** ; le moteur radio est **Python 3.11** (Chaquopy) sur **libusb**. Le mode USB OTG ne demande ni root ni `wpa_supplicant` ; le mode Wi‑Fi du téléphone en option demande root et pilote le supplicant du téléphone. Aucun second appareil.

## Fonctionnalités

| Capacité | Détails |
|---|---|
| 🤝 **Capture de handshake WPA 4-way** | Validée par le validateur intégré avant d'enregistrer un pcap |
| 🆔 **Récolte PMKID** | Une association forgée et lecture du PMKID dans le premier EAPOL — sans attendre de client. WPA2-PSK sur 2,4 GHz. Enregistre aussi un `.pcap` (beacon + M1) à côté du `.hc22000` |
| ☁️ **Envoi OnlineHashCrack** *(option)* | Ajoutez l'e-mail de votre compte gratuit dans Settings, confirmez, la capture part vers onlinehashcrack.com ; résultat sur votre tableau de bord. Sans mot de passe ni clé API |
| 📱 **Wi‑Fi du téléphone avec root** *(option)* | Choix unique au lancement (Wi‑Fi du téléphone ou USB OTG uniquement, modifiable dans Settings) : scan géré, PBC WPS et PixieDust via le Wi‑Fi du téléphone. Téléphones non rootés non concernés |
| ⚡ **Moteur PixieDust** | Récupération du PIN WPS avec le moteur **pixiewps** natif intégré (`libpixie_crack.so`), repli forward-Ralink, sans attaque PIN en ligne |
| 🔑 **Cracker WPA hors ligne** | Un `.hc22000` contre une wordlist sur l'appareil : listes GitHub, liste intégrée, variantes du SSID ou masque (jusqu'à 10 000 000 candidats) |
| ⚡ **Bouton WPA Cracker** | Après une capture réussie, bouton ambre sous **Upload to OnlineHashCrack** qui ouvre le cracker avec le fichier chargé |
| 🔁 **Convertisseur de captures** | `.pcap`, `.pcapng` ou `.cap` vers `hashcat -m 22000` hors ligne ; format détecté dans les octets |
| 🧰 **Gestionnaire de hash** | Fusionner des `.hc22000`, supprimer les doublons, inspecter les réseaux, exporter l'ensemble ou un CSV |
| 🚀 **Test de vitesse** | Mesure des essais PBKDF2/s sur ce téléphone, sans toucher à la radio |
| 📶 **Audit PBC WPS** | Une session push-button après avoir appuyé sur le bouton WPS du routeur ; le PSK s'affiche avec Copy |
| 🕵️ **Révéler un SSID caché** | Campagne de probes bornée qui récupère le nom du réseau caché |
| 👥 **Contrôle Evil twin** | Compare tous les AP du même nom du dernier scan et signale un clone plus faible ou un autre constructeur — sans émettre de trame |
| 🛰️ **Contrôle Rogue AP** | Même comparaison sur tout le dernier scan, depuis Tools, rapport en lecture seule |
| 🟢 **Routeurs connus** | Base hors ligne de plus de 800 routeurs faibles en WPS (Ralink / Realtek / Broadcom) |
| 📡 **Table des clients en direct** | Suit les adresses MAC et la puissance du signal pendant le scan/la capture |
| 📶 **Liste triée par signal** | Les plus forts d'abord, avec fabricant et modèle si connus, mis en cache |
| 📁 **Stockage des handshakes** | Dans `Download/Handshake` (pas `Android/data`), modifiable dans Settings |
| 📊 **Résultats et historique privé** | Deux onglets **Handshake** / **PixieDust**, stockés localement uniquement |
| ❌ **Échecs honnêtes + Copy log** | Chaque échec affiche une croix rouge et la vraie raison ; **Copy log** copie un diagnostic court (appareil, adaptateur, étape, journal ; PIN/PSK masqués) |
| 🔄 **Mises à jour intégrées** | Vérification du changelog GitHub ; téléchargement interne avec barre et notification ; vérification SHA-256 + certificat ; installation en un tap depuis l'installateur intégré |
| ❤️ **Soutenir le projet** | Bouton cœur dans l'en-tête du scan, carte Support dans Settings, lien de soutien unique après le premier succès, adresses BTC / ETH / LTC / SOL / TRX / USDT (TRC20) en un tap — aucune fonction payante |
| 🌍 **12 langues** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Police système** | Roboto (police Android) ; thème clair uniquement |

## Outils et audit Wi‑Fi

**Écran Tools** (sans adaptateur) : WPA Cracker par wordlist, convertisseur de captures, gestionnaire de hash, test de vitesse, contrôle Rogue AP, Settings et lien du projet GitHub.

**Audit Wi‑Fi** en ouvrant un réseau :

| Contrôle | Ce qu'il fait | Limite |
|---|---|---|
| **PBC WPS** | Une session WPS push-button ; le routeur renvoie le PSK. Appuyez d'abord sur le bouton WPS | Une tentative puis arrêt |
| **Révéler un SSID caché** | Campagne de probes bornée et correspondance des réponses pour retrouver le nom | Nombre borné ; pas de flood |
| **Evil twin** | Compare tous les AP du même nom dans le dernier scan ; clone plus faible ou autre constructeur signalé | Lecture seule |

Sur les adaptateurs USB, **PBC WPS** est la seule voie WPS. Sur un téléphone rooté, le mode **Wi‑Fi du téléphone** ajoute **PixieDust** (style OneShot) : deux échanges WPS via le supplicant du téléphone puis récupération hors ligne du PIN avec le moteur pixiewps — sans attaque PIN en ligne ni flood de deauth. Les lignes issues du Wi‑Fi du téléphone proposent **PBC WPS** et **PixieDust** ; capture, PMKID et SSID caché nécessitent un adaptateur USB.

## Architecture technique

| Couche | Pile |
|---|---|
| Interface | Java + XML, 12 langues |
| Moteur | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Natif | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), pilotes par puce |
| Root (option) | Wi‑Fi du téléphone : `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` intégré pour PixieDust |
| ABIs | `arm64-v8a`, `armeabi-v7a` *(pas de x86, pas d'émulateur)* |
| Signature | Release, v2 — SHA-256 du certificat `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Mises à jour | `docs/update.json` au lancement (silencieux hors ligne) → téléchargement interne avec barre et notification → vérification SHA-256 + certificat → installateur intégré |

## Compatibilité Android

| Propriété | Valeur |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABIs | `arm64-v8a`, `armeabi-v7a` |
| Langues | 12 |
| Thème | Clair uniquement |
| Root | Option — uniquement pour le mode Wi‑Fi du téléphone ; USB OTG sans root |
| Permission Internet | Uniquement pour la vérification/téléchargement des mises à jour, les wordlists et l'envoi OnlineHashCrack optionnel |

Fonctionne sur Android 5.0 et plus avec USB OTG (les adaptateurs à forte consommation peuvent nécessiter un hub alimenté) ; un téléphone rooté peut utiliser en option son propre Wi‑Fi.

## Sécurité et confidentialité

- **USB OTG sans root** — pas de `wpa_supplicant`, pas de second appareil. Root demandé uniquement si vous choisissez le mode Wi‑Fi du téléphone.
- **PBC WPS : une seule tentative** — pas de nouvelle tentative, pas d'attaque PIN en ligne, pas de liste de PIN.
- **PixieDust sur le Wi‑Fi du téléphone (root, option)** — deux échanges WPS via le supplicant du téléphone pour récupérer le PIN hors ligne et lire le PSK. Ne s'exécute qu'après avoir choisi le mode Wi‑Fi du téléphone et accepté la boîte de consentement. Pas de WEP.
- **Révéler un SSID caché** — campagne de probes bornée, puis arrêt et rapport.
- **Evil twin** et **Rogue AP** — lecture seule du dernier scan ; aucune émission.
- **Deauth optionnel pendant la capture** — borné et ciblé, jamais un flood. À utiliser uniquement sur des réseaux autorisés.
- **Récolte PMKID** — une association forgée et lecture de la réponse ; aucun deauth des clients.
- **Données sur l'appareil** : handshakes, PINs et mots de passe restent dans le stockage privé de l'app ; effacer l'historique les supprime. **Rien n'est envoyé automatiquement.** La seule sortie est l'envoi OnlineHashCrack optionnel que vous confirmez (il envoie la capture choisie à onlinehashcrack.com pour l'e-mail saisi) ; **Copy log** ne copie qu'un diagnostic masqué (PIN/PSK).
- **Appels réseau** : vérification/téléchargement des mises à jour, catalogue et téléchargement des wordlists, et envoi OnlineHashCrack optionnel.

## Comment ça marche

### 1. Capture du handshake WPA 4-way
L'application se cale sur le réseau cible et écoute un handshake client (M1–M4). Si aucun client ne se reconnecte, des rafales de deauth **bornées et ciblées** sont envoyées aux clients déjà vus sur ce BSSID (3 clients max × 3 tours, 4 rafales max). Le pcap n'est enregistré **que** si le validateur trouve une paire cassable.

### 2. Récolte PMKID
Association forgée unique et lecture du PMKID dans le premier EAPOL. Si l'AP ne le fournit pas, le résultat est annoncé honnêtement. WPA2-PSK sur 2,4 GHz. Le `.hc22000` et le `.pcap` (beacon + M1) sont enregistrés ensemble.

### 3. Audit PBC WPS
Appuyez sur le bouton WPS du routeur, l'application ouvre l'adaptateur et lance **une session**. Succès = carte PSK avec Copy ; échec = croix rouge avec la raison, sans boucle de nouvelle tentative.

### 4. Révéler un SSID caché
Campagne de probes bornée vers le BSSID caché et comparaison des réponses ; le résultat donne le nom ou le nombre de probes et la raison.

### 5. Contrôle Evil twin
Regroupe tous les AP du même nom dans le dernier scan ; un clone plus faible ou un OUI différent est signalé. Lecture seule.

### 6. Envoi OnlineHashCrack (option)
1. Dans **Settings → OnlineHashCrack**, saisissez l'e-mail de votre compte gratuit (aucun mot de passe ni clé API stocké).
2. Après un handshake ou PMKID capturé, touchez **Upload to OnlineHashCrack** et confirmez.
3. Le fichier (`.pcap`, `.cap` ou `.pcapng`, jusqu'à 100 Mo) est envoyé à onlinehashcrack.com ; le résultat indique les hash acceptés, déjà soumis ou rejetés.
4. La tâche et son statut apparaissent sur votre tableau de bord OnlineHashCrack, la notification arrive à l'adresse du compte.

### 7. Wi‑Fi du téléphone avec root (option)
Sur un téléphone rooté, le premier lancement propose **Use the phone's own Wi-Fi (root)** ou **USB OTG only** (avec « Don't ask again ») ; modifiable dans **Settings → Phone Wi-Fi (root)**.

- **Scan** — le `wpa_supplicant` d'Android fait un scan géré (résultats avec drapeau WPS), sans adaptateur OTG.
- **PBC WPS** — un échange push-button via le supplicant du téléphone.
- **PixieDust** — style OneShot : un supplicant privé (`-dd -K`) et le `tcpdump` intégré capturent M1–M3, le moteur pixiewps récupère le PIN hors ligne, puis un second échange avec le vrai PIN lit la Network Key. Le supplicant système est arrêté puis redémarré.
- Capture, PMKID et SSID caché nécessitent toujours un adaptateur USB ; les téléphones non rootés ne voient jamais l'invite root.

## Matériel pris en charge

La colonne **Bandes** indique si l'adaptateur atteint 5/6 GHz ou reste limité au 2,4 GHz.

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

## Interface et mises à jour

- **Scan** — points d'accès proches, signal le plus fort d'abord, avec fabricant et modèle ; bouton cœur et Telegram dans l'en-tête.
- **Réseau** — fiche avec BSSID, canal, chiffrement, version WPS, nombre de clients, puis **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — cinq étapes avec explication simple et un seul bouton Start/Stop.
- **Succès/échec** — chemin avec Open/Copy, ou croix rouge et raison avec **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, lien du projet.
- **Settings** — stockage des handshakes, durée du scan, e-mail OnlineHashCrack, mises à jour, langue, pilote d'adaptateur, mode Wi‑Fi du téléphone (root), carte Support, « afficher tous les réseaux ».
- **Historique** — onglets **Handshake** / **PixieDust** ; Clear n'efface que l'onglet visible.
- **Support** — bouton cœur, carte dans Settings, lien unique après le premier succès.

**Mises à jour :**
1. Au lancement, avec connexion, l'application lit `docs/update.json` sur GitHub (silencieux hors ligne).
2. Version plus récente → notification discrète + dialogue : **What's new / Later / Download**.
3. **Download** télécharge l'APK dans l'application (service de premier plan + barre de progression + notification — pas de `DownloadManager`), puis vérifie SHA-256 + certificat de signature ; toute différence supprime le fichier et bloque l'installation.
4. La notification « prêt à installer » ouvre l'installateur intégré, qui revérifie et passe à l'installateur système quand vous touchez Install.
5. **Later** masque cette version jusqu'à la suivante ; **What's new** fonctionne hors ligne après mise à jour depuis le changelog intégré, et depuis **About → Release notes**.

## Limites honnêtes

- Un modèle de la liste est un **indice**, pas une promesse — puces et firmwares varient, l'application ne prétend jamais une faille avant l'essai.
- **Pas d'attaque PIN en ligne** — la liste de PIN et le brute force en ligne ont été retirés en 1.1.x. Sur USB, PBC WPS est la seule voie. Sur téléphone rooté, le mode Wi‑Fi du téléphone ajoute PixieDust : deux échanges WPS puis récupération hors ligne du PIN avec pixiewps.
- **Pas de contournement de lockout** — une tentative PBC puis arrêt et rapport.
- **PMKID** exige un réseau WPA2-PSK en 2,4 GHz qui expose réellement le PMKID.
- **Le masque est plafonné** à 10 000 000 candidats ; un téléphone est plus lent qu'une GPU.
- **2,4 GHz uniquement** sur la plupart des adaptateurs bon marché ; 5/6 GHz exige les adaptateurs ci-dessus ; les canaux non pris en charge sont refusés, pas simulés.
- **USB OTG sans root** — la voie USB passe par l'adaptateur et les pilotes intégrés. Root et `wpa_supplicant` du téléphone ne servent que si vous activez le mode Wi‑Fi du téléphone sur un appareil rooté ; toutes les radios internes ne gèrent pas le mode monitor, et PixieDust exige un supplicant compilé avec WPS.
- **Aucun test sur appareil réel revendiqué ici** — compilez et testez sur votre téléphone, votre adaptateur et votre réseau.

## FAQ

<details>
<summary><strong>Est-ce légal ?</strong></summary>
Auditer votre propre réseau, ou un réseau pour lequel vous avez une autorisation écrite, est l'usage prévu. Attaquer un réseau que vous ne possédez pas est illégal dans la plupart des pays.
</details>

<details>
<summary><strong>Pourquoi l'APK est-il si gros ?</strong></summary>
Il embarque Python 3.11 (Chaquopy), libusb, le moteur, les firmwares, le pixiewps natif et les outils root (`tcpdump`), extraits à l'installation.
</details>

<details>
<summary><strong>Faut-il Internet ?</strong></summary>
Non — scan, capture, PMKID, audit et cracker fonctionnent hors ligne. Seuls la vérification/téléchargement des mises à jour, les wordlists et l'envoi OnlineHashCrack optionnel touchent le réseau.
</details>

<details>
<summary><strong>Mes mots de passe sont-ils envoyés ?</strong></summary>
Non. Handshakes, PINs et mots de passe restent dans le stockage privé de l'appareil. Rien n'est envoyé automatiquement ; le seul envoi est l'OnlineHashCrack optionnel que vous confirmez (il envoie le fichier de capture choisi, pas vos PINs ni mots de passe, à onlinehashcrack.com).
</details>

<details>
<summary><strong>Puis-je casser une capture d'un autre outil ?</strong></summary>
Oui. Ouvrez le `.hc22000` directement dans le cracker, ou importez un `.pcap` / `.pcapng` / `.cap` et laissez le convertisseur le préparer.
</details>

## Soutenir le projet

PixieCoreX est gratuit et indépendant. S'il vous est utile, tout montant aide — copiez une adresse depuis votre portefeuille :

| Monnaie | Adresse |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Adresses fournies à titre informatif — PixieCoreX ne demande jamais de paiement pour débloquer une fonction. Contact : [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Code et licence

Code source complet, instructions de compilation, notes de version et APK signé : **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML pour l'interface, Python pour le moteur, libusb pour la radio. USB OTG sans root ; root en option uniquement pour le mode Wi‑Fi du téléphone. Voir [LICENSE](LICENSE) et [NOTICE](NOTICE).
