# Status report

## Done (not yet compiled or tested)
- Rebrand: names, package `com.naveen.nexusai`, palette, splash, launcher and notification icons, About page.
- Defaults: your name "Naveen", assistant name "Nexus", language English.
- CI workflow and release signing through environment variables.

## Not verified
Nothing has been compiled or run: the workspace could not reach Google's Android repositories.
Unit tests, APIs, voice, permissions and automation are all untested.

## Still to do
- Separate saved profiles and keys per provider (today: Gemini plus one custom gateway).
- Malayalam, Hindi and Tamil (today: Bangla and English; much of the prompt and phrase matching is Bangla/English).
- Document analysis (PDF, DOCX, XLSX, CSV) and report export.
- Memory import/export and editing review.
- Dashboard additions, extra skills, the 16 module workflows.
- New mascot and orb design.

## Android limits
- Always-on wake word is not reliable for third-party apps; background microphone use needs a visible notification.
- Wi-Fi and Bluetooth cannot be switched silently on recent Android versions.
- Play Store restricts SMS, call-log and Accessibility permissions; this app is best sideloaded.

## Google Play edition
- `play` flavor added (target API 36); it removes SMS, call log, photo/video, battery exemption and Accessibility. Not compiled; in-app screens still refer to those features.
- AI-driven control of other apps through Accessibility is not allowed on Play, so it stays in the `full` edition only.
