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

# PixieCoreX — Checar a segurança do Wi‑Fi e capturar handshakes direto do Android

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

## Baixar o APK 📥

**[PixieCoreX 1.1.2 — releases/tag/v1.1.2](https://github.com/mohadexter/PixieCoreX/releases/tag/v1.1.2)**

- Arquivo: `PixieCoreX-1.1.2.apk` — 33.445.608 bytes
- SHA-256: `1ad7aaee3123236189963f419b27bb75d0d9322693981eb3ac8db1343dca69fb`
- Pacote: `ma.pixiedust.app` — instala por cima da 1.1.1 e mantém as configurações e o histórico

## Novidades da 1.1.2

**Novo**
- **Envio pro OnlineHashCrack** — manda um handshake ou PMKID capturado direto do app: coloca uma vez o e-mail da sua conta grátis em Settings, confirma, e o resultado aparece no seu painel do OnlineHashCrack. Sem senha e sem chave de API.
- **Wi‑Fi do celular com root** *(opcional)* — um celular com root pode usar o Wi‑Fi dele mesmo: na primeira vez você escolhe Wi‑Fi do celular (root) ou só USB OTG, e o Wi‑Fi liga sozinho se precisar. Dá pra mudar em Settings quando quiser. Celulares sem root nem sentem diferença.
- **Atualizações dentro do app** — o download roda dentro do PixieCoreX com barra de progresso e notificação, depois vem a checagem (SHA-256 + certificado de assinatura) e a instalação pelo instalador interno — nada vai parar na fila do app de Downloads do sistema.
- **Apoie o projeto** — botão de coração do lado do Telegram na tela de scan, cartão Support em Settings, link de apoio só uma vez depois do primeiro sucesso e USDT (TRC20) novo nos endereços de doação. Nenhum recurso fica trancado atrás de pagamento.

**Melhorias**
- **Copy log** — se der ruim, copia um bloco curto de diagnóstico (aparelho, adaptador, etapa, final do log; PIN/PSK escondidos) pra você colar no chat do suporte.
- **Botão WPA Cracker** — agora é âmbar e fica logo abaixo de **Upload to OnlineHashCrack** quando você captura um handshake ou PMKID.
- **PixieDust mais rápido** — motor pixiewps nativo que vem junto (`libpixie_crack.so`), com fallback forward-Ralink.
- **Capturas de PMKID** — a coleta também salva um `.pcap` do lado do `.hc22000`.

**Correções**
- **Adaptador USB subindo no Android** — o MT7601U agora tenta várias vezes e o RTL8812AU é tratado melhor.
- **Scan de canais** — uma troca de canal que trava não derruba mais o scan.
- **Sessões WPS** — tratamento e encerramento de sessão mais limpos.
- **USB e diagnóstico** — relatórios de erro e recuperação mais claros.

## Descrição curta

**PixieCoreX** é uma ferramenta Android pra checar a segurança do Wi‑Fi. Funciona com um adaptador **USB OTG** sem root e, num celular com root, pode usar também **o Wi‑Fi do próprio celular**:

1. Escaneia os pontos de acesso por perto e escolhe o alvo.
2. Captura um handshake WPA de 4 vias ou **coleta um PMKID** sem esperar cliente.
3. Converte a captura pro formato do `hashcat` (`.hc22000`).
4. Quebra o arquivo offline no celular: wordlist, lista integrada, variações do SSID ou máscara.
5. **Envia** o handshake ou o PMKID pro **OnlineHashCrack** (opcional, sem senha nem chave de API).
6. Audita a rede com três checagens: **PBC WPS**, **revelar SSID oculto** e **Evil twin**.

A interface é **Java + XML**; o motor de rádio é **Python 3.11** (Chaquopy) em cima do **libusb**. O modo USB OTG não precisa de root nem mexe no `wpa_supplicant`; o modo Wi‑Fi do celular, opcional, precisa de root e controla o supplicant do celular. Sem segundo aparelho.

## Recursos

| Capacidade | Detalhes |
|---|---|
| 🤝 **Captura de handshake WPA 4-way** | O validador integrado dá uma olhada em tudo antes de salvar o pcap |
| 🆔 **Coleta de PMKID** | Uma associação falsa e leitura do PMKID no primeiro EAPOL — sem esperar cliente. WPA2-PSK em 2,4 GHz. Também salva um `.pcap` (beacon + M1) do lado do `.hc22000` |
| ☁️ **Envio pro OnlineHashCrack** *(opcional)* | Coloca o e-mail da conta grátis em Settings, confirma, e a captura vai pro onlinehashcrack.com; o resultado aparece no seu painel. Sem senha nem chave de API |
| 📱 **Wi‑Fi do celular com root** *(opcional)* | Escolha uma vez na abertura (Wi‑Fi do celular ou só USB OTG, dá pra mudar em Settings): scan gerenciado, PBC WPS e PixieDust pelo Wi‑Fi do celular. Celulares sem root não são afetados |
| ⚡ **Motor PixieDust** | Recupera o PIN do WPS com o **pixiewps** nativo que vem junto (`libpixie_crack.so`), fallback forward-Ralink, sem chute de PIN online |
| 🔑 **Quebrador WPA offline** | Roda um `.hc22000` contra uma wordlist no aparelho: listas do GitHub, lista integrada, variações do SSID ou máscara (até 10.000.000 de candidatos) |
| ⚡ **Botão WPA Cracker** | Depois que a captura dá certo, o botão âmbar fica logo abaixo de **Upload to OnlineHashCrack** e abre o quebrador com o arquivo já carregado |
| 🔁 **Conversor de capturas** | `.pcap`, `.pcapng` ou `.cap` viram `hashcat -m 22000` offline; o formato é reconhecido pelos bytes |
| 🧰 **Gerenciador de hash** | Junta `.hc22000`, tira duplicados, dá uma olhada nas redes, exporta o conjunto ou um CSV |
| 🚀 **Teste de velocidade** | Mede quantas tentativas PBKDF2 por segundo esse celular faz sem encostar no rádio |
| 📶 **Checagem PBC WPS** | Uma sessão push-button depois que você aperta o botão WPS do roteador; o PSK aparece num cartão com Copy |
| 🕵️ **Revelar SSID oculto** | Uma rodada limitada de probes que traz de volta o nome da rede escondida |
| 👥 **Checagem Evil twin** | Compara todos os APs com o mesmo nome do último scan e marca um clone mais fraco ou de outro fabricante — sem enviar nada |
| 🛰️ **Checagem Rogue AP** | A mesma análise pro último scan inteiro, em Tools, relatório só de leitura |
| 🟢 **Roteadores conhecidos** | Base offline com mais de 800 roteadores fracos no WPS (Ralink / Realtek / Broadcom) |
| 📡 **Tabela de clientes em tempo real** | Mostra endereços MAC e força do sinal durante o scan e a captura |
| 📶 **Lista ordenada por sinal** | Mais forte primeiro, com fabricante e modelo quando dá pra saber, guardada no celular |
| 📁 **Onde ficam os handshakes** | Em `Download/Handshake` (não em `Android/data`), dá pra mudar em Settings |
| 📊 **Resultados e histórico privado** | Duas abas **Handshake** / **PixieDust**, tudo fica só no aparelho |
| ❌ **Falha na cara + Copy log** | Cada erro mostra um X vermelho e o motivo de verdade; **Copy log** copia um diagnóstico curto (aparelho, adaptador, etapa, log; PIN/PSK escondidos) |
| 🔄 **Atualizações dentro do app** | Confere o changelog no GitHub; baixa dentro do app com barra e notificação; verifica SHA-256 + certificado; instala com um toque pelo instalador interno |
| ❤️ **Apoie o projeto** | Botão de coração no topo do scan, cartão Support em Settings, link de apoio uma vez depois do primeiro sucesso e endereços BTC / ETH / LTC / SOL / TRX / USDT (TRC20) com cópia em um toque — nenhum recurso pago |
| 🌍 **12 idiomas** | English, Français, العربية (RTL), Español, Português, Русский, 中文, Türkçe, Deutsch, Italiano, 日本語, Bahasa Indonesia |
| **Fonte do sistema** | Roboto (a fonte do Android); só tema claro |

## Ferramentas e auditoria Wi‑Fi

**Tela Tools** (não precisa de adaptador): WPA Cracker com wordlist, conversor de capturas, gerenciador de hash, teste de velocidade, checagem Rogue AP, Settings e o link do projeto no GitHub.

**Auditoria Wi‑Fi** quando você abre uma rede:

| Checagem | O que faz | Limite |
|---|---|---|
| **PBC WPS** | Uma sessão WPS push-button; o roteador devolve o PSK. Aperta o botão WPS antes | Uma tentativa e para |
| **Revelar SSID oculto** | Rodada limitada de probes e comparação das respostas pra achar o nome | Número limitado; sem flood |
| **Evil twin** | Compara todos os APs com o mesmo nome do último scan; clone mais fraco ou outro fabricante é marcado | Só leitura |

Em adaptador USB, **PBC WPS** é o único caminho pro WPS. Num celular com root, o modo **Wi‑Fi do celular** acrescenta o **PixieDust** (estilo OneShot): duas trocas WPS pelo supplicant do celular e depois o PIN é recuperado offline com o motor pixiewps — sem chute de PIN online e sem flood de deauth. As linhas que vêm do Wi‑Fi do celular oferecem **PBC WPS** e **PixieDust**; captura, PMKID e SSID oculto ainda pedem um adaptador USB.

## Arquitetura técnica

| Camada | Pilha |
|---|---|
| Interface | Java + XML, 12 idiomas |
| Motor | Python 3.11 (Chaquopy) + libusb 1.0.30 |
| Nativo | `libwpa.so` / `libwpa_ce.so` (PBKDF2 / WPA), `libpixie_crack.so` (pixiewps), drivers por chipset |
| Root (opcional) | Wi‑Fi do celular: `su` + `wpa_supplicant` / `wpa_cli` + `tcpdump` integrado pro PixieDust |
| ABIs | `arm64-v8a`, `armeabi-v7a` *(sem x86 nem emulador)* |
| Assinatura | Release, v2 — SHA-256 do certificado `18fab90662b96344e4548c36bcc5eebbb7c714582af2b120b746cdbfcfabb17c` |
| Atualizações | `docs/update.json` na abertura (offline fica quieto) → download dentro do app com barra e notificação → verifica SHA-256 + certificado → instalador interno |

## Suporte Android

| Propriedade | Valor |
|---|---|
| `minSdk` | 21 — Android 5.0 (Lollipop) |
| `targetSdk` / `compileSdk` | 34 — Android 14 |
| ABIs | `arm64-v8a`, `armeabi-v7a` |
| Idiomas | 12 |
| Tema | Só claro |
| Root | Opcional — só pro modo Wi‑Fi do celular; USB OTG sem root |
| Permissão de Internet | Só pra checar/baixar atualizações, wordlists e o envio opcional pro OnlineHashCrack |

Roda do Android 5.0 pra frente com USB OTG (adaptadores que puxam muito podem precisar de um hub com fonte); um celular com root pode usar o Wi‑Fi dele mesmo, se quiser.

## Segurança e privacidade

- **USB OTG sem root** — sem `wpa_supplicant` e sem segundo aparelho. O root só é pedido se você escolher o modo Wi‑Fi do celular.
- **PBC WPS: uma tentativa só** — sem repetir, sem chutar PIN online, sem lista de PIN.
- **PixieDust no Wi‑Fi do celular (root, opcional)** — duas trocas WPS pelo supplicant do celular pra recuperar o PIN offline e ler o PSK. Só roda depois que você escolhe o modo Wi‑Fi do celular e aceita o aviso. Sem WEP.
- **Revelar SSID oculto** — rodada limitada de probes, depois para e informa.
- **Evil twin** e **Rogue AP** — só leem o último scan; não enviam nada.
- **Deauth opcional durante a captura** — limitado e mirado, nunca flood. Só em redes que você tem autorização.
- **Coleta de PMKID** — uma associação falsa e leitura da resposta; sem deauth nos clientes.
- **Dados no aparelho**: handshakes, PINs e senhas ficam no armazenamento privado do app; se você limpar o histórico, eles vão embora. **Nada sobe sozinho.** O único caminho pra fora é o envio opcional pro OnlineHashCrack que você confirma (manda a captura escolhida pro onlinehashcrack.com com o e-mail cadastrado); **Copy log** só copia um diagnóstico mascarado (PIN/PSK escondidos).
- **Conexões de rede**: checar/baixar atualizações, catálogo e download de wordlists e o envio opcional pro OnlineHashCrack.

## Como funciona

### 1. Captura do handshake WPA 4-way
O app sintoniza na rede alvo e escuta o handshake de algum cliente (M1–M4). Se nenhum cliente reconectar sozinho, vão rajadas de deauth **limitadas e mirradas** pros clientes já vistos naquele BSSID (no máximo 3 clientes × 3 rodadas, 4 rajadas no total). O pcap só é salvo se o validador achar um par que dá pra quebrar.

### 2. Coleta de PMKID
Uma associação falsa e leitura do PMKID no primeiro EAPOL. Se o AP não entrega, o app fala na real. WPA2-PSK em 2,4 GHz. O `.hc22000` e o `.pcap` (beacon + M1) são salvos juntos.

### 3. Checagem PBC WPS
Aperta o botão WPS do roteador, o app abre o adaptador e começa **uma sessão**. Deu certo = cartão do PSK com Copy; deu errado = X vermelho com o motivo, sem loop de tentativas.

### 4. Revelar SSID oculto
Rodada limitada de probes no BSSID oculto e comparação das respostas; o resultado é o nome ou o número de probes e o motivo.

### 5. Checagem Evil twin
Junta todos os APs com o mesmo nome do último scan; um clone mais fraco ou de OUI diferente é marcado. Só leitura.

### 6. Envio pro OnlineHashCrack (opcional)
1. Em **Settings → OnlineHashCrack**, digita o e-mail da sua conta grátis (nem senha nem chave de API são guardadas).
2. Depois de capturar um handshake ou PMKID, toca em **Upload to OnlineHashCrack** e confirma.
3. O arquivo (`.pcap`, `.cap` ou `.pcapng`, até 100 MB) vai pro onlinehashcrack.com; o cartão de resultado mostra quantos hashes foram aceitos, já tinham sido enviados ou foram recusados.
4. A tarefa e o status aparecem no seu painel do OnlineHashCrack, e o aviso chega no e-mail da conta.

### 7. Wi‑Fi do celular com root (opcional)
Num celular com root, a primeira abertura oferece **Use the phone's own Wi-Fi (root)** ou **USB OTG only** (com "Don't ask again"); dá pra mudar em **Settings → Phone Wi-Fi (root)**.

- **Scan** — o `wpa_supplicant` do Android faz um scan gerenciado (os resultados vêm com a marca de WPS), sem adaptador OTG.
- **PBC WPS** — uma troca push-button pelo supplicant do celular.
- **PixieDust** — estilo OneShot: um supplicant próprio (`-dd -K`) e o `tcpdump` integrado capturam M1–M3, o motor pixiewps recupera o PIN offline, e depois uma segunda troca com o PIN de verdade lê a Network Key. O supplicant do sistema é parado e religado depois.
- Captura, PMKID e SSID oculto continuam precisando de USB; celulares sem root nunca veem o pedido de root.

## Hardware compatível

A coluna **Bandas** diz se o adaptador chega a 5/6 GHz ou só faz 2,4 GHz.

| Grupo | Chipset | Adaptador / variante | Bandas |
|---|---|---|---|
| Ralink | RT5370 | — | Só 2,4 GHz |
| Ralink | RT5372 | — | 2,4 / 5 GHz |
| Ralink | RT5572 | MIMO | 2,4 / 5 GHz |
| Ralink | RT3070 | high power | Só 2,4 GHz |
| Ralink | RT2570 | legacy | Só 2,4 GHz |
| MediaTek | MT7601U | (Ralink id) | Só 2,4 GHz |
| MediaTek | MT7610U | AC600 | 2,4 / 5 GHz |
| MediaTek | MT7612U | AC1200 | 2,4 / 5 GHz |
| MediaTek | MT7921AU | Wi-Fi 6 | 2,4 / 5 GHz |
| MediaTek | MT7925U | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Atheros | AR9271 | AWUS036NHA | Só 2,4 GHz |
| Realtek | RTL8187 / RTL8188EUS / RTL8192FU | — | Só 2,4 GHz |
| Realtek | RTL8188FTV | — | Só 2,4 GHz |
| Realtek | RTL8192EU | DWA-131 rev. E | Só 2,4 GHz |
| Realtek | RTL8192CU / RTL8188CU / RTL8188RU *(experimental)* | AWUS036NHR, EW-7811Un, WNA1000M | Só 2,4 GHz |
| Realtek | RTL8812AU | AWUS036ACH | 2,4 / 5 GHz |
| Realtek | RTL8814AU | AC1900 | 2,4 / 5 GHz |
| Realtek | RTL8821AU | AC600 | 2,4 / 5 GHz |
| Realtek | RTL8822BU | AC1200 | 2,4 / 5 GHz |
| Realtek | RTL8922AU | Wi-Fi 7 | 2,4 / 5 / 6 GHz |
| Realtek | RTL8811CU / RTL8822CU | — | 2,4 / 5 GHz |
| TP-Link | RTL8192EU | TL-WN821N v5/v6, TL-WN822N v4, TL-WN823N v2/v3 | Só 2,4 GHz |
| TP-Link | RTL8188EUS | TL-WN722N v2/v3 | Só 2,4 GHz |
| TP-Link | Archer T2U Plus | — | 2,4 / 5 GHz |

Só ARM — `arm64-v8a` e `armeabi-v7a`.

## Capturas de tela (1.1.2)

Estas capturas foram feitas em um telefone real rodando **1.1.2** — mostram a tela Tools, a auditoria Wi‑Fi, o cracker offline, o envio ao OnlineHashCrack, o Wi‑Fi do telefone com root e as atualizações in‑app.

| Tela de escaneamento | Ficha de rede | Tela de captura | Frame de sucesso |
|---|---|---|---|
| ![Tela de escaneamento](docs/screenshots/screen1.jpg) | ![Ficha de rede](docs/screenshots/screen2.jpg) | ![Tela de captura](docs/screenshots/screen3.jpg) | ![Frame de sucesso](docs/screenshots/screen4.jpg) |

| Tela Tools | Auditoria Wi‑Fi / Wi‑Fi do telefone (root) |
|---|---|
| ![Tela Tools](docs/screenshots/screen5.jpg) | ![Wi‑Fi do telefone root](docs/screenshots/IMG_20261204_225415.jpg) |

- **Tela de escaneamento** — ícone do app no cabeçalho, contagem de redes, status do adaptador, botões Telegram e suporte (coração), estado vazio.
- **Ficha de rede** — cards de ação para captura e auditoria Wi‑Fi.
- **Tela de captura** — stepper de cinco etapas, log de operação ao vivo, único botão Start/Stop.
- **Frame de sucesso** — pequeno overlay com o caminho do arquivo em monoespaço mais grosso.
- **Tela Tools** — WPA Cracker, Conversor de capturas, Gerenciador de hash, Teste de crack, Verificação Rogue AP, Configurações, link GitHub.
- **Wi‑Fi do telefone (root)** — escaneamento gerenciado, PBC WPS, PixieDust via Wi‑Fi próprio do telefone (apenas root).

## Interface e atualizações

- **Scan** — pontos de acesso por perto, sinal mais forte primeiro, com fabricante e modelo; botão de coração e Telegram no topo.
- **Rede** — cartão com BSSID, canal, criptografia, versão do WPS, número de clientes e depois **Wi‑Fi audit**, **Capture WPA handshake**, **PMKID**.
- **Capture** — cinco etapas explicadas de um jeito fácil e um botão só de Start/Stop.
- **Sucesso/falha** — caminho com Open/Copy, ou X vermelho com o motivo e **Copy log**.
- **Tools** — WPA Cracker, Capture converter, Hash manager, Test crack, Rogue AP check, Settings, link do projeto.
- **Settings** — onde ficam os handshakes, duração do scan, e-mail do OnlineHashCrack, atualizações, idioma, driver do adaptador, modo Wi‑Fi do celular (root), cartão Support, "mostrar todas as redes".
- **Histórico** — abas **Handshake** / **PixieDust**; Clear apaga só a aba que você está vendo.
- **Support** — botão de coração, cartão em Settings, link uma vez depois do primeiro sucesso.

**Atualizações:**
1. Na abertura e com internet, o app lê o `docs/update.json` do GitHub (offline fica quieto).
2. Versão nova → aviso discreto + diálogo: **What's new / Later / Download**.
3. **Download** baixa o APK dentro do app (serviço em primeiro plano + barra de progresso + notificação — sem `DownloadManager`) e depois confere SHA-256 + certificado de assinatura; se algo não bater, apaga o arquivo e bloqueia a instalação.
4. O aviso "pronto pra instalar" abre o instalador interno, que confere tudo de novo e passa pro instalador do sistema quando você toca em Install.
5. **Later** esconde essa versão até a próxima; **What's new** funciona offline depois de atualizar, pelo changelog integrado e em **About → Release notes**.

## Limites na real

- Um modelo da lista é uma **dica**, não uma promessa — chips e firmwares variam, e o app não afirma que tem falha antes de tentar.
- **Sem chute de PIN online** — lista de PIN e chute online foram removidos na 1.1.x. No USB, PBC WPS é o único caminho. Num celular com root, o modo Wi‑Fi do celular acrescenta o PixieDust: duas trocas WPS e depois o PIN é recuperado offline com o pixiewps.
- **Sem furar bloqueio** — uma tentativa PBC, depois para e informa.
- **PMKID** precisa de uma rede WPA2-PSK em 2,4 GHz que mostre mesmo o PMKID.
- **Máscara limitada** a 10.000.000 de candidatos; celular é mais lento que GPU.
- **Só 2,4 GHz** na maioria dos adaptadores baratos — 5/6 GHz pede os adaptadores da tabela acima; canais não suportados são recusados, não fingidos.
- **USB OTG sem root** — o caminho USB passa pelo adaptador e pelos drivers integrados. Root e o `wpa_supplicant` do celular só entram se você ligar o modo Wi‑Fi do celular num aparelho com root; nem todo rádio interno suporta monitor mode, e o PixieDust precisa de um supplicant compilado com WPS.
- **Nenhum teste em aparelho de verdade é prometido aqui** — compila e testa no seu celular, no seu adaptador e na sua rede.

## FAQ

<details>
<summary><strong>Isso é legal?</strong></summary>
Testar a própria rede, ou uma rede pra qual você tem permissão por escrito, é pra isso que o app existe. Mexer em rede dos outros é crime na maioria dos países.
</details>

<details>
<summary><strong>Por que o APK é tão grande?</strong></summary>
Dentro tem Python 3.11 (Chaquopy), libusb, o motor, firmwares, o pixiewps nativo e as ferramentas de root (`tcpdump`), que são extraídos na instalação.
</details>

<details>
<summary><strong>Precisa de internet?</strong></summary>
Não — scan, captura, PMKID, auditoria e quebrador funcionam offline. Só checam/baixam atualizações, as wordlists e o envio opcional pro OnlineHashCrack é que usam a rede.
</details>

<details>
<summary><strong>Minhas senhas são enviadas?</strong></summary>
Não. Handshakes, PINs e senhas ficam no armazenamento privado do app no aparelho. Nada sobe sozinho; o único envio é o do OnlineHashCrack, opcional e confirmado por você (manda o arquivo de captura escolhido, não seus PINs nem senhas, pro onlinehashcrack.com).
</details>

<details>
<summary><strong>Dá pra quebrar uma captura de outra ferramenta?</strong></summary>
Dá. Abre o `.hc22000` direto no quebrador, ou importa um `.pcap` / `.pcapng` / `.cap` e deixa o conversor preparar.
</details>

## Apoie o projeto

O PixieCoreX é de graça e independente. Se te ajuda, qualquer quantia é bem-vinda — copia um endereço da sua carteira:

| Moeda | Endereço |
|---|---|
| <img src="https://cdn.simpleicons.org/bitcoin/F7931A" width="18" height="18" alt="Bitcoin" /> **Bitcoin (BTC)** | `bc1qkcxl9wssq0ulfkapshupu6s4p9m9spyypgyudw` |
| <img src="https://cdn.simpleicons.org/ethereum/627EEA" width="18" height="18" alt="Ethereum" /> **Ethereum (ETH)** | `0x785D5A5a29FC25D7460095f8c09CEC4C6c10c8e0` |
| <img src="https://cdn.simpleicons.org/litecoin/345D9D" width="18" height="18" alt="Litecoin" /> **Litecoin (LTC)** | `ltc1qpsn499zgzu9sqap67w8l4vumjlda3mk7gnrnfc` |
| <img src="https://cdn.simpleicons.org/solana/9945FF" width="18" height="18" alt="Solana" /> **Solana (SOL)** | `8xnMikxK2SADx4ZAo46WRZ6cMZ2gdLjhegNi1PBuf1oe` |
| <img src="docs/icons/tron.png" width="18" height="18" alt="Tron" /> **Tron (TRX)** | `TXUYnmCwXAXV7HRntyKzkkrZSDRaBVTFzK` |
| <img src="https://cdn.simpleicons.org/tether/26A17B" width="18" height="18" alt="Tether" /> **USDT (TRC20)** | `TDaku4eHSeTWAGYEJWUKj3ujXuYFg5u6Ve` |

Os endereços são só informação — o PixieCoreX nunca pede dinheiro pra liberar nada. Contato: [t.me/PixieDustapp](https://t.me/PixieDustapp)

## Código e licença

Código-fonte completo, guia de compilação, notas de versão e APK assinado: **https://github.com/mohadexter/PixieCoreX**

GPL-2.0 — Java/XML na interface, Python no motor, libusb no rádio. USB OTG sem root; root opcional só pro modo Wi‑Fi do celular. Veja [LICENSE](LICENSE) e [NOTICE](NOTICE).
