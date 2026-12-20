# Quran Pak — Web App / PWA (Netlify Ready)

This `web-pwa/` folder is a complete standalone HTML, CSS, and JavaScript Progressive Web App (PWA) converted from the Android app with the same Black & Golden theme, Quran Pak branding, Basri Academy, and all features.

## Deploy on Netlify

### Option 1: Drag & Drop (Fastest)
1. Export this project as a ZIP (or download the `web-pwa` folder).
2. Open [Netlify Drop](https://app.netlify.com/drop).
3. Drag and drop the **`web-pwa`** folder onto the page. Your live HTTPS PWA URL is created instantly.

### Option 2: GitHub → Netlify
1. Push this repository to GitHub.
2. On Netlify, choose **Add new site → Import an existing project**.
3. Set **Base directory** to `web-pwa` and **Publish directory** to `.` (leave build command blank).
4. Click **Deploy site**.

## Included Features
- Black & Golden theme with local bundled fonts (`Cinzel`, `Plus Jakarta Sans`, `Amiri`, `Noto Naskh Arabic`) and original images
- Home dashboard with live Hijri & Gregorian date, next Namaz countdown, Continue Reading card, 6 golden feature cards, and Subscription Plans promo
- Quran Pak: All 114 Surahs, search & Makki/Madani filters, full Arabic + Urdu translation (`api.alquran.cloud` with offline caching and 6 bundled Surahs), and Qari Mishary Rashid Alafasy full Surah MP3 audio player
- Namaz Timings: Karachi calculation method with Hanafi Asr toggle and 24-city selector (default: Jhelum, Punjab, Pakistan)
- Qibla Compass: Kaaba bearing & distance, live mobile compass sensor (`DeviceOrientationEvent`) with iOS permission support, and manual slider fallback
- Daily Duain: 24 authentic Masnoon Duain with category filters and Web Speech audio playback
- Tasbeeh Counter: Targets 100 / 500 / 1000, animated golden progress ring, vibration feedback, and auto-saved lifetime total
- Basri Academy: Courses, teachers, admission form with validation, saved submissions, and WhatsApp handoff
- Subscription Plans (Student $1/mo, Teacher $5/lifetime) & Payment Details (JazzCash/Easypaisa, UBL Bank Transfer, International) with one-tap copy and WhatsApp proof buttons
- Installable PWA (`manifest.webmanifest` + offline Service Worker `sw.js`)
