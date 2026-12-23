<p align="center">
  <a href="README.md">English</a> •
  <a href="README.ar.md">العربية</a> •
  <a href="README.de.md">Deutsch</a> •
  <a href="README.es.md">Español</a> •
  <a href="README.fr.md">Français</a> •
  <a href="README.id.md">Bahasa Indonesia</a> •
  <a href="README.it.md">Italiano</a> •
  <a href="README.ja.md">日本語</a> •
  <a href="README.pt.md">Português</a> •
  <a href="README.ru.md">Русский</a> •
  <a href="README.tr.md">Türkçe</a> •
  <b>简体中文</b>
</p>

# PixieCoreX — 直接在 Android 手机上检查 Wi‑Fi 安全、抓取握手

<p align="center">
  <a href="https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2">
    <img src="https://img.shields.io/badge/Release-1.1.2-blue" alt="Release 1.1.2">
  </a>
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Android">
  <img src="https://img.shields.io/badge/License-GPL--2.0-blue" alt="GPL-2.0">
</p>

<p align="center">
  <a href="ARTICLE.md">📄 技术文章 (EN)</a> •
  <a href="README-BUILD.md">🔧 构建指南 (AR)</a> •
  <a href="https://t.me/PixieDustapp">💬 Telegram</a>
</p>

**插上 USB OTG 网卡，就能在 Android 手机上扫描、抓包、跑包、检查 Wi‑Fi —— 不用 root；手机要是已经 root，还可以选它自带的 Wi‑Fi 来用。**

## 下载 APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- 文件：`PixieCoreX-1.1.2.apk` — 33,445,608 字节
- SHA-256：`1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- 包名：`ma.pixiedust.app` — 直接盖在 1.1.1 上装，设置和历史都还在

## 1.1.2 新东西

**新增**
- **上传到 OnlineHashCrack** — 抓到的握手或 PMKID 直接在 App 里发走：在 Settings 里填一次免费账号的邮箱，确认一下，结果就出现在你的 OnlineHashCrack 面板里。不用密码，也不用 API 密钥。
- **用 root 跑手机自带 Wi‑Fi** *(可选)* — 已 root 的手机可以用自己的 Wi‑Fi：第一次打开时选一次"手机 Wi‑Fi（root）"或"只用 USB OTG"，需要时 Wi‑Fi 会自己打开。随时能在 Settings 里改。没 root 的手机完全不受影响。
- **App 内更新** — 下载就在 PixieCoreX 里跑，有进度条和通知，下完先校验（SHA-256 + 签名证书），再由内置安装器安装 —— 系统"下载"App 里不会多出任何东西。
- **支持项目** — 扫描页标题栏 Telegram 旁边多了心形按钮，Settings 里有 Support 卡片，第一次成功后弹一次支持链接，捐赠地址里也加了 USDT（TRC20）。没有任何功能是付钱才能用的。

**改进**
- **Copy log** — 出错了就复制一小段诊断信息（设备、网卡、阶段、日志尾巴；PIN/PSK 已打码），直接粘到支持聊天里就行。
- **WPA Cracker 按钮** — 现在是琥珀色，抓到握手或 PMKID 后就待在 **Upload to OnlineHashCrack** 正下方。
- **PixieDust 更快了** — 内置原生 pixiewps 引擎（`libpixie_crack.so`），还有 forward-Ralink 兜底。
- **PMKID 抓包** — 收集时会在 `.hc22000` 旁边多存一个 `.pcap`。

**修复**
- **Android 上 USB 网卡启动** — MT7601U 现在会多试几次，RTL8812AU 也处理得更稳。
- **信道扫描** — 信道切换卡住也不会再把整个扫描搞挂。
- **WPS 会话** — 会话的处理和收尾更干净。
- **USB 和诊断** — 报错和恢复提示更清楚。

## 简单说说

**PixieCoreX** 是个在 Android 上检查 Wi‑Fi 安全的工具。插个 **USB OTG** 网卡就能用，不用 root；手机已经 root 的话，还可以选**手机自带的 Wi‑Fi**：

1. 扫描 — 看看周围有哪些热点，挑一个目标。
2. 抓包 — 抓一个 WPA 四次握手，或者不用等客户端，直接**收 PMKID**。
3. 转换 — 把抓到的包转成 `hashcat` 格式（`.hc22000`）。
4. 跑包 — 在手机里离线跑：字典、内置列表、SSID 变形或者掩码。
5. 上传 — 把握手或 PMKID 发到 **OnlineHashCrack**（可选，不用密码和 API 密钥）。
6. 检查 — 给网络做三项检查：**PBC WPS**、**找出隐藏 SSID**、**Evil twin**。

界面是 **Java + XML**，射频引擎是 **Python 3.11**（Chaquopy）跑在 **libusb** 上。USB OTG 模式不用 root，也不碰 `wpa_supplicant`；可选的手机 Wi‑Fi 模式需要 root，会去驱动手机的 supplicant。不用第二台设备。

## 功能

| 能做什么 | 细节 |
|---|---|
| 🤝 **抓 WPA 4-way 握手** | 保存 pcap 之前，内置校验器会先把内容看一遍 |
| 🆔 **收 PMKID** | 伪造一次关联，从第一个 EAPOL 里读 PMKID —— 不用等客户端。2.4 GHz 的 WPA2-PSK。还会在 `.hc22000` 旁边存一个 `.pcap`（beacon + M1） |
| ☁️ **上传到 OnlineHashCrack** *(可选)* | 在 Settings 填免费账号邮箱，确认一下，抓到的包就发到 onlinehashcrack.com；结果在面板里看。不用密码和 API 密钥 |
| 📱 **用 root 跑手机自带 Wi‑Fi** *(可选)* | 启动时选一次（手机 Wi‑Fi 或只用 USB OTG，Settings 里能改）：受管扫描、PBC WPS 和 PixieDust 都走手机 Wi‑Fi。没 root 的手机不受影响 |
| ⚡ **PixieDust 引擎** | 用内置原生 **pixiewps**（`libpixie_crack.so`）恢复 WPS PIN，带 forward-Ralink 兜底，不在线猜 PIN |
| 🔑 **离线 WPA 跑包** | 在手机上拿 `.hc22000` 对着字典跑：GitHub 字典、内置列表、SSID 变形或者掩码（最多 10,000,000 个候选） |
| ⚡ **WPA Cracker 按钮** | 抓包成功后，琥珀色按钮就在 **Upload to OnlineHashCrack** 下面，点开就是已经载入文件的跑包器 |
| 🔁 **抓包转换** | 离线把 `.pcap`、`.pcapng`、`.cap` 转成 `hashcat -m 22000`；格式靠字节自动认 |
| 🧰 **哈希管理** | 合并 `.hc22000`、去重、看网络、导出整套或 CSV |
| 🚀 **速度测试** | 不碰射频，测这台手机每秒能跑多少次 PBKDF2 |
| 📶 **PBC WPS 检查** | 你先按路由器上的 WPS 键，然后跑一次 push-button 会话；PSK 会显示在卡片上，能一键 Copy |
| 🕵️ **找出隐藏 SSID** | 有限次 probe，把隐藏网络的名字问回来 |
| 👥 **Evil twin 检查** | 把上次扫描里同名的 AP 全对比一遍，标出更弱的克隆或者别的厂商 —— 什么都不发 |
| 🛰️ **Rogue AP 检查** | 对整个上次扫描做同样的对比，在 Tools 里，只读报告 |
| 🟢 **已知路由器** | 800 多台 WPS 薄弱路由器的离线库（Ralink / Realtek / Broadcom） |
| 📡 **实时客户端表** | 扫描和抓包时显示 MAC 地址和信号强度 |
| 📶 **按信号排序** | 最强的排最前，知道的话还带厂商和型号，缓存在手机上 |
| 📁 **握手存哪** | 存在 `Download/Handshake`（不是 `Android/data`），Settings 里能改 |
| 📊 **结果和私有历史** | 两个标签页 **Handshake** / **PixieDust**，东西都只留在手机上 |
| ❌ **失败就说实话 + Copy log** | 每次失败都有红叉和真正的原因；**Copy log** 复制一段打码诊断（设备、网卡、阶段、日志；PIN/PSK 已隐藏） |
| 🔄 **App 内更新** | 看 GitHub 上的 changelog；在 App 里带进度条和通知下载；校验 SHA-256 + 证书；点一下由内置安装器装好 |
| ❤️ **支持项目** | 扫描页的心形按钮、Settings 里的 Support 卡片、第一次成功后的一次性链接，BTC / ETH / LTC / SOL / TRX / USDT（TRC20）地址一键复制 —— 没有付费功能 |
| 🌍 **12 种语言** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **系统字体** | Roboto（Android 自带字体）；只有浅色主题 |

## 工具和 Wi‑Fi 检查

**Tools 页**（不用网卡）：带字典的 WPA Cracker、抓包转换器、哈希管理、速度测试、Rogue AP 检查、Settings，还有 GitHub 项目链接。

**Wi‑Fi 检查**（打开一个网络时）：

| 检查 | 干什么 | 限制 |
|---|---|---|
| **PBC WPS** | 一次 WPS push-button 会话，路由器会把 PSK 给出来。先按 WPS 键 | 试一次就停 |
| **找出隐藏 SSID** | 有限次 probe，对着回应找名字 | 次数有限，不刷屏 |
| **Evil twin** | 对比上次扫描里同名的 AP；更弱的克隆或别的厂商会被标出来 | 只读 |

用 USB 网卡时，**PBC WPS** 是唯一的 WPS 路子。手机已 root 的话，**手机 Wi‑Fi** 模式会多出 **PixieDust**（OneShot 那套）：通过手机 supplicant 交换两次 WPS，然后 PIN 用 pixiewps 引擎离线恢复 —— 不在线猜 PIN，也不刷 deauth。手机 Wi‑Fi 出来的行能用 **PBC WPS** 和 **PixieDust**；抓包、PMKID 和隐藏 SSID 还是得插 USB 网卡。

## 技术架构

| 层 | 用什么 |
|---|---|
| 界面 | Java + XML，12 种语言 |
| 引擎 | Python 3.11（Chaquopy）+ libusb 1.0.30 |
| 原生 | `libwpa.so` / `libwpa_ce.so`（PBKDF2 / WPA）、`libpixie_crack.so`（pixiewps）、各芯片驱动 |
| Root（可选） | 手机 Wi‑Fi：`su` + `wpa_supplicant` / `wpa_cli` + 内置 `tcpdump` 给 PixieDust 用 |
| ABI | `arm64-v8a`、`armeabi-v7a` *（没有 x86，也不支持模拟器）* |
| 签名 | Release，v2 — 证书 SHA-256 `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| 更新 | 启动时读 `docs/update.json`（离线就安静待着）→ App 内带进度条和通知下载 → 校验 SHA-256 + 证书 → 内置安装器 |

## Android 支持

| 项目 | 值 |
|---|---|
| `minSdk` | 21 — Android 5.0（Lollipop） |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABI | `arm64-v8a`、`armeabi-v7a` |
| 语言 | 12 |
| 主题 | 只有浅色 |
| Root | 可选 —— 只有手机 Wi‑Fi 模式要；USB OTG 不用 root |
| 网络权限 | 只用来检查/下载更新、下字典和可选的 OnlineHashCrack 上传 |

Android 5.0 以上、支持 USB OTG 就能跑（特别费电的网卡可能得配个带电源的 Hub）；已 root 的手机可以选用自带 Wi‑Fi。

## 安全和隐私

- **USB OTG 不用 root** —— 不碰 `wpa_supplicant`，也不用第二台设备。只有你选了手机 Wi‑Fi 模式才会要 root。
- **PBC WPS 只试一次** —— 不重试，不在线猜 PIN，也没有 PIN 列表。
- **手机 Wi‑Fi 上的 PixieDust（root，可选）** —— 通过手机 supplicant 交换两次 WPS，离线恢复 PIN 再读出 PSK。只有你选了手机 Wi‑Fi 模式、点了同意才会跑。不碰 WEP。
- **找出隐藏 SSID** —— 有限次 probe，跑完就停并报告。
- **Evil twin** 和 **Rogue AP** —— 只读上次扫描，什么都不发。
- **抓包时可选 deauth** —— 有次数限制、只针对目标，绝不刷屏。只在你有授权的网络上用。
- **收 PMKID** —— 伪造一次关联，读回应；不对客户端发 deauth。
- **数据都在手机上**：握手、PIN 和密码留在 App 的私有存储里，清掉历史就没了。**不会自己上传任何东西。** 唯一往外走的是你亲自确认的可选 OnlineHashCrack 上传（把选中的抓包文件用你填的邮箱发到 onlinehashcrack.com）；**Copy log** 只复制打了码的诊断（PIN/PSK 都隐藏）。
- **联网的地方**：检查/下载更新、字典目录和下载、可选的 OnlineHashCrack 上传。

## 怎么用

### 1. 抓 WPA 4-way 握手
App 调到目标网络，等客户端握手（M1–M4）。要是没客户端自己重连，就朝这个 BSSID 上见过的客户端发**有限、点对点**的 deauth（最多 3 个客户端 × 3 轮，总共最多 4 次）。只有校验器找到能跑的配对，才会保存 pcap。

### 2. 收 PMKID
伪造一次关联，从第一个 EAPOL 里读 PMKID。AP 不给就直说，不编。2.4 GHz 的 WPA2-PSK。`.hc22000` 和 `.pcap`（beacon + M1）一起存。

### 3. PBC WPS 检查
按路由器上的 WPS 键，App 打开网卡，跑**一次会话**。成了 = 带 Copy 的 PSK 卡片；没成 = 红叉加原因，不会一直重试。

### 4. 找出隐藏 SSID
对着隐藏 BSSID 做有限次 probe，再比对回应；结果要么是名字，要么是 probe 次数和原因。

### 5. Evil twin 检查
把上次扫描里同名的 AP 归到一起；更弱的克隆或者 OUI 不一样的会被标出来。只读。

### 6. 上传到 OnlineHashCrack（可选）
1. 在 **Settings → OnlineHashCrack** 填免费账号的邮箱（密码和 API 密钥都不保存）。
2. 抓到握手或 PMKID 后，点 **Upload to OnlineHashCrack** 并确认。
3. 文件（`.pcap`、`.cap` 或 `.pcapng`，最大 100 MB）传到 onlinehashcrack.com；结果卡片会显示多少哈希被接收、之前已提交或被拒绝。
4. 任务和状态在 OnlineHashCrack 面板里，通知会发到账号邮箱。

### 7. 用 root 跑手机自带 Wi‑Fi（可选）
已 root 的手机第一次打开会问 **Use the phone's own Wi-Fi (root)** 还是 **USB OTG only**（带"Don't ask again"）；在 **Settings → Phone Wi-Fi (root)** 里能改。

- 扫描 — Android 的 `wpa_supplicant` 做受管扫描（结果带 WPS 标记），不用 OTG 网卡。
- **PBC WPS** — 通过手机 supplicant 做一次 push-button 交换。
- **PixieDust** — OneShot 那套：起一个自己的 supplicant（`-dd -K`），加上内置 `tcpdump` 抓 M1–M3，pixiewps 引擎离线恢复 PIN，然后再用真 PIN 交换一次读出 Network Key。系统 supplicant 先停掉，之后再拉起来。
- 抓包、PMKID 和隐藏 SSID 还是得插 USB；没 root 的手机根本看不到 root 提示。

## 支持的硬件

**频段**那一列说明网卡是能上 5/6 GHz，还是只有 2.4 GHz。

| 系列 | 芯片 | 网卡 / 型号 | 频段 |
|---|---|---|---|
| Ralink | RT5370 | — | 只有 2.4 GHz |
| Ralink | RT5372 | — | 2.4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2.4 / 5 GHz |
| Ralink | RT3070 | high power | 只有 2.4 GHz |
| Ralink | RT2570 | legacy | 只有 2.4 GHz |
| MediaTek | MT7601U | (Ralink id) | 只有 2.4 GHz |
| MediaTek | MT7610U | AC600 | 2.4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2.4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2.4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2.4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | 只有 2.4 GHz |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | 只有 2.4 GHz |
| Realtek | RTL8188FTV | — | 只有 2.4 GHz |
| Realtek | RTL8192EU | DWA-131 rev. E | 只有 2.4 GHz |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *（实验性）* | AWUS036NHR, EW-7811Un, WNA1000M | 只有 2.4 GHz |
| Realtek | RTL8812AU | AWUS036ACH | 2.4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2.4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2.4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2.4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2.4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2.4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | 只有 2.4 GHz |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | 只有 2.4 GHz |
| TP-Link | Archer T2U Plus | — | 2.4 / 5 GHz |

只支持 ARM —— `arm64-v8a` 和 `armeabi-v7a`。

## 截图 (1.1.2)

这些截图在运行 **1.1.2** 的真机上拍摄 — 展示 Tools 界面、Wi‑Fi 审计、离线破解器、OnlineHashCrack 上传、手机 Wi‑Fi (Root) 和应用内更新。

| 网络详情 | 捕获界面 | 结果 | 扫描界面 |
|---|---|---|---|
| ![网络详情](docs/screenshots/screen1.jpg) | ![捕获界面](docs/screenshots/screen2.jpg) | ![结果](docs/screenshots/screen3.jpg) | ![扫描界面](docs/screenshots/screen4.jpg) |

| Tools 界面 | WPA Cracker |
|---|---|
| ![Tools 界面](docs/screenshots/screen5.jpg) | ![WPA Cracker](docs/screenshots/IMG_20261204_225415.jpg) |

- **网络详情** — 用于抓取握手和 PixieDust 攻击的操作卡片，显示网络的安全类型、信道和 WPS 信息。
- **捕获界面** — 五阶段捕获界面，以及显示已保存文件路径的“Handshake saved”对话框。
- **结果** — 恢复的 PIN 与 PSK 摘要，带复制按钮和“New scan”。
- **扫描界面** — 网络列表，显示信号、WPS 标记、客户端数量以及 Adapter/Scan 按钮。
- **Tools 界面** — WPA Cracker、捕获转换器、哈希管理器、破解测试、Rogue AP 检查、设置、GitHub 链接。
- **WPA Cracker** — 离线字典破解：选择哈希和字典、实时进度、速度与剩余时间。

## 界面和更新

- **Scan** — 周围的热点，信号强的排前面，带厂商和型号；标题栏有心形按钮和 Telegram。
- **网络** — 卡片上有 BSSID、信道、加密、WPS 版本、客户端数量，下面是 **Wi‑Fi audit**、**Capture WPA handshake**、**PMKID**。
- **Capture** — 五个阶段，用大白话讲清楚，就一个 Start/Stop 按钮。
- **成功/失败** — 给出路径和 Open/Copy，或者红叉、原因和 **Copy log**。
- **Tools** — WPA Cracker、Capture converter、Hash manager、Test crack、Rogue AP check、Settings、项目链接。
- **Settings** — 握手存哪、扫描时长、OnlineHashCrack 邮箱、更新、语言、网卡驱动、手机 Wi‑Fi（root）模式、Support 卡片、"显示所有网络"。
- **历史** — **Handshake** / **PixieDust** 两个标签；Clear 只清你正在看的那个。
- **Support** — 心形按钮、Settings 里的卡片、第一次成功后的一次性链接。

**更新：**
1. 启动时如果有网，App 会读 GitHub 上的 `docs/update.json`（离线就安静待着）。
2. 有新版本 → 弹个不打扰人的通知 + 对话框：**What's new / Later / Download**。
3. **Download** 在 App 里下 APK（前台服务 + 进度条 + 通知 —— 不用 `DownloadManager`），下完校验 SHA-256 + 签名证书；有一点不对就删文件、拦下安装。
4. "可以安装了"的通知会打开内置安装器，它再校验一遍，你点 Install 就交给系统安装器。
5. **Later** 把这个版本藏到下一个版本出来；**What's new** 更新后能离线看内置 changelog，也能在 **About → Release notes** 里看。

## 实话实说的限制

- 列表里的型号只是**线索**，不是保证 —— 芯片和固件各不相同，App 没试过就不会说有漏洞。
- **不在线猜 PIN** —— PIN 列表和在线猜 PIN 在 1.1.x 里已经删了。用 USB 时，PBC WPS 是唯一的路。已 root 的手机，手机 Wi‑Fi 模式会多出 PixieDust：交换两次 WPS，然后 PIN 用 pixiewps 离线恢复。
- **不绕过锁定** —— PBC 只试一次，然后停下报告。
- **PMKID** 需要 2.4 GHz 上真的会把 PMKID 交出来的 WPA2-PSK 网络。
- **掩码跑包**最多 10,000,000 个候选；手机比显卡慢。
- **大多数便宜网卡只有 2.4 GHz** —— 5/6 GHz 得用上面表里的网卡；不支持的信道会直接拒绝，不会假装能跑。
- **USB OTG 不用 root** —— USB 这条路走网卡和内置驱动。只有你在已 root 的设备上开了手机 Wi‑Fi 模式，才会用到 root 和手机的 `wpa_supplicant`；不是所有内置射频都支持 monitor 模式，PixieDust 也需要一个带 WPS 支持编译的 supplicant。
- **这里不声称在真机上测过** —— 自己编，拿自己的手机、网卡和网络试。

## 常见问题

<details>
<summary><strong>这合法吗？</strong></summary>
检查自己的网络，或者有书面许可的网络，就是这 App 的用途。动别人的网络，在大多数国家都是违法的。
</details>

<details>
<summary><strong>APK 怎么这么大？</strong></summary>
里面塞了 Python 3.11（Chaquopy）、libusb、引擎、固件、原生 pixiewps 和 root 工具（`tcpdump`），安装时会解压出来。
</details>

<details>
<summary><strong>要联网吗？</strong></summary>
不用 —— 扫描、抓包、PMKID、检查和跑包都能离线。只有检查/下载更新、字典和可选的 OnlineHashCrack 上传会联网。
</details>

<details>
<summary><strong>我的密码会被传走吗？</strong></summary>
不会。握手、PIN 和密码都留在手机上 App 的私有存储里。不会自己上传；唯一的上传是你亲自确认的可选 OnlineHashCrack 上传（发的是选中的抓包文件，不是你的 PIN 或密码）。
</details>

<details>
<summary><strong>能跑别的工具抓的包吗？</strong></summary>
能。直接在跑包器里打开 `.hc22000`，或者导入 `.pcap` / `.pcapng` / `.cap`，让转换器先准备好。
</details>

## 支持项目

PixieCoreX 是免费、独立的项目。觉得有用的话，多少都是心意 —— 从钱包里复制一个地址：

| 币种 | 地址 |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

地址只是给你参考 —— PixieCoreX 从来不收钱解锁功能。联系：[t.me/PixieDustapp](https://t.me/PixieDustapp)

## 代码和许可

完整源码、构建说明、发行说明和签名 APK：**https://github.com/mohadexter/PixieCoreX**

GPL-2.0 —— 界面 Java/XML，引擎 Python，射频 libusb。USB OTG 不用 root；root 是可选的，只在手机 Wi‑Fi 模式下用。看 [LICENSE](LICENSE) 和 [NOTICE](NOTICE)。
