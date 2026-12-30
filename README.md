# Naveen Nexus AI

**Naveen’s Personal AI Agent** — One Agent. Every Task. Infinite Intelligence.

Built on [VeloxAI](https://github.com/memevaiya2O/VeloxAI) by TribhujBhai. That project has **no open-source
licence** and asks for permission before reuse. Keep this repository private and do not distribute builds
until the author has agreed.

## Build

**GitHub Actions:** push to a private repository. The *Build Android* workflow runs the tests and uploads
full debug APK, full release APK and Play AAB as the `naveen-nexus-ai` artifact.

**Android Studio:** JDK 17 and SDK 35. Open the folder, sync, run. There is no Gradle wrapper; use Gradle 8.11.1.

**Release signing:** without a key the release files are signed with the debug key (testing only). For a real key:

    keytool -genkeypair -v -keystore release.jks -keyalg RSA -keysize 4096 -validity 10000 -alias nexus

Add repository secrets `NEXUS_KEYSTORE_B64` (`base64 -w0 release.jks`), `NEXUS_KEYSTORE_PASSWORD`,
`NEXUS_KEY_ALIAS`, `NEXUS_KEY_PASSWORD`. Back the key up; never commit it.

## Install

Copy the debug APK to the phone, allow *Install unknown apps*, install, then grant permissions in Settings.

## API configuration

Gemini: Settings → Gemini API → paste key → Test connection.

Others: Settings → Custom gateway → OpenAI-compatible. Enter the full URL, your key as bearer token, and a
model ID from the provider's model list. None of these has been tested from this project yet.

| Provider | URL |
|---|---|
| OpenAI | https://api.openai.com/v1/chat/completions |
| OpenRouter | https://openrouter.ai/api/v1/chat/completions |
| Groq | https://api.groq.com/openai/v1/chat/completions |
| DeepSeek | https://api.deepseek.com/chat/completions |
| Anthropic (compatibility layer) | https://api.anthropic.com/v1/chat/completions |

## Status and known limitations

See [STATUS.md](STATUS.md).
