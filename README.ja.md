<p align="center">
  <a href="README.md">English</a> •
  <a href="README.ar.md">العربية</a> •
  <a href="README.de.md">Deutsch</a> •
  <a href="README.es.md">Español</a> •
  <a href="README.fr.md">Français</a> •
  <a href="README.id.md">Bahasa Indonesia</a> •
  <a href="README.it.md">Italiano</a> •
  <b>日本語</b> •
  <a href="README.pt.md">Português</a> •
  <a href="README.ru.md">Русский</a> •
  <a href="README.tr.md">Türkçe</a> •
  <a href="README.zh-CN.md">简体中文</a>
</p>

# PixieCoreX — Android スマホで Wi‑Fi の安全性をチェック＆ハンドシェイクを保存

<p align="center">
  <a href="https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2">
    <img src="https://img.shields.io/badge/Release-1.1.2-blue" alt="Release 1.1.2">
  </a>
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Android">
  <img src="https://img.shields.io/badge/License-GPL--2.0-blue" alt="GPL-2.0">
</p>

<p align="center">
  <a href="ARTICLE.md">📄 技術記事 (EN)</a> •
  <a href="README-BUILD.md">🔧 ビルドガイド (AR)</a> •
  <a href="https://t.me/PixieDustapp">💬 Telegram</a>
</p>

**Android スマホに USB OTG でつないで、Wi‑Fi のスキャン・キャプチャ・解析・チェックができます。root は不要。root 化したスマホなら、スマホ内蔵の Wi‑Fi を使うモードも選べます。**

## APK をダウンロード 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- ファイル: `PixieCoreX-1.1.2.apk` — 33,445,608 バイト
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- パッケージ: `ma.pixiedust.app` — 1.1.1 の上からそのまま入れられて、設定と履歴も残ります

## 1.1.2 の新機能

**新規**
- **OnlineHashCrack にアップロード** — キャプチャしたハンドシェイクや PMKID をアプリからそのまま送れます。Settings で無料アカウントのメールを一度入れて確認すれば、結果は OnlineHashCrack のダッシュボードに表示されます。パスワードも API キーも不要です。
- **root でスマホ内蔵 Wi‑Fi** *(オプション)* — root 化したスマホなら内蔵 Wi‑Fi を使えます。初回起動時に「スマホ内蔵 Wi‑Fi（root）」か「USB OTG のみ」を一度選べばOK。必要に応じて Wi‑Fi は自動でオンになります。Settings でいつでも変更できます。root 化していないスマホには関係ありません。
- **アプリ内でアップデート** — ダウンロードは PixieCoreX の中で進捗バーと通知つきで実行され、チェック（SHA-256 + 署名証明書）のあと内蔵インストーラーでインストール — システムのダウンロードアプリには何も残りません。
- **プロジェクトを応援** — スキャン画面の Telegram の横にハートボタン、Settings に Support カード、初回成功後に一度だけ出る応援リンク、それに寄付アドレスへ USDT (TRC20) を追加。どの機能もお金を払わないと使えない、なんてことはありません。

**改善**
- **Copy log** — 失敗したときに、短い診断ブロック（端末、アダプター、段階、ログの末尾；PIN/PSK は伏せ字）をコピーして、サポートチャットにそのまま貼れます。
- **WPA Cracker ボタン** — アンバー色になって、ハンドシェイクや PMKID をキャプチャしたときは **Upload to OnlineHashCrack** のすぐ下に出ます。
- **PixieDust がもっと速く** — 内蔵のネイティブ pixiewps エンジン（`libpixie_crack.so`）と、forward-Ralink のフォールバック付き。
- **PMKID のキャプチャ** — 採取時に `.hc22000` の隣に `.pcap` も保存するようになりました。

**修正**
- **Android での USB アダプター起動** — MT7601U の再試行と RTL8812AU の扱いを改善。
- **チャンネルスキャン** — チャンネル切り替えが詰まっても、スキャン全体が止まらなくなりました。
- **WPS セッション** — セッションの扱いと終了がきれいになりました。
- **USB と診断** — エラー報告と復旧がもっと分かりやすく。

## かんたんに言うと

**PixieCoreX** は Android で Wi‑Fi の安全性をチェックするためのツールです。**USB OTG** アダプターを使えば root なしで動きます。root 化したスマホなら、**スマホ内蔵の Wi‑Fi** もオプションで使えます：

1. 近くのアクセスポイントをスキャンして、ターゲットを選ぶ。
2. WPA の 4-way ハンドシェイクをキャプチャするか、クライアントを待たずに **PMKID を採取**。
3. キャプチャを `hashcat` 形式（`.hc22000`）に変換。
4. スマホの中でオフライン解析：ワードリスト、内蔵リスト、SSID のバリエーション、マスク。
5. ハンドシェイクか PMKID を **OnlineHashCrack** にアップロード（オプション、パスワードも API キーも不要）。
6. 3 つのチェックでネットワークを**点検**：**PBC WPS**、**隠し SSID の公開**、**Evil twin**。

画面まわりは **Java + XML**、無線まわりは **Python 3.11**（Chaquopy）＋ **libusb**。USB OTG モードは root も `wpa_supplicant` も使いません。オプションのスマホ内蔵 Wi‑Fi モードは root が必要で、スマホの supplicant を動かします。別の端末は要りません。

## 機能

| 機能 | 詳細 |
|---|---|
| 🤝 **WPA 4-way ハンドシェイクのキャプチャ** | 保存する前に内蔵のチェッカーがきちんと確認します |
| 🆔 **PMKID の採取** | 偽の関連付けを 1 回やって、最初の EAPOL から PMKID を読むだけ — クライアントを待たなくてOK。2.4 GHz の WPA2-PSK 向け。`.hc22000` の隣に `.pcap`（beacon + M1）も保存します |
| ☁️ **OnlineHashCrack にアップロード** *(オプション)* | Settings に無料アカウントのメールを入れて確認すると、キャプチャが onlinehashcrack.com に送られ、結果はダッシュボードで見られます。パスワードも API キーも不要 |
| 📱 **root でスマホ内蔵 Wi‑Fi** *(オプション)* | 起動時に一度だけ選べます（スマホ内蔵 Wi‑Fi か USB OTG のみ、Settings で変更可）：管理スキャン、PBC WPS、PixieDust。root なしのスマホはそのまま |
| ⚡ **PixieDust エンジン** | 内蔵のネイティブ **pixiewps**（`libpixie_crack.so`）で WPS PIN を復元。forward-Ralink のフォールバック付きで、オンラインで PIN を総当たりしません |
| 🔑 **オフライン WPA クラッカー** | スマホの中で `.hc22000` をワードリストに照合：GitHub のリスト、内蔵リスト、SSID のバリエーション、マスク（最大 10,000,000 候補） |
| ⚡ **WPA Cracker ボタン** | キャプチャに成功したら、**Upload to OnlineHashCrack** のすぐ下にあるアンバーのボタンから、ファイルを読み込んだ状態でクラッカーを開けます |
| 🔁 **キャプチャ変換** | `.pcap`、`.pcapng`、`.cap` をオフラインで `hashcat -m 22000` に変換；形式は中身のバイトから判定 |
| 🧰 **ハッシュ管理** | `.hc22000` をまとめる、重複を消す、ネットワークを一覧、セットや CSV で書き出す |
| 🚀 **速度テスト** | 無線には触らず、このスマホで 1 秒に何回 PBKDF2 を試せるか測ります |
| 📶 **PBC WPS チェック** | ルーターの WPS ボタンを押してから、push-button セッションを 1 回だけ。PSK はカードに表示され、Copy できます |
| 🕵️ **隠し SSID の公開** | 回数を絞った probe で、隠されたネットワーク名を割り出します |
| 👥 **Evil twin チェック** | 前回のスキャンで同じ名前の AP を全部比べて、弱いコピーや別メーカーをマーク — 何も送信しません |
| 🛰️ **Rogue AP チェック** | Tools から、前回のスキャン全体に対して同じ比べ方をします。読み取り専用レポート |
| 🟢 **既知のルーター** | WPS が弱いルーター 800 台以上のオフライン DB（Ralink / Realtek / Broadcom） |
| 📡 **クライアントのライブ表** | スキャンやキャプチャ中に MAC アドレスと電波の強さを追いかけます |
| 📶 **電波の強い順リスト** | 強い順に並べて、メーカーと型番が分かれば表示。スマホ内にキャッシュ |
| 📁 **ハンドシェイクの保存先** | `Download/Handshake`（`Android/data` ではない）、Settings で変更可 |
| 📊 **結果と自分だけの履歴** | **Handshake** / **PixieDust** の 2 タブ、保存はスマホ内だけ |
| ❌ **失敗は正直に + Copy log** | 失敗したら赤い X と本当の理由を表示；**Copy log** は伏せ字入りの短い診断（端末、アダプター、段階、ログ；PIN/PSK は非表示）をコピー |
| 🔄 **アプリ内アップデート** | GitHub の changelog を確認；アプリ内で進捗バーと通知つきダウンロード；SHA-256 と証明書をチェック；内蔵インストーラーからワンタップで導入 |
| ❤️ **プロジェクトを応援** | スキャン画面のハートボタン、Settings の Support カード、初回成功後に一度だけのリンク、BTC / ETH / LTC / SOL / TRX / USDT (TRC20) のアドレスをワンタップでコピー — 有料機能はありません |
| 🌍 **12 言語** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **システムフォント** | Roboto（Android 標準フォント）；ライトテーマのみ |

## ツールと Wi‑Fi チェック

**Tools 画面**（アダプター不要）：ワードリストで WPA Cracker、キャプチャ変換、ハッシュ管理、速度テスト、Rogue AP チェック、Settings、GitHub プロジェクトへのリンク。

**Wi‑Fi チェック**（ネットワークを開いたとき）：

| チェック | 何をするか | 制限 |
|---|---|---|
| **PBC WPS** | WPS の push-button セッションを 1 回。ルーターが PSK を返します。先に WPS ボタンを押してください | 1 回試したら終了 |
| **隠し SSID の公開** | 回数を絞った probe と応答の照合で名前を割り出す | 回数制限あり；フラッドなし |
| **Evil twin** | 前回のスキャンで同じ名前の AP を比べて、弱いコピーや別メーカーをマーク | 読み取り専用 |

USB アダプターでは、WPS の道は **PBC WPS** だけです。root 化したスマホでは、**スマホ内蔵 Wi‑Fi** モードで **PixieDust**（OneShot 方式）が使えます：スマホの supplicant 経由で WPS を 2 回やり取りして、あとは pixiewps エンジンがオフラインで PIN を復元 — オンラインで PIN を総当たりしたり、deauth をフラッドさせたりしません。スマホ内蔵 Wi‑Fi の行では **PBC WPS** と **PixieDust** が使えます。キャプチャ、PMKID、隠し SSID には今までどおり USB アダプターが必要です。

## 技術構成

| 層 | 使っているもの |
|---|---|
| 画面 | Java + XML、12 言語 |
| エンジン | Python 3.11（Chaquopy）＋ libusb 1.0.30 |
| ネイティブ | `libwpa.so` / `libwpa_ce.so`（PBKDF2 / WPA）、`libpixie_crack.so`（pixiewps）、チップごとのドライバー |
| root（オプション） | スマホ内蔵 Wi‑Fi：`su` ＋ `wpa_supplicant` / `wpa_cli` ＋ PixieDust 用の内蔵 `tcpdump` |
| ABI | `arm64-v8a`、`armeabi-v7a` *（x86 なし、エミュレーターなし）* |
| 署名 | Release、v2 — 証明書 SHA-256 `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| アップデート | 起動時に `docs/update.json`（オフラインなら何も言わずスルー）→ アプリ内で進捗バーと通知つきダウンロード → SHA-256 と証明書をチェック → 内蔵インストーラー |

## Android 対応

| 項目 | 値 |
|---|---|
| `minSdk` | 21 — Android 5.0（Lollipop） |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABI | `arm64-v8a`、`armeabi-v7a` |
| 言語 | 12 |
| テーマ | ライトのみ |
| root | オプション — スマホ内蔵 Wi‑Fi モードのときだけ；USB OTG は root 不要 |
| インターネット権限 | アップデートの確認・ダウンロード、ワードリストの取得、オプションの OnlineHashCrack アップロードのみ |

USB OTG に対応した Android 5.0 以降で動きます（電気をたくさん使うアダプターは、電源付きハブが必要なこともあります）。root 化したスマホなら、内蔵 Wi‑Fi もオプションで使えます。

## セキュリティとプライバシー

- **USB OTG は root 不要** — `wpa_supplicant` は使わず、別の端末も要りません。root をお願いするのは、スマホ内蔵 Wi‑Fi モードを選んだときだけです。
- **PBC WPS は 1 回だけ** — やり直しなし、オンラインでの PIN 総当たりなし、PIN リストもなし。
- **スマホ内蔵 Wi‑Fi での PixieDust（root、オプション）** — スマホの supplicant 経由で WPS を 2 回やり取りし、オフラインで PIN を復元して PSK を読み取ります。スマホ内蔵 Wi‑Fi モードを選んで、同意ダイアログを承認したあとにだけ動きます。WEP は扱いません。
- **隠し SSID の公開** — 回数を絞った probe を流して、終わったら結果を報告します。
- **Evil twin** と **Rogue AP** — 前回のスキャンを読み取るだけ。何も送信しません。
- **キャプチャ中のオプション deauth** — 回数も相手も絞っていて、フラッドはしません。許可されたネットワークだけで使ってください。
- **PMKID の採取** — 偽の関連付けを 1 回やって応答を読むだけ。クライアントへの deauth はしません。
- **スマホ内のデータ**：ハンドシェイク、PIN、パスワードはアプリ専用の保存場所に残ります。履歴を消せば一緒に消えます。**勝手にアップロードすることはありません。** 外へ出るのは、あなたが確認したオプションの OnlineHashCrack アップロードだけ（入力したメールの onlinehashcrack.com へ、選んだキャプチャファイルを送ります）；**Copy log** がコピーするのは伏せ字入りの診断だけ（PIN/PSK は非表示）です。
- **ネットワーク通信**：アップデートの確認・ダウンロード、ワードリストの一覧と取得、オプションの OnlineHashCrack アップロード。

## しくみ

### 1. WPA 4-way ハンドシェイクのキャプチャ
アプリはターゲットのネットワークに合わせて、クライアントのハンドシェイク（M1–M4）を待ちます。クライアントが自分からつなぎ直さないときは、その BSSID で見かけたクライアントに**回数と相手を絞った** deauth を送ります（最大 3 クライアント × 3 回、バーストは最大 4 回）。チェッカーが解析できるペアを見つけたとき**だけ** pcap を保存します。

### 2. PMKID の採取
偽の関連付けを 1 回やって、最初の EAPOL から PMKID を読みます。AP が教えてくれないときは、そのまま正直に伝えます。2.4 GHz の WPA2-PSK 向け。`.hc22000` と `.pcap`（beacon + M1）を一緒に保存します。

### 3. PBC WPS チェック
ルーターの WPS ボタンを押したら、アプリがアダプターを開いて**セッションを 1 回だけ**始めます。成功なら Copy 付きの PSK カード、失敗なら赤い X と理由。やり直しループはありません。

### 4. 隠し SSID の公開
隠し BSSID に回数を絞った probe を送って応答を照合；結果は名前か、probe の回数と理由です。

### 5. Evil twin チェック
前回のスキャンで同じ名前の AP をまとめて、暗号が弱いコピーや OUI が違うものをマーク。読み取り専用です。

### 6. OnlineHashCrack にアップロード（オプション）
1. **Settings → OnlineHashCrack** に、無料アカウントのメールを入力（パスワードや API キーは保存しません）。
2. ハンドシェイクか PMKID をキャプチャしたら、**Upload to OnlineHashCrack** をタップして確認。
3. ファイル（`.pcap`、`.cap`、`.pcapng`、最大 100 MB）が onlinehashcrack.com に送られ、結果カードに「受理・送信済み・拒否」のハッシュ数が出ます。
4. タスクと状態は OnlineHashCrack のダッシュボードに表示され、通知はアカウントのメールに届きます。

### 7. root でスマホ内蔵 Wi‑Fi（オプション）
root 化したスマホでは、初回起動で **Use the phone's own Wi-Fi (root)** か **USB OTG only**（「Don't ask again」付き）を聞いてきます。**Settings → Phone Wi-Fi (root)** で変更できます。

- スキャン — Android の `wpa_supplicant` が管理スキャンを行います（結果には WPS フラグ付き）。OTG アダプターは不要。
- **PBC WPS** — スマホの supplicant 経由で push-button を 1 回。
- **PixieDust** — OneShot 方式：専用の supplicant（`-dd -K`）と内蔵 `tcpdump` で M1–M3 を取得し、pixiewps エンジンがオフラインで PIN を復元、そのあと本物の PIN でもう一度やり取りして Network Key を読みます。システムの supplicant は止めてから、あとで再起動します。
- キャプチャ、PMKID、隠し SSID には今までどおり USB アダプターが必要です。root なしのスマホには root のお願いは一切出ません。

## 対応ハードウェア

**バンド**列は、そのアダプターが 5/6 GHz まで対応するか、2.4 GHz だけかを見分けるためのものです。

| グループ | チップ | アダプター / 型番 | バンド |
|---|---|---|---|
| Ralink | RT5370 | — | 2.4 GHz のみ |
| Ralink | RT5372 | — | 2.4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2.4 / 5 GHz |
| Ralink | RT3070 | high power | 2.4 GHz のみ |
| Ralink | RT2570 | legacy | 2.4 GHz のみ |
| MediaTek | MT7601U | (Ralink id) | 2.4 GHz のみ |
| MediaTek | MT7610U | AC600 | 2.4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2.4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2.4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2.4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | 2.4 GHz のみ |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | 2.4 GHz のみ |
| Realtek | RTL8188FTV | — | 2.4 GHz のみ |
| Realtek | RTL8192EU | DWA-131 rev. E | 2.4 GHz のみ |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(実験的)* | AWUS036NHR, EW-7811Un, WNA1000M | 2.4 GHz のみ |
| Realtek | RTL8812AU | AWUS036ACH | 2.4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2.4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2.4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2.4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2.4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2.4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | 2.4 GHz のみ |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | 2.4 GHz のみ |
| TP-Link | Archer T2U Plus | — | 2.4 / 5 GHz |

ARM のみ — `arm64-v8a` と `armeabi-v7a`。

## スクリーンショット (1.1.2)

これらのスクリーンショットは **1.1.2** を実行している実機で撮影されたものです — Tools画面、Wi‑Fi監査、オフラインクラッカー、OnlineHashCrackアップロード、ルート化した端末のWi‑Fi、アプリ内アップデートを示しています。

| ネットワーク詳細 | キャプチャ画面 | 結果 | スキャン画面 |
|---|---|---|---|
| ![ネットワーク詳細](docs/screenshots/screen1.jpg) | ![キャプチャ画面](docs/screenshots/screen2.jpg) | ![結果](docs/screenshots/screen3.jpg) | ![スキャン画面](docs/screenshots/screen4.jpg) |

| Tools画面 | WPA Cracker |
|---|---|
| ![Tools画面](docs/screenshots/screen5.jpg) | ![WPA Cracker](docs/screenshots/IMG_20261204_225415.jpg) |

- **ネットワーク詳細** — ハンドシェイクキャプチャとPixieDust攻撃のアクションカード。ネットワークのセキュリティ、チャネル、WPS情報を表示。
- **キャプチャ画面** — 保存したファイルパスを示す「Handshake saved」ダイアログ付きの5段階キャプチャ画面。
- **結果** — 復元したPINとPSKの概要、コピーボタンと「New scan」。
- **スキャン画面** — シグナル、WPSバッジ、クライアント数、Adapter/Scanボタンを備えたネットワーク一覧。
- **Tools画面** — WPA Cracker、キャプチャ変換、ハッシュ管理、クラックテスト、Rogue APチェック、設定、GitHubリンク。
- **WPA Cracker** — オフライン単語リストクラック：ハッシュと単語リストの選択、リアルタイムの進捗、速度、残り時間。

## 画面とアップデート

- **Scan** — 近くのアクセスポイントを電波の強い順に、メーカーと型番付きで。ヘッダーにハートボタンと Telegram。
- **ネットワーク** — BSSID、チャンネル、暗号化、WPS のバージョン、クライアント数を表示するカード。その下に **Wi‑Fi audit**、**Capture WPA handshake**、**PMKID**。
- **Capture** — 5 つの段階をやさしく説明、ボタンは Start/Stop の 1 つだけ。
- **成功/失敗** — パスと Open/Copy、または赤い X と理由、そして **Copy log**。
- **Tools** — WPA Cracker、Capture converter、Hash manager、Test crack、Rogue AP check、Settings、プロジェクトへのリンク。
- **Settings** — ハンドシェイクの保存先、スキャン時間、OnlineHashCrack のメール、アップデート、言語、アダプターのドライバー、スマホ内蔵 Wi‑Fi（root）モード、Support カード、「すべてのネットワークを表示」。
- **履歴** — **Handshake** / **PixieDust** のタブ；Clear は今見ているタブだけを消します。
- **Support** — ハートボタン、Settings のカード、初回成功後に一度だけのリンク。

**アップデート：**
1. 起動してネットにつながっていれば、GitHub の `docs/update.json` を読みます（オフラインなら何も言いません）。
2. 新しいバージョンがあれば → 控えめな通知＋ダイアログ：**What's new / Later / Download**。
3. **Download** はアプリの中で APK をダウンロード（フォアグラウンドサービス＋進捗バー＋通知 — `DownloadManager` は使いません）。そのあと SHA-256 と署名証明書をチェックし、少しでも違えばファイルを消してインストールを止めます。
4. 「インストールの準備ができました」の通知から内蔵インストーラーが開き、もう一度チェックしてから、Install をタップするとシステムのインストーラーに渡します。
5. **Later** は次のバージョンが出るまでそのリリースを隠します。**What's new** はアップデート後に内蔵 changelog からオフラインで見られ、**About → Release notes** からも開けます。

## 正直な限界

- リストにある型番は**ヒント**であって、保証ではありません。チップもファームウェアもいろいろなので、試す前に「穴がある」とは言いません。
- **オンラインで PIN を総当たりしない** — PIN リストとオンライン総当たりは 1.1.x でなくなりました。USB では PBC WPS が唯一の道。root 化したスマホでは、スマホ内蔵 Wi‑Fi モードで PixieDust が使えます：WPS を 2 回やり取りして、pixiewps でオフラインに PIN を復元。
- **ロックアウトを突破しない** — PBC を 1 回試したら止めて報告します。
- **PMKID** は、2.4 GHz で本当に PMKID を出してくれる WPA2-PSK のネットワークが必要です。
- **マスク解析の上限** は 10,000,000 候補。スマホは GPU より遅いです。
- **安いアダプターの多くは 2.4 GHz のみ** — 5/6 GHz には上の表のアダプターが必要です。対応していないチャンネルは、ごまかさずに断ります。
- **USB OTG は root 不要** — USB の道はアダプターと内蔵ドライバーを通ります。root とスマホの `wpa_supplicant` を使うのは、root 化した端末でスマホ内蔵 Wi‑Fi モードをオンにしたときだけ。内蔵無線が全部 monitor モードに対応しているわけではなく、PixieDust には WPS 対応でビルドされた supplicant が必要です。
- **実機でテストしたとはここでは言いません** — 自分のスマホ、アダプター、ネットワークでビルドして試してください。

## FAQ

<details>
<summary><strong>これは合法ですか？</strong></summary>
自分のネットワーク、または書面で許可をもらったネットワークを調べるのが本来の使い方です。人のネットワークを攻撃するのは、ほとんどの国で違法です。
</details>

<details>
<summary><strong>なぜ APK が大きいの？</strong></summary>
Python 3.11（Chaquopy）、libusb、エンジン、ファームウェア、ネイティブ pixiewps、root 用ツール（`tcpdump`）が入っていて、インストール時に展開されるからです。
</details>

<details>
<summary><strong>ネットは必要？</strong></summary>
いいえ — スキャン、キャプチャ、PMKID、チェック、クラッカーはオフラインで動きます。ネットを使うのは、アップデートの確認・ダウンロード、ワードリスト、オプションの OnlineHashCrack アップロードだけです。
</details>

<details>
<summary><strong>パスワードは送られる？</strong></summary>
いいえ。ハンドシェイク、PIN、パスワードはスマホのアプリ専用領域に残ります。自動でアップロードすることはありません。送るのは、あなたが確認したオプションの OnlineHashCrack アップロードだけです（選んだキャプチャファイルを onlinehashcrack.com に送り、PIN やパスワードは送りません）。
</details>

<details>
<summary><strong>他のツールのキャプチャも解析できる？</strong></summary>
はい。`.hc22000` をクラッカーで直接開くか、`.pcap` / `.pcapng` / `.cap` を読み込んでコンバーターに準備させてください。
</details>

## プロジェクトを応援

PixieCoreX は無料で、個人でやっています。役に立ったら、いくらでも励みになります — ウォレットからアドレスをコピーしてください：

| 通貨 | アドレス |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

アドレスは参考まで — PixieCoreX が機能を解放するためにお金を求めることはありません。連絡先：[t.me/PixieDustapp](https://t.me/PixieDustapp)

## コードとライセンス

ソースコード全体、ビルド手順、リリースノート、署名済み APK：**https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — 画面は Java/XML、エンジンは Python、無線は libusb。USB OTG は root 不要、root はスマホ内蔵 Wi‑Fi モードのときだけオプションです。[LICENSE](LICENSE) と [NOTICE](NOTICE) を見てください。
