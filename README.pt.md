<p align="center">
  <a href="README.md">English</a> •
  <a href="README.ar.md">العربية</a> •
  <a href="README.de.md">Deutsch</a> •
  <a href="README.es.md">Español</a> •
  <a href="README.fr.md">Français</a> •
  <a href="README.id.md">Bahasa Indonesia</a> •
  <a href="README.it.md">Italiano</a> •
  <a href="README.ja.md">日本語</a> •
  <b>Português</b> •
  <a href="README.ru.md">Русский</a> •
  <a href="README.tr.md">Türkçe</a> •
  <a href="README.zh-CN.md">简体中文</a>
</p>

# PixieCoreX — Auditoria de segurança Wi‑Fi e captura de handshakes no Android

<p align="center">
  <a href="https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2">
    <img src="https://img.shields.io/badge/Release-1.1.2-blue" alt="Release 1.1.2">
  </a>
  <img src="https://img.shields.io/badge/Platform-Android-green?logo=android" alt="Android">
  <img src="https://img.shields.io/badge/License-GPL--2.0-blue" alt="GPL-2.0">
</p>

<p align="center">
  <a href="ARTICLE.md">📄 Artigo técnico (EN)</a> •
  <a href="README-BUILD.md">🔧 Guia de compilação (AR)</a> •
  <a href="https://t.me/PixieDustapp">💬 Telegram</a>
</p>

**Escaneie, capture, quebre e audite Wi‑Fi a partir de um celular Android via USB OTG — sem root, com um modo opcional de Wi‑Fi do celular em aparelhos com root.**

## Baixar o APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Arquivo: `PixieCoreX-1.1.2.apk` — 33.445.608 bytes
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Pacote: `ma.pixiedust.app` — instala sobre 1.1.1 e mantém configurações e histórico

## Novidades da 1.1.2

**Novo**
- **Envio para o OnlineHashCrack** — envie um handshake ou PMKID capturado direto do app: adicione uma vez o e-mail da sua conta gratuita em Settings, confirme, e o resultado aparece no seu painel do OnlineHashCrack. Sem senha nem chave de API.
- **Wi‑Fi do celular com root** *(opcional)* — um celular com root pode usar o próprio Wi‑Fi: escolha uma vez na abertura Wi‑Fi do celular (root) ou apenas USB OTG, com Wi‑Fi ligado automaticamente se preciso. Pode mudar em Settings. Celulares sem root não são afetados.
- **Atualizações dentro do app** — o download acontece no PixieCoreX com barra de progresso e notificação, depois verificação (SHA-256 + certificado de assinatura) e instalação pelo instalador interno — nada fica na fila do app Downloads.
- **Apoie o projeto** — botão de coração ao lado do Telegram na tela de varredura, cartão Support em Settings, link de apoio único após o primeiro resultado bem-sucedido e USDT (TRC20) adicionado aos endereços de doação. Nenhum recurso é bloqueado por pagamento.

**Melhorias**
- **Copy log** — após uma falha, copia um bloco curto de diagnóstico (aparelho, adaptador, etapa, final do log; PIN/PSK ocultos).
- **Botão WPA Cracker** — agora é âmbar e fica logo abaixo de **Upload to OnlineHashCrack** em um handshake ou PMKID capturado.
- **PixieDust mais rápido** — motor pixiewps nativo incluído (`libpixie_crack.so`), com fallback forward-Ralink.
- **Capturas PMKID** — a coleta também salva um `.pcap` ao lado do `.hc22000`.

**Correções**
- **Inicialização de adaptadores USB no Android** — novas tentativas do MT7601U e tratamento do RTL8812AU.
- **Varreduras de canal** — saltos de canal travados não abortam mais a varredura.
- **Sessões WPS** — tratamento e encerramento de sessão mais limpos.
- **Tratamento USB e diagnósticos** — relatórios de falha e recuperação mais claros.

## Descrição curta

**PixieCoreX** é uma bancada Android de auditoria Wi‑Fi. Funciona com um adaptador **USB OTG** sem root e, em um celular com root, pode usar opcionalmente **o Wi‑Fi do próprio celular**:

1. **Escaneie** pontos de acesso próximos e escolha o alvo.
2. **Capture** um handshake WPA de 4 vias ou **colete um PMKID** sem esperar por um cliente.
3. **Converta** uma captura para o formato `hashcat` (`.hc22000`).
4. **Quebre** o arquivo offline no celular com wordlist, lista integrada, variações do SSID ou máscara.
5. **Envie** o handshake ou PMKID para o **OnlineHashCrack** (opcional, sem senha nem chave de API).
6. **Audite** a rede em três verificações: **PBC WPS**, **revelar SSID oculto** e **Evil twin**.

A interface é **Java + XML**; o motor de rádio é **Python 3.11** (Chaquopy) sobre **libusb**. O modo USB OTG não precisa de root nem de `wpa_supplicant`; o modo Wi‑Fi do celular opcional exige root e controla o supplicant do celular. Sem um segundo aparelho.

## Recursos

| Capacidade | Detalhes |
|---|---|
| 🤝 **Captura de handshake WPA 4-way** | Validada pelo validador integrado antes de salvar um pcap |
| 🆔 **Coleta PMKID** | Uma associação forjada e leitura do PMKID no primeiro EAPOL — sem esperar cliente. WPA2-PSK em 2,4 GHz. Também salva um `.pcap` (beacon + M1) ao lado do `.hc22000` |
| ☁️ **Envio ao OnlineHashCrack** *(opcional)* | Adicione o e-mail da conta gratuita em Settings, confirme, e a captura vai para onlinehashcrack.com; resultado no seu painel. Sem senha nem chave de API |
| 📱 **Wi‑Fi do celular com root** *(opcional)* | Escolha única na abertura (Wi‑Fi do celular ou só USB OTG, alterável em Settings): varredura gerenciada, PBC WPS e PixieDust pelo Wi‑Fi do celular. Celulares sem root não são afetados |
| ⚡ **Motor PixieDust** | Recuperação de PIN WPS com o motor **pixiewps** nativo incluído (`libpixie_crack.so`), fallback forward-Ralink, sem ataque PIN online |
| 🔑 **Cracker WPA offline** | Um `.hc22000` contra uma wordlist no aparelho: listas do GitHub, lista integrada, variações do SSID ou máscara (até 10.000.000 candidatos) |
| ⚡ **Botão WPA Cracker** | Após uma captura bem-sucedida, botão âmbar logo abaixo de **Upload to OnlineHashCrack** que abre o cracker com o arquivo carregado |
| 🔁 **Conversor de capturas** | `.pcap`, `.pcapng` ou `.cap` para `hashcat -m 22000` offline; formato detectado pelos bytes |
| 🧰 **Gerenciador de hash** | Junta `.hc22000`, remove duplicados, inspeciona redes, exporta o conjunto ou um CSV |
| 🚀 **Teste de velocidade** | Mede tentativas PBKDF2/s neste celular sem tocar no rádio |
| 📶 **Auditoria PBC WPS** | Uma sessão push-button após pressionar o botão WPS do roteador; o PSK aparece com Copy |
| 🕵️ **Revelar SSID oculto** | Campanha de probes limitada que recupera o nome da rede oculta |
| 👥 **Verificação Evil twin** | Compara todos os APs com o mesmo nome na última varredura e marca um clone mais fraco ou de outro fabricante — sem transmitir nada |
| 🛰️ **Verificação Rogue AP** | A mesma comparação em toda a última varredura, em Tools, relatório somente leitura |
| 🟢 **Roteadores conhecidos** | Base offline de mais de 800 roteadores fracos em WPS (Ralink / Realtek / Broadcom) |
| 📡 **Tabela de clientes ao vivo** | Acompanha endereços MAC e potência do sinal durante varredura/captura |
| 📶 **Lista ordenada por sinal** | Mais fortes primeiro, com fabricante e modelo quando conhecidos, em cache |
| 📁 **Armazenamento de handshakes** | Em `Download/Handshake` (não `Android/data`), configurável em Settings |
| 📊 **Resultados e histórico privado** | Duas abas **Handshake** / **PixieDust**, apenas locais |
| ❌ **Falhas honestas + Copy log** | Cada falha mostra um X vermelho e o motivo real; **Copy log** copia um diagnóstico curto (aparelho, adaptador, etapa, log; PIN/PSK ocultos) |
| 🔄 **Atualizações integradas** | Verificação do changelog no GitHub; download interno com barra e notificação; verificação SHA-256 + certificado; instalação com um toque pelo instalador interno |
| ❤️ **Apoie o projeto** | Botão de coração no cabeçalho da varredura, cartão Support em Settings, link de apoio único após o primeiro sucesso, endereços BTC / ETH / LTC / SOL / TRX / USDT (TRC20) com cópia em um toque — nenhum recurso pago |
| 🌍 **12 idiomas** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Fonte do sistema** | Roboto (fonte do Android); apenas tema claro |

## Ferramentas e auditoria Wi‑Fi

**Tela Tools** (sem adaptador): WPA Cracker por wordlist, conversor de capturas, gerenciador de hash, teste de velocidade, verificação Rogue AP, Settings e link do projeto no GitHub.

**Auditoria Wi‑Fi** ao abrir uma rede:

| Verificação | O que faz | Limite |
|---|---|---|
| **PBC WPS** | Uma sessão WPS push-button; o roteador devolve o PSK. Pressione o botão WPS primeiro | Uma tentativa e para |
| **Revelar SSID oculto** | Campanha de probes limitada e comparação de respostas para recuperar o nome | Número limitado; sem flood |
| **Evil twin** | Compara todos os APs com o mesmo nome na última varredura; clone mais fraco ou outro fabricante é marcado | Somente leitura |

Em adaptadores USB, **PBC WPS** é o único caminho WPS. Em celular com root, o modo **Wi‑Fi do celular** adiciona **PixieDust** (estilo OneShot): duas trocas WPS pelo supplicant do celular e depois recuperação offline do PIN com o motor pixiewps — sem ataque PIN online nem flood de deauth. Linhas do Wi‑Fi do celular oferecem **PBC WPS** e **PixieDust**; captura, PMKID e SSID oculto ainda exigem adaptador USB.

## Arquitetura técnica

| Camada | Pilha |
|---|---|
| Interface | Java + XML, 12 idiomas |
| Motor | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Nativo | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), drivers por chipset |
| Root (opcional) | Wi‑Fi do celular: `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` integrado para PixieDust |
| ABIs | `arm64-v8a`, `armeabi-v7a` *(sem x86 nem emulador)* |
| Assinatura | Release, v2 — SHA-256 do certificado `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Atualizações | `docs/update.json` na abertura (silencioso offline) → download interno com barra e notificação → verificação SHA-256 + certificado → instalador interno |

## Suporte Android

| Propriedade | Valor |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABIs | `arm64-v8a`, `armeabi-v7a` |
| Idiomas | 12 |
| Tema | Somente claro |
| Root | Opcional — apenas para o modo Wi‑Fi do celular; USB OTG sem root |
| Permissão de Internet | Apenas para verificar/baixar atualizações, wordlists e o envio opcional ao OnlineHashCrack |

Funciona no Android 5.0 ou superior com USB OTG (adaptadores de alta potência podem precisar de um hub alimentado); um celular com root pode usar opcionalmente o próprio Wi‑Fi.

## Segurança e privacidade

- **USB OTG sem root** — sem `wpa_supplicant` e sem segundo aparelho. Root só é pedido se você escolher o modo Wi‑Fi do celular.
- **PBC WPS: uma única tentativa** — sem novas tentativas, sem ataque PIN online, sem lista de PIN.
- **PixieDust no Wi‑Fi do celular (root, opcional)** — duas trocas WPS pelo supplicant do celular para recuperar o PIN offline e ler o PSK. Só roda após escolher o modo Wi‑Fi do celular e aceitar o diálogo de consentimento. Sem WEP.
- **Revelar SSID oculto** — campanha de probes limitada, depois para e informa.
- **Evil twin** e **Rogue AP** — somente leitura da última varredura; não transmitem.
- **Deauth opcional durante a captura** — limitado e direcionado, nunca um flood. Use apenas em redes autorizadas.
- **Coleta PMKID** — uma associação forjada e leitura da resposta; não faz deauth em clientes.
- **Dados no aparelho**: handshakes, PINs e senhas ficam no armazenamento privado do app; limpar o histórico os apaga. **Nada é enviado automaticamente.** A única saída é o envio opcional ao OnlineHashCrack que você confirma (envia a captura escolhida para onlinehashcrack.com com o e-mail informado); **Copy log** copia apenas diagnósticos ocultos (PIN/PSK).
- **Chamadas de rede**: verificação/download de atualizações, catálogo e download de wordlists e o envio opcional ao OnlineHashCrack.

## Como funciona

### 1. Captura do handshake WPA 4-way
O app sintoniza a rede alvo e escuta um handshake de cliente (M1–M4). Se nenhum cliente reconectar sozinho, rajadas de deauth **limitadas e direcionadas** são enviadas a clientes já vistos naquele BSSID (até 3 clientes × 3 rodadas, 4 rajadas máx.). O pcap só é salvo se o validador encontrar um par quebrável.

### 2. Coleta PMKID
Associação forjada única e leitura do PMKID no primeiro EAPOL. Se o AP não expuser, o resultado é informado com honestidade. WPA2-PSK em 2,4 GHz. O `.hc22000` e o `.pcap` (beacon + M1) são salvos juntos.

### 3. Auditoria PBC WPS
Pressione o botão WPS do roteador, o app abre o adaptador e inicia **uma sessão**. Sucesso = cartão PSK com Copy; falha = X vermelho com o motivo, sem loop de novas tentativas.

### 4. Revelar SSID oculto
Campanha de probes limitada ao BSSID oculto e comparação das respostas; o resultado é o nome ou o número de probes e o motivo.

### 5. Verificação Evil twin
Agrupa todos os APs com o mesmo nome na última varredura; clone mais fraco ou OUI diferente é marcado. Somente leitura.

### 6. Envio ao OnlineHashCrack (opcional)
1. Em **Settings → OnlineHashCrack**, digite o e-mail da sua conta gratuita (nenhuma senha ou chave de API é armazenada).
2. Após um handshake ou PMKID capturado, toque em **Upload to OnlineHashCrack** e confirme.
3. O arquivo (`.pcap`, `.cap` ou `.pcapng`, até 100 MB) é enviado ao onlinehashcrack.com; o resultado mostra hashes aceitos, já enviados ou rejeitados.
4. A tarefa e o status aparecem no seu painel do OnlineHashCrack e a notificação vai para o e-mail da conta.

### 7. Wi‑Fi do celular com root (opcional)
Em um celular com root, a primeira abertura oferece **Use the phone's own Wi-Fi (root)** ou **USB OTG only** (com "Don't ask again"); pode mudar em **Settings → Phone Wi-Fi (root)**.

- **Varredura** — o `wpa_supplicant` do Android faz uma varredura gerenciada (resultados com marca WPS), sem adaptador OTG.
- **PBC WPS** — uma troca push-button pelo supplicant do celular.
- **PixieDust** — estilo OneShot: um supplicant privado (`-dd -K`) e o `tcpdump` integrado capturam M1–M3, o motor pixiewps recupera o PIN offline e depois uma segunda troca com o PIN real lê a Network Key. O supplicant do sistema é parado e reiniciado depois.
- Captura, PMKID e SSID oculto ainda precisam de adaptador USB; celulares sem root nunca veem o pedido de root.

## Hardware compatível

A coluna **Bandas** indica se o adaptador chega a 5/6 GHz ou fica limitado a 2,4 GHz.

| Grupo | Chipset | Adaptador / variante | Bandas |
|---|---|---|---|
| Ralink | RT5370 | — | Apenas 2,4 GHz |
| Ralink | RT5372 | — | 2,4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2,4 / 5 GHz |
| Ralink | RT3070 | high power | Apenas 2,4 GHz |
| Ralink | RT2570 | legacy | Apenas 2,4 GHz |
| MediaTek | MT7601U | (Ralink id) | Apenas 2,4 GHz |
| MediaTek | MT7610U | AC600 | 2,4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2,4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2,4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | Apenas 2,4 GHz |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | Apenas 2,4 GHz |
| Realtek | RTL8188FTV | — | Apenas 2,4 GHz |
| Realtek | RTL8192EU | DWA-131 rev. E | Apenas 2,4 GHz |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(experimental)* | AWUS036NHR, EW-7811Un, WNA1000M | Apenas 2,4 GHz |
| Realtek | RTL8812AU | AWUS036ACH | 2,4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2,4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2,4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2,4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2,4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | Apenas 2,4 GHz |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | Apenas 2,4 GHz |
| TP-Link | Archer T2U Plus | — | 2,4 / 5 GHz |

Somente ARM — `arm64-v8a` e `armeabi-v7a`.

## Interface e atualizações

- **Scan** — pontos de acesso próximos, sinal mais forte primeiro, com fabricante e modelo; botão de coração e Telegram no cabeçalho.
- **Rede** — ficha com BSSID, canal, criptografia, versão WPS, número de clientes, depois **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — cinco etapas com explicação simples e um único botão Start/Stop.
- **Sucesso/falha** — caminho com Open/Copy, ou X vermelho e motivo com **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, link do projeto.
- **Settings** — armazenamento de handshakes, duração da varredura, e-mail do OnlineHashCrack, atualizações, idioma, driver do adaptador, modo Wi‑Fi do celular (root), cartão Support, "mostrar todas as redes".
- **Histórico** — abas **Handshake** / **PixieDust**; Clear apaga só a aba visível.
- **Support** — botão de coração, cartão em Settings, link único após o primeiro sucesso.

**Atualizações:**
1. Na abertura, com conexão, o app lê `docs/update.json` do GitHub (silencioso offline).
2. Versão mais nova → notificação discreta + diálogo: **What's new / Later / Download**.
3. **Download** baixa o APK dentro do app (serviço em primeiro plano + barra de progresso + notificação — sem `DownloadManager`), depois verifica SHA-256 + certificado de assinatura; qualquer diferença apaga o arquivo e bloqueia a instalação.
4. A notificação "pronto para instalar" abre o instalador interno, que reverifica e passa ao instalador do sistema quando você toca em Install.
5. **Later** oculta essa versão até a próxima; **What's new** funciona offline após atualizar a partir do changelog integrado e em **About → Release notes**.

## Limites honestos

- Um modelo da lista é uma **dica**, não uma promessa — chips e firmwares variam, e o app nunca afirma uma vulnerabilidade antes da tentativa.
- **Sem ataque PIN online** — a lista de PIN e o brute force online foram removidos na 1.1.x. Em USB, PBC WPS é o único caminho. Em celular com root, o modo Wi‑Fi do celular adiciona PixieDust: duas trocas WPS e recuperação offline do PIN com pixiewps.
- **Sem burlar lockout** — uma tentativa PBC e depois para e informa.
- **PMKID** exige rede WPA2-PSK em 2,4 GHz que realmente exponha o PMKID.
- **Máscara limitada** a 10.000.000 candidatos; um celular é mais lento que uma GPU.
- **Apenas 2,4 GHz** na maioria dos adaptadores baratos; 5/6 GHz exige os adaptadores acima; canais não suportados são recusados, não simulados.
- **USB OTG sem root** — o caminho USB passa pelo adaptador e pelos drivers integrados. Root e o `wpa_supplicant` do celular só são usados se você ativar o modo Wi‑Fi do celular em um aparelho com root; nem todo rádio interno suporta modo monitor, e o PixieDust exige um supplicant compilado com WPS.
- **Nenhum teste em aparelho real é alegado aqui** — compile e teste no seu celular, adaptador e rede.

## FAQ

<details>
<summary><strong>Isso é legal?</strong></summary>
Auditar a própria rede, ou uma rede para a qual você tem permissão por escrito, é o uso previsto. Atacar uma rede que não é sua é ilegal na maioria dos países.
</details>

<details>
<summary><strong>Por que o APK é tão grande?</strong></summary>
Ele inclui Python 3.11 (Chaquopy), libusb, o motor, firmwares, o pixiewps nativo e as ferramentas root (`tcpdump`), extraídos na instalação.
</details>

<details>
<summary><strong>Precisa de Internet?</strong></summary>
Não — varredura, captura, PMKID, auditoria e cracker funcionam offline. Apenas a verificação/download de atualizações, as wordlists e o envio opcional ao OnlineHashCrack tocam a rede.
</details>

<details>
<summary><strong>Minhas senhas são enviadas?</strong></summary>
Não. Handshakes, PINs e senhas ficam no armazenamento privado do aparelho. Nada é enviado automaticamente; o único envio é o do OnlineHashCrack opcional que você confirma (envia o arquivo de captura escolhido, não seus PINs nem senhas, para onlinehashcrack.com).
</details>

<details>
<summary><strong>Posso quebrar uma captura de outra ferramenta?</strong></summary>
Sim. Abra o `.hc22000` direto no cracker, ou importe um `.pcap` / `.pcapng` / `.cap` e deixe o conversor preparar.
</details>

## Apoie o projeto

O PixieCoreX é gratuito e independente. Se for útil para você, qualquer valor ajuda — copie um endereço da sua carteira:

| Moeda | Endereço |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Endereços apenas informativos — o PixieCoreX nunca pede pagamento para desbloquear um recurso. Contato: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Código e licença

Código-fonte completo, instruções de compilação, notas de versão e APK assinado: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML para a interface, Python para o motor, libusb para o rádio. USB OTG sem root; root opcional apenas para o modo Wi‑Fi do celular. Veja [LICENSE](LICENSE) e [NOTICE](NOTICE).
