// Quran Pak PWA — Offline Service Worker
const CACHE_NAME = "quran-pak-pwa-v1";
const APP_SHELL = [
  "./",
  "./index.html",
  "./styles.css",
  "./data.js",
  "./prayer.js",
  "./app.js",
  "./manifest.webmanifest",
  "./assets/icon-192.png",
  "./assets/icon-512.png",
  "./assets/img_quran_pak_logo.png",
  "./assets/img_hero_mosque_gold.jpg",
  "./assets/img_basri_academy_banner.jpg",
  "./fonts/cinzel.ttf",
  "./fonts/plus_jakarta_sans.ttf",
  "./fonts/amiri.ttf",
  "./fonts/noto_naskh_arabic.ttf"
];

self.addEventListener("install", event => {
  event.waitUntil(
    caches.open(CACHE_NAME).then(cache => cache.addAll(APP_SHELL)).then(() => self.skipWaiting())
  );
});

self.addEventListener("activate", event => {
  event.waitUntil(
    caches.keys()
      .then(keys => Promise.all(keys.filter(k => k !== CACHE_NAME).map(k => caches.delete(k))))
      .then(() => self.clients.claim())
  );
});

self.addEventListener("fetch", event => {
  const req = event.request;
  if (req.method !== "GET") return;
  const url = new URL(req.url);

  // Do not cache streaming MP3 audio responses
  if (url.hostname.includes("cdn.islamic.network")) return;

  // Cache-first for AlQuran Cloud API responses (offline Surah reading)
  if (url.hostname.includes("api.alquran.cloud")) {
    event.respondWith(
      caches.open(CACHE_NAME).then(async cache => {
        const cached = await cache.match(req);
        if (cached) return cached;
        const fresh = await fetch(req);
        if (fresh && fresh.ok) cache.put(req, fresh.clone());
        return fresh;
      }).catch(() => caches.match(req))
    );
    return;
  }

  // Same-origin app shell: cache-first with network fallback
  if (url.origin === self.location.origin) {
    event.respondWith(
      caches.match(req).then(cached => cached || fetch(req).then(resp => {
        if (resp && resp.ok) {
          const copy = resp.clone();
          caches.open(CACHE_NAME).then(cache => cache.put(req, copy));
        }
        return resp;
      })).catch(() => caches.match("./index.html"))
    );
  }
});
