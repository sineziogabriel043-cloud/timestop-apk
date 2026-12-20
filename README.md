# ZA WARUDO Mobile

Versão Android simplificada do controle de conexão do Roblox: um botão corta a internet **apenas do app do Roblox** no celular, e outro botão libera.

## Como funciona

- Usa a API de VPN do Android (`VpnService`) com `addAllowedApplication("com.roblox.client")`.
- Enquanto ativo, todo o tráfego do Roblox entra na interface VPN e é descartado; os outros apps continuam com internet normal.
- Na primeira vez, o Android pede autorização de conexão VPN — é obrigatório aceitar.
- Ícone próprio (relógio dourado) incluído em todas as densidades.

> Não inclui hitboxes, visão computacional nem qualquer automação de jogo._use apenas no seu próprio aparelho; cortar a conexão pode derrubar sua sessão no Roblox._

## Compilar

JDK 17 + Android SDK (platform 35, build-tools 35.0.0):

```
gradlew assembleRelease
```

APK: `app/build/outputs/apk/release/app-release.apk` (cópia em `TimeStop.apk`).
