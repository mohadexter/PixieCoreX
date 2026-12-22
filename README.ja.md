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

# PixieCoreX — Android で Wi‑Fi セキュリティ監査とハンドシェイク取得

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

**Android スマートフォンから USB OTG で Wi‑Fi をスキャン・取得・クラック・監査 — root 不要。root 化端末ではオプションで内蔵 Wi‑Fi モードも利用可能。**

## APK をダウンロード 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- ファイル: `PixieCoreX-1.1.2.apk` — 33,445,608 バイト
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- パッケージ: `ma.pixiedust.app` — 1.1.1 上に上書きインストール可能、設定と履歴は保持

## 1.1.2 の新機能

**新規**
- **OnlineHashCrack へのアップロード** — 取得したハンドシェイクや PMKID をアプリから直接送信：Settings で無料アカウントのメールを一度登録し確認すると、結果は OnlineHashCrack のダッシュボードに表示されます。パスワードや API キーは不要。
- **root による内蔵 Wi‑Fi** *(オプション)* — root 化端末では内蔵 Wi‑Fi を使用可能：初回起動時に「内蔵 Wi‑Fi（root）」か「USB OTG のみ」を一度選択し、必要に応じて Wi‑Fi を自動で有効化。Settings でいつでも変更可能。非 root 端末には影響しません。
- **アプリ内アップデート** — ダウンロードは PixieCoreX 内でプログレスバーと通知付きで実行され、検証（SHA-256 + 署名証明書）後に内蔵インストーラでインストール — システムのダウンロードアプリには何もキューされません。
- **プロジェクトを支援** — スキャン画面の Telegram 隣のハートボタン、Settings の Support カード、初回成功後の一度きりの支援リンク、寄付アドレスに USDT (TRC20) を追加。どの機能も課金でロックされません。

**改善**
- **Copy log** — 失敗後に短い診断ブロック（端末、アダプタ、段階、ログ末尾；PIN/PSK はマスク）をコピー。
- **WPA Cracker ボタン** — アンバー色になり、ハンドシェイクや PMKID 取得時は **Upload to OnlineHashCrack** の真下に配置。
- **PixieDust の高速化** — 同梱のネイティブ pixiewps エンジン（`libpixie_crack.so`）、forward-Ralink フォールバック付き。
- **PMKID 取得** — 採取時に `.hc22000` の隣に `.pcap` も保存。

**修正**
- **Android での USB アダプタ初期化** — MT7601U の再試行と RTL8812AU の処理。
- **チャネルスキャン** — チャネルホップの停止でスキャンが中断されなくなりました。
- **WPS セッション** — セッション処理と終了を改善。
- **USB 処理と診断** — エラー報告と復旧を明確化。

## 概要

**PixieCoreX** は Android 向けの Wi‑Fi セキュリティ監査ツールです。**USB OTG** アダプタで root なしに動作し、root 化端末ではオプションで**内蔵 Wi‑Fi** も使用できます：

1. 近くのアクセスポイントを**スキャン**しターゲットを選択。
2. WPA 4-way ハンドシェイクを**取得**、またはクライアントを待たずに **PMKID を採取**。
3. 取得ファイルを `hashcat` 形式（`.hc22000`）に**変換**。
4. 端末上でオフライン**クラック**：ワードリスト、内蔵リスト、SSID 派生、またはマスク。
5. ハンドシェイクまたは PMKID を **OnlineHashCrack** に**アップロード**（オプション、パスワード・API キー不要）。
6. 3 つのチェックでネットワークを**監査**：**PBC WPS**、**隠し SSID の公開**、**Evil twin**。

UI は **Java + XML**、無線エンジンは **Python 3.11**（Chaquopy）+ **libusb**。USB OTG モードは root も `wpa_supplicant` も不要。オプションの内蔵 Wi‑Fi モードは root を必要とし端末の supplicant を制御します。第二の端末は不要。

## 機能

| 機能 | 詳細 |
|---|---|
| 🤝 **WPA 4-way ハンドシェイク取得** | 保存前に内蔵バリデータで検証 |
| 🆔 **PMKID 採取** | 偽装した 1 回の関連付けで最初の EAPOL から PMKID を読み取り — クライアント待ち不要。2.4 GHz の WPA2-PSK 対応。`.hc22000` の隣に `.pcap`（beacon + M1）も保存 |
| ☁️ **OnlineHashCrack アップロード** *(オプション)* | Settings に無料アカウントのメールを登録し確認すると、取得ファイルが onlinehashcrack.com に送信され、結果はダッシュボードに表示。パスワード・API キー不要 |
| 📱 **root による内蔵 Wi‑Fi** *(オプション)* | 初回起動時に一度選択（内蔵 Wi‑Fi または USB OTG のみ、Settings で変更可）：管理スキャン、PBC WPS、PixieDust。非 root 端末は対象外 |
| ⚡ **PixieDust エンジン** | 同梱のネイティブ **pixiewps**（`libpixie_crack.so`）で WPS PIN を復元、forward-Ralink フォールバック付き、オンライン PIN 攻撃なし |
| 🔑 **オフライン WPA クラッカー** | 端末上で `.hc22000` をワードリストに照合：GitHub リスト、内蔵リスト、SSID 派生、またはマスク（最大 10,000,000 候補） |
| ⚡ **WPA Cracker ボタン** | 取得成功後、**Upload to OnlineHashCrack** の下のアンバーボタンからファイルを読み込んだ状態でクラッカーを起動 |
| 🔁 **キャプチャ変換** | `.pcap`、`.pcapng`、`.cap` をオフラインで `hashcat -m 22000` に変換；形式はバイト列から判定 |
| 🧰 **ハッシュ管理** | `.hc22000` の結合、重複削除、ネットワーク表示、セットまたは CSV のエクスポート |
| 🚀 **速度テスト** | 無線を使わずこの端末の PBKDF2 試行回数/秒を測定 |
| 📶 **PBC WPS 監査** | ルーターの WPS ボタンを押した後に 1 回の push-button セッション；PSK はカードに表示され Copy 可能 |
| 🕵️ **隠し SSID の公開** | 回数制限付きの probe キャンペーンで隠しネットワーク名を復元 |
| 👥 **Evil twin チェック** | 前回スキャンの同名 AP を比較し、弱いクローンや別メーカーの OUI を検出 — フレーム送信なし |
| 🛰️ **Rogue AP チェック** | Tools から前回スキャン全体に対して同じ比較、読み取り専用レポート |
| 🟢 **既知ルーター** | WPS が弱い 800 以上のルーターのオフライン DB（Ralink / Realtek / Broadcom） |
| 📡 **ライブクライアント表** | スキャン・取得中に MAC アドレスと信号強度を追跡 |
| 📶 **信号順リスト** | 強い順に表示、メーカーとモデルは既知なら表示、端末にキャッシュ |
| 📁 **ハンドシェイク保存** | `Download/Handshake`（`Android/data` ではない）、Settings で変更可能 |
| 📊 **結果とプライベート履歴** | **Handshake** / **PixieDust** の 2 タブ、ローカルのみ |
| ❌ **正直な失敗 + Copy log** | 失敗時は赤い X と実際の理由を表示；**Copy log** は短い診断（端末、アダプタ、段階、ログ；PIN/PSK マスク）をコピー |
| 🔄 **アプリ内更新** | GitHub の changelog を確認；プログレスバーと通知付きのアプリ内ダウンロード；SHA-256 + 証明書検証；内蔵インストーラからワンタップ導入 |
| ❤️ **プロジェクトを支援** | スキャンヘッダーのハートボタン、Settings の Support カード、初回成功後の一度きりのリンク、BTC / ETH / LTC / SOL / TRX / USDT (TRC20) アドレスのワンタップコピー — 有料機能なし |
| 🌍 **12 言語** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **システムフォント** | Roboto（Android 標準フォント）；ライトテーマのみ |

## ツールと Wi‑Fi 監査

**Tools 画面**（アダプタ不要）：ワードリストによる WPA Cracker、キャプチャ変換、ハッシュ管理、速度テスト、Rogue AP チェック、Settings、GitHub プロジェクトリンク。

**Wi‑Fi 監査**（ネットワークを開いたとき）：

| チェック | 内容 | 制限 |
|---|---|---|
| **PBC WPS** | WPS push-button セッション 1 回；ルーターが PSK を返す。先に WPS ボタンを押す | 1 回試行して停止 |
| **隠し SSID の公開** | 回数制限付き probe キャンペーンと応答照合で名前を復元 | 回数制限あり；フラッドなし |
| **Evil twin** | 前回スキャンの同名 AP を比較；弱いクローンや別メーカーを検出 | 読み取り専用 |

USB アダプタでは **PBC WPS** が唯一の WPS 経路。root 化端末の**内蔵 Wi‑Fi** モードでは **PixieDust**（OneShot 方式）を追加：端末の supplicant で WPS を 2 回交換し、pixiewps エンジンでオフラインに PIN を復元 — オンライン PIN 推測も deauth フラッドもありません。内蔵 Wi‑Fi の行では **PBC WPS** と **PixieDust** を提供；取得、PMKID、隠し SSID には引き続き USB アダプタが必要。

## 技術アーキテクチャ

| 層 | スタック |
|---|---|
| UI | Java + XML、12 言語 |
| エンジン | Python 3.11（Chaquopy）+ libusb 1.0.30 |
| ネイティブ | `libwpa.so` / `libwpa_ce.so`（PBKDF2 / WPA）、`libpixie_crack.so`（pixiewps）、チップセット別ドライバ |
| root（オプション） | 内蔵 Wi‑Fi：`su` + `wpa_supplicant` / `wpa_cli` + 同梱 `tcpdump`（PixieDust 用） |
| ABI | `arm64-v8a`、`armeabi-v7a` *（x86・エミュレータなし）* |
| 署名 | Release、v2 — 証明書 SHA-256 `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| 更新 | 起動時に `docs/update.json`（オフライン時は静かに）→ プログレスバーと通知付きアプリ内ダウンロード → SHA-256 + 証明書検証 → 内蔵インストーラ |

## Android 対応

| 項目 | 値 |
|---|---|
| `minSdk` | 21 — Android 5.0（Lollipop） |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABI | `arm64-v8a`、`armeabi-v7a` |
| 言語 | 12 |
| テーマ | ライトのみ |
| root | オプション — 内蔵 Wi‑Fi モードのみ；USB OTG は root 不要 |
| インターネット権限 | 更新確認/ダウンロード、ワードリスト取得、オプションの OnlineHashCrack アップロードのみ |

USB OTG 対応の Android 5.0 以降で動作（消費電力の大きいアダプタは給電ハブが必要な場合あり）；root 化端末ではオプションで内蔵 Wi‑Fi を使用可能。

## セキュリティとプライバシー

- **USB OTG は root 不要** — `wpa_supplicant` 不使用、第二の端末不要。root を求めるのは内蔵 Wi‑Fi モードを選んだ場合のみ。
- **PBC WPS は 1 回のみ** — 再試行なし、オンライン PIN 推測なし、既知 PIN リストなし。
- **内蔵 Wi‑Fi 上の PixieDust（root、オプション）** — 端末の supplicant で WPS を 2 回交換してオフラインに PIN を復元し PSK を読み取る。内蔵 Wi‑Fi モードを選択し同意ダイアログを承認した後でのみ実行。WEP なし。
- **隠し SSID の公開** — 回数制限付き probe キャンペーン後に停止して報告。
- **Evil twin** と **Rogue AP** — 前回スキャンの読み取り専用；何も送信しない。
- **取得時のオプション deauth** — 制限付き・対象限定でフラッドではない。許可されたネットワークでのみ使用。
- **PMKID 採取** — 偽装した 1 回の関連付けと応答の読み取り；クライアントへの deauth なし。
- **端末内のデータ**：ハンドシェイク、PIN、パスワードはアプリのプライベート領域に保存され、履歴を消去すると削除されます。**自動アップロードは一切ありません。** 唯一の外部送信は、あなたが確認するオプションの OnlineHashCrack アップロード（入力したメールの onlinehashcrack.com へ選択した取得ファイルを送信）；**Copy log** はマスク済み診断（PIN/PSK 非表示）のみコピー。
- **ネットワーク通信**：更新確認/ダウンロード、ワードリストのカタログと取得、オプションの OnlineHashCrack アップロード。

## 仕組み

### 1. WPA 4-way ハンドシェイク取得
アプリは対象ネットワークに同調しクライアントのハンドシェイク（M1–M4）を待ちます。クライアントが自動再接続しない場合、その BSSID で既に見たクライアントに**制限付き・対象限定**の deauth バーストを送信（最大 3 クライアント × 3 ラウンド、最大 4 バースト）。バリデータがクラック可能なペアを見つけた場合**のみ** pcap を保存します。

### 2. PMKID 採取
偽装した 1 回の関連付けで最初の EAPOL から PMKID を読み取ります。AP が公開しない場合は正直に報告。2.4 GHz の WPA2-PSK。`.hc22000` と `.pcap`（beacon + M1）を一緒に保存。

### 3. PBC WPS 監査
ルーターの WPS ボタンを押すと、アプリがアダプタを開き**1 回のセッション**を開始。成功 = Copy 付き PSK カード、失敗 = 赤い X と理由、再試行ループなし。

### 4. 隠し SSID の公開
隠し BSSID への回数制限付き probe キャンペーンと応答照合；結果は名前、または probe 回数と理由。

### 5. Evil twin チェック
前回スキャンの同名 AP をグループ化し、より弱い暗号化や異なる OUI を検出。読み取り専用。

### 6. OnlineHashCrack アップロード（オプション）
1. **Settings → OnlineHashCrack** に無料アカウントのメールを入力（パスワードや API キーは保存しない）。
2. ハンドシェイクまたは PMKID 取得後、**Upload to OnlineHashCrack** をタップして確認。
3. ファイル（`.pcap`、`.cap`、`.pcapng`、最大 100 MB）が onlinehashcrack.com に送信され、結果カードに受理・送信済み・拒否されたハッシュ数が表示されます。
4. タスクと状態は OnlineHashCrack のダッシュボードに表示され、通知はアカウントのメールに届きます。

### 7. root による内蔵 Wi‑Fi（オプション）
root 化端末では初回起動時に **Use the phone's own Wi-Fi (root)** または **USB OTG only**（「Don't ask again」付き）を提示；**Settings → Phone Wi-Fi (root)** で変更可能。

- **スキャン** — Android の `wpa_supplicant` が管理スキャンを実行（結果に WPS フラグ付き）、OTG アダプタ不要。
- **PBC WPS** — 端末の supplicant 経由で 1 回の push-button 交換。
- **PixieDust** — OneShot 方式：専用 supplicant（`-dd -K`）と同梱 `tcpdump` が M1–M3 を取得、pixiewps エンジンがオフラインに PIN を復元し、実際の PIN で 2 回目の交換を行い Network Key を読み取る。システムの supplicant は停止後に再起動。
- 取得、PMKID、隠し SSID には引き続き USB アダプタが必要；非 root 端末には root の要求は一切表示されません。

## 対応ハードウェア

**バンド**列はアダプタが 5/6 GHz に対応するか 2.4 GHz のみかを示します。

| グループ | チップセット | アダプタ / 型番 | バンド |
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

## インターフェースと更新

- **Scan** — 近くのアクセスポイント、信号の強い順、メーカーとモデル付き；ヘッダーにハートボタンと Telegram。
- **ネットワーク** — BSSID、チャネル、暗号化、WPS バージョン、クライアント数のカード、続いて **Wi‑Fi audit**、**Capture WPA handshake**、**PMKID**。
- **Capture** — 5 段階の分かりやすい説明と 1 つの Start/Stop ボタン。
- **成功/失敗** — パスと Open/Copy、または赤い X と理由および **Copy log**。
- **Tools** — WPA Cracker、Capture converter、Hash manager、Test crack、Rogue AP check、Settings、プロジェクトリンク。
- **Settings** — ハンドシェイク保存先、スキャン時間、OnlineHashCrack メール、更新、言語、アダプタドライバ、内蔵 Wi‑Fi（root）モード、Support カード、「すべてのネットワークを表示」。
- **履歴** — **Handshake** / **PixieDust** の 2 タブ；Clear は表示中のタブのみ削除。
- **Support** — ハートボタン、Settings カード、初回成功後の一度きりのリンク。

**更新：**
1. 起動時、接続があれば GitHub の `docs/update.json` を読み取る（オフライン時は静か）。
2. 新しいバージョン → 低優先度通知 + ダイアログ：**What's new / Later / Download**。
3. **Download** はアプリ内で APK を取得（フォアグラウンドサービス + プログレスバー + 通知 — `DownloadManager` 不使用）、SHA-256 と署名証明書を検証；不一致時はファイルを削除しインストールを阻止。
4. 「インストール可能」通知から内蔵インストーラを開き、再検証して Install タップ時にシステムインストーラへ渡す。
5. **Later** は次バージョンまでそのリリースを非表示；**What's new** は更新後に同梱 changelog からオフライン表示でき、**About → Release notes** からも確認可能。

## 正直な制限

- リストの型番は**ヒント**であり保証ではない — チップやファームウェアにより異なり、試行前に脆弱性を主張することはありません。
- **オンライン PIN 攻撃なし** — 既知 PIN リストとオンライン推測は 1.1.x で削除。USB では PBC WPS が唯一の経路。root 化端末の内蔵 Wi‑Fi モードでは PixieDust を追加：WPS 2 回交換後に pixiewps でオフライン PIN 復元。
- **ロックアウト回避なし** — PBC を 1 回試行して停止・報告。
- **PMKID** は 2.4 GHz で実際に PMKID を公開する WPA2-PSK ネットワークが必要。
- **マスククラックは上限** 10,000,000 候補；スマホは GPU より遅い。
- **安価なアダプタの多くは 2.4 GHz のみ** — 5/6 GHz は上記のアダプタが必要；非対応チャネルは偽装せず拒否。
- **USB OTG は root 不要** — USB 経路はアダプタと同梱ドライバを使用。root と端末の `wpa_supplicant` は root 化端末で内蔵 Wi‑Fi モードを有効にした場合のみ使用；すべての内蔵無線が monitor モードに対応するわけではなく、PixieDust は WPS 対応でビルドされた supplicant が必要。
- **実機テストの主張はありません** — ご自身の端末・アダプタ・ネットワークでビルドしてテストしてください。

## FAQ

<details>
<summary><strong>これは合法ですか？</strong></summary>
自分のネットワーク、または書面で許可されたネットワークの監査が想定用途です。所有していないネットワークへの攻撃はほとんどの国で違法です。
</details>

<details>
<summary><strong>なぜ APK が大きいのですか？</strong></summary>
Python 3.11（Chaquopy）、libusb、エンジン、ファームウェア、ネイティブ pixiewps、root 用ツール（`tcpdump`）を同梱し、インストール時に展開されます。
</details>

<details>
<summary><strong>インターネットは必要ですか？</strong></summary>
いいえ — スキャン、取得、PMKID、監査、クラッカーはオフラインで動作。更新確認/ダウンロード、ワードリスト、オプションの OnlineHashCrack アップロードのみ通信します。
</details>

<details>
<summary><strong>パスワードは送信されますか？</strong></summary>
いいえ。ハンドシェイク、PIN、パスワードは端末のアプリ専用領域に残ります。自動アップロードは一切ありません；唯一の送信はあなたが確認するオプションの OnlineHashCrack アップロードです（選択した取得ファイルを送信し、PIN やパスワードは送信しません）。
</details>

<details>
<summary><strong>他のツールのキャプチャをクラックできますか？</strong></summary>
はい。`.hc22000` をクラッカーで直接開くか、`.pcap` / `.pcapng` / `.cap` をインポートしてコンバータで準備できます。
</details>

## プロジェクトを支援

PixieCoreX は無料で独立しています。役に立ったら、任意の金額が助けになります — ウォレットからアドレスをコピーしてください：

| 通貨 | アドレス |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

アドレスは情報提供のみ — PixieCoreX は機能の解放のために支払いを求めることはありません。連絡先：[t.me/PixieDustapp](https://t.me/PixieDustapp)

## コードとライセンス

完全なソースコード、ビルド手順、リリースノート、署名済み APK：**https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — UI は Java/XML、エンジンは Python、無線は libusb。USB OTG は root 不要；root は内蔵 Wi‑Fi モードのみでオプションです。[LICENSE](LICENSE) と [NOTICE](NOTICE) を参照。
