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

# PixieCoreX — 在 Android 上审计 Wi‑Fi 安全并捕获握手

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

**通过 USB OTG 在 Android 手机上扫描、捕获、破解和审计 Wi‑Fi —— 无需 root；root 手机还可选启用手机自带 Wi‑Fi 模式。**

## 下载 APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- 文件：`PixieCoreX-1.1.2.apk` — 33,445,608 字节
- SHA-256：`1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- 包名：`ma.pixiedust.app` — 可直接覆盖安装 1.1.1，保留设置和历史记录

## 1.1.2 新功能

**新增**
- **上传到 OnlineHashCrack** — 直接在应用中上传捕获的握手或 PMKID：在 Settings 中填写一次免费账户邮箱并确认，结果会显示在 OnlineHashCrack 控制台。无需密码或 API 密钥。
- **使用 root 的手机 Wi‑Fi** *(可选)* — root 手机可使用自带 Wi‑Fi：首次启动时选择手机 Wi‑Fi（root）或仅 USB OTG，必要时自动打开 Wi‑Fi。可随时在 Settings 修改。未 root 的手机不受影响。
- **应用内更新** — 在 PixieCoreX 内下载，显示进度条和通知，校验（SHA-256 + 签名证书）后由内置安装器安装 —— 不再排队到系统下载应用。
- **支持项目** — 扫描页标题栏 Telegram 旁的心形按钮、Settings 中的 Support 卡片、首次成功后的一次性支持链接，以及捐赠地址中新增 USDT（TRC20）。任何功能都不会被付费锁定。

**改进**
- **Copy log** — 失败后复制简短诊断信息（设备、适配器、阶段、日志尾部；PIN/PSK 已隐藏）。
- **WPA Cracker 按钮** — 现在为琥珀色，位于 **Upload to OnlineHashCrack** 正下方。
- **更快的 PixieDust** — 内置原生 pixiewps 引擎（`libpixie_crack.so`），带 forward-Ralink 回退。
- **PMKID 捕获** — 采集同时在 `.hc22000` 旁保存 `.pcap`。

**修复**
- **Android 上的 USB 适配器初始化** — MT7601U 重试与 RTL8812AU 处理。
- **信道扫描** — 卡住的信道跳转不再中断扫描。
- **WPS 会话** — 更干净的会话处理与清理。
- **USB 处理与诊断** — 更清晰的故障报告与恢复。

## 简介

**PixieCoreX** 是一个 Android Wi‑Fi 安全测试工作台。它通过 **USB OTG** 适配器工作，无需 root；在 root 手机上还可以可选地使用**手机自带 Wi‑Fi**：

1. **扫描**附近接入点并选择目标。
2. **捕获** WPA 四次握手，或无需等待客户端即可**采集 PMKID**。
3. 将捕获**转换**为 `hashcat` 格式（`.hc22000`）。
4. 在手机上离线**破解**：字典、内置列表、SSID 变体或掩码。
5. 将握手或 PMKID **上传**到 **OnlineHashCrack**（可选，无需密码或 API 密钥）。
6. 用三项检查**审计**网络：**PBC WPS**、**揭示隐藏 SSID** 和 **Evil twin**。

界面使用 **Java + XML**；射频引擎为 **Python 3.11**（Chaquopy）加 **libusb**。USB OTG 模式无需 root 和 `wpa_supplicant`；可选的手机 Wi‑Fi 模式需要 root 并驱动手机的 supplicant。无需第二台设备。

## 功能

| 能力 | 说明 |
|---|---|
| 🤝 **WPA 4-way 握手捕获** | 保存 pcap 前由内置验证器校验 |
| 🆔 **PMKID 采集** | 伪造一次关联并从首个 EAPOL 读取 PMKID —— 无需等待客户端。2.4 GHz 上的 WPA2-PSK。还会在 `.hc22000` 旁保存 `.pcap`（beacon + M1） |
| ☁️ **上传 OnlineHashCrack** *(可选)* | 在 Settings 填写免费账户邮箱并确认，捕获文件上传到 onlinehashcrack.com；结果在控制台查看。无需密码或 API 密钥 |
| 📱 **使用 root 的手机 Wi‑Fi** *(可选)* | 启动时一次性选择（手机 Wi‑Fi 或仅 USB OTG，可在 Settings 更改）：受管扫描、PBC WPS 和 PixieDust。未 root 手机不受影响 |
| ⚡ **PixieDust 引擎** | 使用内置原生 **pixiewps**（`libpixie_crack.so`）恢复 WPS PIN，带 forward-Ralink 回退，无在线 PIN 猜测 |
| 🔑 **离线 WPA 破解器** | 在设备上用字典破解 `.hc22000`：GitHub 字典、内置列表、SSID 变体或掩码（最多 10,000,000 个候选） |
| ⚡ **WPA Cracker 按钮** | 成功捕获后，琥珀色按钮位于 **Upload to OnlineHashCrack** 下方，点击即带文件打开破解器 |
| 🔁 **捕获转换器** | `.pcap`、`.pcapng` 或 `.cap` 离线转为 `hashcat -m 22000`；按字节识别格式 |
| 🧰 **哈希管理器** | 合并 `.hc22000`、去重、查看网络、导出集合或 CSV |
| 🚀 **速度测试** | 在手机上测量 PBKDF2 每秒尝试次数，不触碰射频 |
| 📶 **PBC WPS 审计** | 按下路由器 WPS 按钮后执行一次 push-button 会话；PSK 显示在结果卡片并可 Copy |
| 🕵️ **揭示隐藏 SSID** | 有界 probe 探测并恢复隐藏网络名称 |
| 👥 **Evil twin 检查** | 比较上次扫描中同名 AP，标记更弱的克隆或不同厂商 —— 不发送任何帧 |
| 🛰️ **Rogue AP 检查** | 从 Tools 对上次扫描做同样比较，只读报告 |
| 🟢 **已知路由器标记** | 800+ 个 WPS 薄弱路由器离线库（Ralink / Realtek / Broadcom） |
| 📡 **实时客户端表** | 扫描/捕获期间跟踪 MAC 地址和信号强度 |
| 📶 **按信号排序** | 信号最强优先，附带厂商和型号（如已知），本地缓存 |
| 📁 **握手存储** | 保存到 `Download/Handshake`（不是 `Android/data`），可在 Settings 修改 |
| 📊 **结果与私有历史** | 分为 **Handshake** / **PixieDust** 两个标签，仅本地存储 |
| ❌ **诚实失败 + Copy log** | 每次失败显示红叉和真实原因；**Copy log** 复制简短诊断（设备、适配器、阶段、日志；PIN/PSK 已隐藏） |
| 🔄 **应用内更新** | 检查 GitHub changelog；应用内下载带进度条和通知；校验 SHA-256 + 证书；点击后由内置安装器安装 |
| ❤️ **支持项目** | 扫描页心形按钮、Settings 中 Support 卡片、首次成功后一次性支持链接，以及 BTC / ETH / LTC / SOL / TRX / USDT（TRC20）一键复制地址 —— 没有付费功能 |
| 🌍 **12 种语言** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **系统字体** | Roboto（Android 系统字体）；仅浅色主题 |

## 工具与 Wi‑Fi 审计

**Tools 页面**（无需适配器）：字典 WPA Cracker、捕获转换器、哈希管理器、速度测试、Rogue AP 检查、Settings 和 GitHub 项目链接。

**Wi‑Fi 审计**（打开网络时）：

| 检查 | 作用 | 限制 |
|---|---|---|
| **PBC WPS** | 一次 WPS push-button 会话；路由器返回 PSK。先按路由器 WPS 按钮 | 仅一次，随后停止 |
| **揭示隐藏 SSID** | 有界 probe 探测并匹配响应恢复名称 | 次数有界；无泛洪 |
| **Evil twin** | 比较上次扫描中同名 AP；标记较弱克隆或不同厂商 | 只读 |

USB 适配器上 **PBC WPS** 是唯一 WPS 路径。root 手机上**手机 Wi‑Fi** 模式增加 **PixieDust**（OneShot 风格）：通过手机 supplicant 进行两次 WPS 交换，再用 pixiewps 引擎离线恢复 PIN —— 无在线 PIN 猜测、无 deauth 泛洪。来自手机 Wi‑Fi 的行提供 **PBC WPS** 和 **PixieDust**；捕获、PMKID 和隐藏 SSID 仍需 USB 适配器。

## 技术架构

| 层 | 技术 |
|---|---|
| 界面 | Java + XML，12 种语言 |
| 引擎 | Python 3.11（Chaquopy）+ libusb 1.0.30 |
| 原生 | `libwpa.so` / `libwpa_ce.so`（PBKDF2 / WPA）、`libpixie_crack.so`（pixiewps）、各芯片驱动 |
| Root（可选） | 手机 Wi‑Fi：`su` + `wpa_supplicant` / `wpa_cli` + 内置 `tcpdump` 用于 PixieDust |
| ABI | `arm64-v8a`、`armeabi-v7a` *（无 x86、无模拟器）* |
| 签名 | Release，v2 — 证书 SHA-256 `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| 更新 | 启动时读取 `docs/update.json`（离线静默）→ 应用内下载带进度条和通知 → 校验 SHA-256 + 证书 → 内置安装器 |

## Android 支持

| 属性 | 值 |
|---|---|
| `minSdk` | 21 — Android 5.0（Lollipop） |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABI | `arm64-v8a`、`armeabi-v7a` |
| 语言 | 12 |
| 主题 | 仅浅色 |
| Root | 可选 —— 仅手机 Wi‑Fi 模式需要；USB OTG 无需 root |
| 网络权限 | 仅用于检查/下载更新、字典下载和可选的 OnlineHashCrack 上传 |

适用于 Android 5.0 及以上且支持 USB OTG 的手机（高功耗适配器可能需要带电源的集线器）；root 手机可选用自带 Wi‑Fi。

## 安全与隐私

- **USB OTG 无需 root** —— 不用 `wpa_supplicant`，不需要第二台设备。只有选择手机 Wi‑Fi 模式才会请求 root。
- **PBC WPS 仅尝试一次** —— 不自动重试、不在线猜测 PIN、无已知 PIN 列表。
- **手机 Wi‑Fi 上的 PixieDust（root，可选）** —— 通过手机 supplicant 进行两次 WPS 交换以离线恢复 PIN 并读取 PSK。仅在选择手机 Wi‑Fi 模式并同意确认框后运行。不支持 WEP。
- **揭示隐藏 SSID** —— 有界 probe 探测，然后停止并报告。
- **Evil twin** 与 **Rogue AP** —— 只读取上次扫描；不发送任何内容。
- **捕获时的可选 deauth** —— 有界且定向，绝非泛洪。仅用于获授权的网络。
- **PMKID 采集** —— 伪造一次关联并读取响应；不对客户端 deauth。
- **数据留在设备**：握手、PIN 和密码存于应用私有存储；清除历史会删除它们。**不会自动上传任何内容。** 唯一离开设备的方式是你亲自确认的可选 OnlineHashCrack 上传（把所选捕获文件发送到 onlinehashcrack.com，使用你填写的邮箱）；**Copy log** 只复制脱敏诊断（隐藏 PIN/PSK）。
- **网络请求**：检查/下载更新、字典目录和下载、可选的 OnlineHashCrack 上传。

## 工作原理

### 1. WPA 4-way 握手捕获
应用锁定目标网络并监听客户端握手（M1–M4）。若客户端未自行重连，会向该 BSSID 上已观察到的客户端发送**有界、定向**的 deauth 突发（最多 3 个客户端 × 3 轮、最多 4 次突发）。只有验证器找到可破解配对时才会保存 pcap。

### 2. PMKID 采集
伪造一次关联并从首个 EAPOL 读取 PMKID。若 AP 未暴露则如实报告。2.4 GHz WPA2-PSK。`.hc22000` 与 `.pcap`（beacon + M1）一起保存。

### 3. PBC WPS 审计
按下路由器 WPS 按钮，应用打开适配器并开始**一次**会话。成功 = 带 Copy 的 PSK 卡片；失败 = 红叉加原因，无重试循环。

### 4. 揭示隐藏 SSID
对隐藏 BSSID 进行有界 probe 探测并比较响应；结果为名称，或探测次数与原因。

### 5. Evil twin 检查
汇总上次扫描中同名的所有 AP；更弱的克隆或不同 OUI 会被标记。只读。

### 6. 上传 OnlineHashCrack（可选）
1. 在 **Settings → OnlineHashCrack** 填写免费账户邮箱（不保存密码或 API 密钥）。
2. 捕获握手或 PMKID 后，点击 **Upload to OnlineHashCrack** 并确认。
3. 文件（`.pcap`、`.cap` 或 `.pcapng`，最大 100 MB）上传到 onlinehashcrack.com；结果卡片显示已接受、之前已提交和被拒绝的哈希数量。
4. 任务及状态显示在你的 OnlineHashCrack 控制台，通知发送到账户邮箱。

### 7. 使用 root 的手机 Wi‑Fi（可选）
root 手机首次启动时提供 **Use the phone's own Wi-Fi (root)** 或 **USB OTG only**（带“Don't ask again”）；可在 **Settings → Phone Wi‑Fi (root)** 修改。

- **扫描** —— Android 的 `wpa_supplicant` 执行受管扫描（结果带 WPS 标志），无需 OTG 适配器。
- **PBC WPS** —— 通过手机 supplicant 进行一次 push-button 交换。
- **PixieDust** —— OneShot 风格：私有 supplicant（`-dd -K`）和内置 `tcpdump` 捕获 M1–M3，内置 pixiewps 引擎离线恢复 PIN，然后用真实 PIN 进行第二次交换读取 Network Key。交换期间停止系统 supplicant，结束后重启。
- 捕获、PMKID 和隐藏 SSID 仍需 USB 适配器；未 root 手机永远不会看到 root 提示。

## 支持的硬件

**频段**列说明适配器是支持 5/6 GHz 还是仅 2.4 GHz。

| 系列 | 芯片 | 适配器 / 型号 | 频段 |
|---|---|---|---|
| Ralink | RT5370 | — | 仅 2.4 GHz |
| Ralink | RT5372 | — | 2.4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2.4 / 5 GHz |
| Ralink | RT3070 | high power | 仅 2.4 GHz |
| Ralink | RT2570 | legacy | 仅 2.4 GHz |
| MediaTek | MT7601U | (Ralink id) | 仅 2.4 GHz |
| MediaTek | MT7610U | AC600 | 2.4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2.4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2.4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2.4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | 仅 2.4 GHz |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | 仅 2.4 GHz |
| Realtek | RTL8188FTV | — | 仅 2.4 GHz |
| Realtek | RTL8192EU | DWA-131 rev. E | 仅 2.4 GHz |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *（实验性）* | AWUS036NHR, EW-7811Un, WNA1000M | 仅 2.4 GHz |
| Realtek | RTL8812AU | AWUS036ACH | 2.4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2.4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2.4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2.4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2.4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2.4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | 仅 2.4 GHz |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | 仅 2.4 GHz |
| TP-Link | Archer T2U Plus | — | 2.4 / 5 GHz |

仅支持 ARM —— `arm64-v8a` 和 `armeabi-v7a`。

## 界面与更新

- **Scan** —— 附近接入点，信号最强优先，含厂商和型号；标题栏有心形按钮和 Telegram。
- **网络** —— 卡片显示 BSSID、信道、加密、WPS 版本、客户端数，然后是 **Wi‑Fi audit**、**Capture WPA handshake**、**PMKID**。
- **Capture** —— 五个阶段、通俗说明和一个 Start/Stop 按钮。
- **成功/失败** —— 显示路径与 Open/Copy，或红叉、原因和 **Copy log**。
- **Tools** —— WPA Cracker、Capture converter、Hash manager、Test crack、Rogue AP check、Settings、项目链接。
- **Settings** —— 握手存储、扫描时长、OnlineHashCrack 邮箱、更新、语言、适配器驱动、手机 Wi‑Fi（root）模式、Support 卡片、显示所有网络。
- **历史** —— **Handshake** / **PixieDust** 两个标签；Clear 只清除当前标签。
- **Support** —— 心形按钮、Settings 卡片、首次成功后的一次性链接。

**更新流程：**
1. 启动且联网时从 GitHub 读取 `docs/update.json`（离线静默）。
2. 有更新 → 低优先级通知 + 对话框：**What's new / Later / Download**。
3. **Download** 在应用内下载 APK（前台服务 + 进度条 + 进度通知 —— 不使用 `DownloadManager`），随后校验 SHA-256 + 签名证书；任何不匹配都会删除文件并阻止安装。
4. “可安装”通知打开内置安装器，重新校验后在你点击 Install 时交给系统安装器。
5. **Later** 隐藏该版本直到有更新版本；**What's new** 更新后可离线查看内置 changelog，也可在 **About → Release notes** 查看。

## 诚实的限制

- 列表中的型号是**提示**而非保证 —— 芯片和固件版本各异，应用不会在尝试前宣称存在漏洞。
- **无在线 PIN 攻击** —— 1.1.x 已移除已知 PIN 列表和在线 PIN 猜测。USB 上只有 PBC WPS。root 手机的手机 Wi‑Fi 模式增加 PixieDust：两次 WPS 交换后用 pixiewps 离线恢复 PIN。
- **无法绕过锁定** —— 一次 PBC 尝试后停止并报告。
- **PMKID** 需要 2.4 GHz 上真正暴露 PMKID 的 WPA2-PSK 网络。
- **掩码破解上限** 10,000,000 个候选；手机比 GPU 慢。
- **大多数廉价适配器仅 2.4 GHz** —— 5/6 GHz 需要上表所列适配器；不支持的信道会直接拒绝，不会伪造。
- **USB OTG 无需 root** —— USB 路径走适配器和内置驱动。只有 root 手机上启用手机 Wi‑Fi 模式时才使用 root 和手机的 `wpa_supplicant`；并非所有内置射频都支持 monitor mode，PixieDust 需要带 WPS 支持的 supplicant。
- **本文不声称已在真机测试** —— 请自行在自己的手机、适配器和网络上编译测试。

## 常见问题

<details>
<summary><strong>这合法吗？</strong></summary>
审计自己的网络，或获得书面许可的网络，是预期用途。攻击不属于你的网络在大多数国家都是违法的。
</details>

<details>
<summary><strong>为什么 APK 这么大？</strong></summary>
它内置 Python 3.11（Chaquopy）、libusb、引擎、固件、原生 pixiewps 和 root 工具（`tcpdump`），安装时解压。
</details>

<details>
<summary><strong>需要联网吗？</strong></summary>
不需要 —— 扫描、捕获、PMKID、审计和破解器都可离线工作。只有更新检查/下载、字典下载和可选的 OnlineHashCrack 上传会联网。
</details>

<details>
<summary><strong>会上传我的密码吗？</strong></summary>
不会。握手、PIN 和密码保存在设备应用私有存储中。不会自动上传任何内容；唯一的上传是你亲自确认的可选 OnlineHashCrack 上传（把所选捕获文件发送到 onlinehashcrack.com，不包含 PIN 或密码）。
</details>

<details>
<summary><strong>可以破解其他工具的捕获吗？</strong></summary>
可以。直接在破解器中打开 `.hc22000`，或导入 `.pcap` / `.pcapng` / `.cap` 让转换器准备。
</details>

## 支持项目

PixieCoreX 免费且独立。如果对你有帮助，任何金额都有意义 —— 从钱包复制地址：

| 币种 | 地址 |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

地址仅供参考 —— PixieCoreX 从不要求付费解锁功能。联系：[t.me/PixieDustapp](https://t.me/PixieDustapp)

## 代码与许可证

完整源码、构建说明、发行说明和已签名 APK：**https://github.com/mohadexter/PixieCoreX**

GPL-2.0 —— Java/XML 界面，Python 引擎，libusb 射频。USB OTG 无需 root；root 仅可选用于手机 Wi‑Fi 模式。见 [LICENSE](LICENSE) 和 [NOTICE](NOTICE)。
