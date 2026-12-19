# Sairam Astrology Services — Android starter app

Bilingual Tamil + English Android starter built with Kotlin and Jetpack Compose.

## Current starter features
- Premium dark navy and gold design
- Tamil / English language toggle
- Birth details form (name, date, time, place)
- Sample astrology-reading preview
- Kundli services information screen
- AI astrologer chat screen with a demo response
- Free and premium service presentation

## Build an APK
1. Install Android Studio (latest stable) and Android SDK 35.
2. Open this project folder in Android Studio.
3. Allow Gradle sync and install any requested SDK components.
4. Select **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
5. Debug APK output: `app/build/outputs/apk/debug/app-debug.apk`.

## Production integrations still required
The app UI currently uses demo responses. It does not yet calculate real charts or call an AI model.

Before public release, implement:
1. **Vedic calculation backend:** verified sidereal ephemeris/ayanamsa and rules for Rasi, Nakshatra, Lagna, chart placements and Dasa Bhukti. Validate with a qualified practitioner and known sample charts.
2. **AI backend:** send validated chart data and the user's question to an AI service from a secure server. Never embed provider API keys in the Android APK.
3. **Paid features:** integrate Google Play Billing for digital subscriptions / in-app premium reports, verify purchases on the backend, and enforce entitlements server-side.
4. **Privacy and security:** consent, clear privacy policy, secure transport, retention/deletion controls, and careful handling of date/time/place of birth.
5. **Responsible presentation:** label astrology as traditional/belief-based guidance, not scientifically validated or guaranteed advice. Do not use it as the sole basis for medical, legal or financial decisions.

## Suggested first release
- Free: daily general horoscope, basic profile, limited AI questions.
- Premium: detailed Jathagam PDF, Dasa Bhukti report, compatibility report and higher AI chat allowance.

## Branding asset
The supplied Sairam Astrology Services artwork is included as `app/src/main/res/drawable-nodpi/sairam_brand.jpg` and displayed in the app's home header.

## AI backend starter
A minimal Node.js backend example is in the `backend/` folder. It keeps the API key on the server and provides a Tamil/English AI chat endpoint. It is not deployed and will not work until you create your own API key, configure it as a server secret, and deploy the backend securely.
