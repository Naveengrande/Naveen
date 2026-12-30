# Google Play submission checklist and drafts (checked 30 Dec 2026)

## Blockers
- [x] Naveen confirmed 30 Dec 2026: VeloxAI is his / he has permission. (Repo itself has no open-source licence.)
- [ ] CI build passes and the play edition is tested on a real phone, including Android 16.
- [ ] Play edition: hide or rework screens and AI tools that depend on the removed SMS, call-log, media and Accessibility features. Done in code 30 Dec (play flavour filters tools/permissions); needs device verification.
- [x] In-app reporting: Report reply button under AI replies (email).
- [x] In-app disclosure/consent dialog on first launch before use.

## Account
- [ ] Developer account (one-time fee), identity verification.
- [ ] New personal accounts: closed test with 12+ testers opted in for 14 continuous days, then apply for production.

## Console
- [ ] Upload the AAB signed with your own upload key; enable Play App Signing.
- [ ] Host privacy-policy.html (Netlify works) and enter its URL; also link it inside the app.
- [ ] Data safety form: declare messages, audio, files, contacts, approximate location as used/shared as applicable; encrypted in transit only if every endpoint is HTTPS (custom gateways must be checked).
- [ ] Foreground service declaration (microphone, special use), with a demo video.
- [ ] Content rating, target audience (18+ suggested), ads: none, app access instructions with a test API key.
- [ ] 512x512 icon, 1024x500 feature graphic, phone screenshots from the real app.

## Listing draft
**Name:** Naveen Nexus AI
**Short description:** Your personal AI assistant for chat, voice and everyday tasks.
**Full description:** Naveen Nexus AI is a voice and chat assistant that uses your own AI provider key.
Ask questions, search the web, keep memories and routines, and set alarms. An API key is required and
your provider may charge for use. AI replies can be wrong; check important information.
