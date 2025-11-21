# Calculadora Simples

Esta é uma aplicação de Calculadora Android construída com **Jetpack Compose** e **Material Design 3**, seguindo a arquitetura MVVM.

## Funcionalidades

*   Cálculos básicos (+, -, *, /).
*   Suporte a números decimais.
*   Tema Escuro (Dark Mode).
*   Cálculos encadeados.
*   Prevenção de erros (divisão por zero).

## Configuração do Firebase Analytics

Para ativar a coleta de dados de uso (Analytics), você precisa configurar o Firebase:

1.  Acesse o [Console do Firebase](https://console.firebase.google.com/).
2.  Crie um novo projeto.
3.  Adicione um aplicativo Android ao projeto com o pacote: `com.calculadorasimples.app`.
4.  Faça o download do arquivo `google-services.json`.
5.  Coloque o arquivo `google-services.json` na pasta `app/` deste projeto (no mesmo nível do arquivo `build.gradle.kts` do módulo app).
6.  Compile e execute o aplicativo.

## Estrutura do Projeto

*   **MainActivity.kt**: Ponto de entrada da aplicação.
*   **CalculatorScreen.kt**: Interface de usuário (UI) construída com Compose.
*   **CalculatorViewModel.kt**: Lógica de negócios e gerenciamento de estado.
*   **CalculatorState.kt**: Definição do estado da UI.
*   **ui/theme/**: Definições de tema, cores e tipografia.

## Como Compilar e Gerar APK

### Pré-requisitos
*   JDK 17 ou superior instalado.
*   Android SDK configurado (se for compilar via linha de comando).

### Pelo Android Studio
1.  Abra o projeto no Android Studio.
2.  Aguarde a sincronização do Gradle.
3.  Para rodar no emulador ou dispositivo: Clique no botão **Run** (Seta verde "Play").
4.  Para gerar o APK: Vá em **Build > Build Bundle(s) / APK(s) > Build APK(s)**.
    *   O Android Studio notificará quando o APK estiver pronto. Clique em "locate" para abrir a pasta.

### Pela Linha de Comando (Terminal)

Você pode gerar o APK sem abrir o Android Studio usando o `gradlew` (Gradle Wrapper) incluído no projeto.

**Para gerar um APK de Debug (para testes):**

Windows:
```bash
gradlew.bat assembleDebug
```

Linux / macOS:
```bash
./gradlew assembleDebug
```

O arquivo APK será gerado em:
`app/build/outputs/apk/debug/app-debug.apk`

**Para gerar um APK de Release (assinado):**

Para release, você precisará configurar uma assinatura keystore. Se quiser apenas gerar o build (não assinado ou assinado com chave de debug):

Windows:
```bash
gradlew.bat assembleRelease
```

Linux / macOS:
```bash
./gradlew assembleRelease
```

O arquivo APK será gerado em:
`app/build/outputs/apk/release/`
