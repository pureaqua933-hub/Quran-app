// Quran Pak PWA — Full Application Controller (All Screens & Features)

(function () {
  "use strict";

  // ==================== STORAGE KEYS ====================
  const KEYS = {
    cityId: "qp_selected_city_id",
    hanafiAsr: "qp_hanafi_asr",
    lastSurah: "qp_last_read_surah",
    tasbeeh: "qp_tasbeeh_state",
    enrollments: "qp_academy_enrollments",
    surahCachePrefix: "qp_surah_cache_"
  };

  // ==================== SVG ICONS ====================
  const ICONS = {
    home: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M3 10.5L12 3l9 7.5V20a1 1 0 0 1-1 1h-5v-6H9v6H4a1 1 0 0 1-1-1z"/></svg>',
    homeFill: '<svg viewBox="0 0 24 24" fill="currentColor"><path d="M12 3l9 7.5V20a1 1 0 0 1-1 1h-5v-6H9v6H4a1 1 0 0 1-1-1v-9.5L12 3z"/></svg>',
    book: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><path d="M2 5.5A2.5 2.5 0 0 1 4.5 3H11v17H4.5A2.5 2.5 0 0 0 2 22z"/><path d="M22 5.5A2.5 2.5 0 0 0 19.5 3H13v17h6.5a2.5 2.5 0 0 1 2.5 2z"/></svg>',
    bookFill: '<svg viewBox="0 0 24 24" fill="currentColor"><path d="M4.5 3A2.5 2.5 0 0 0 2 5.5V21a3 3 0 0 1 2.5-1H11V3H4.5zm8.5 0v17h6.5a3 3 0 0 1 2.5 1V5.5A2.5 2.5 0 0 0 19.5 3H13z"/></svg>',
    clock: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="9"/><path d="M12 7v5l3 2"/></svg>',
    clockFill: '<svg viewBox="0 0 24 24" fill="currentColor"><path d="M12 2a10 10 0 1 0 0 20 10 10 0 0 0 0-20zm1 10.4 3.2 1.9-1 1.7L11 13.5V7h2v5.4z"/></svg>',
    compass: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="12" cy="12" r="9"/><polygon points="16.2 7.8 14.1 14.1 7.8 16.2 9.9 9.9 16.2 7.8"/></svg>',
    compassFill: '<svg viewBox="0 0 24 24" fill="currentColor"><path d="M12 2a10 10 0 1 0 0 20 10 10 0 0 0 0-20zm4.2 5.8-2.1 6.3-6.3 2.1 2.1-6.3 6.3-2.1z"/><circle cx="12" cy="12" r="1.4" fill="#000"/></svg>',
    menu: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2"><path d="M4 6h16M4 12h16M4 18h16"/></svg>',
    back: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" width="24" height="24"><path d="M15 18l-6-6 6-6"/></svg>',
    arrowRight: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" width="18" height="18"><path d="M5 12h14M13 6l6 6-6 6"/></svg>',
    chevronRight: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" width="20" height="20"><path d="M9 6l6 6-6 6"/></svg>',
    pin: '<svg viewBox="0 0 24 24" fill="currentColor" width="18" height="18"><path d="M12 2C8.1 2 5 5.1 5 9c0 5.2 7 13 7 13s7-7.8 7-13c0-3.9-3.1-7-7-7zm0 9.5a2.5 2.5 0 1 1 0-5 2.5 2.5 0 0 1 0 5z"/></svg>',
    search: '<svg class="input-icon" viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2"><circle cx="11" cy="11" r="7"/><path d="M21 21l-4.3-4.3"/></svg>',
    close: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" width="18" height="18"><path d="M18 6L6 18M6 6l12 12"/></svg>',
    play: '<svg viewBox="0 0 24 24" fill="currentColor" width="18" height="18"><path d="M8 5v14l11-7z"/></svg>',
    pause: '<svg viewBox="0 0 24 24" fill="currentColor" width="18" height="18"><path d="M6 5h4v14H6zm8 0h4v14h-4z"/></svg>',
    stop: '<svg viewBox="0 0 24 24" fill="currentColor" width="18" height="18"><rect x="6" y="6" width="12" height="12" rx="2"/></svg>',
    volume: '<svg viewBox="0 0 24 24" fill="currentColor" width="22" height="22"><path d="M3 10v4h4l5 5V5L7 10H3zm13.5 2a4.5 4.5 0 0 0-2.5-4v8a4.5 4.5 0 0 0 2.5-4zm-2.5-9v2.1a7 7 0 0 1 0 13.8V21a9 9 0 0 0 0-18z"/></svg>',
    refresh: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.2" width="18" height="18"><path d="M3 12a9 9 0 1 0 3-6.7L3 8"/><path d="M3 3v5h5"/></svg>',
    plus: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2.4" width="20" height="20"><path d="M12 5v14M5 12h14"/></svg>',
    checkCircle: '<svg viewBox="0 0 24 24" fill="currentColor" width="20" height="20"><path d="M12 2a10 10 0 1 0 0 20 10 10 0 0 0 0-20zm-1.2 14.3-4-4 1.4-1.4 2.6 2.6 5.6-5.6 1.4 1.4-7 7z"/></svg>',
    star: '<svg viewBox="0 0 24 24" fill="currentColor" width="22" height="22"><path d="M12 2l2.9 6.3L22 9.2l-5 4.8 1.2 6.8L12 17.5 5.8 20.8 7 14 2 9.2l7.1-.9L12 2z"/></svg>',
    sparkle: '<svg viewBox="0 0 24 24" fill="currentColor" width="24" height="24"><path d="M12 2l1.8 5.2L19 9l-5.2 1.8L12 16l-1.8-5.2L5 9l5.2-1.8L12 2zm7 12l.9 2.6 2.6.9-2.6.9L19 21l-.9-2.6-2.6-.9 2.6-.9L19 14z"/></svg>',
    duaHands: '<svg viewBox="0 0 24 24" fill="currentColor" width="22" height="22"><path d="M11 3a1 1 0 0 1 1 1v9l-3.5 3.5a2 2 0 0 1-2.8-2.8L7 12V6a1 1 0 1 1 2 0v4h1V4a1 1 0 0 1 1-1zm2 0a1 1 0 0 1 1 1v6h1V6a1 1 0 1 1 2 0v6l1.3 1.7a2 2 0 0 1-2.8 2.8L12 13V4a1 1 0 0 1 1-1zM4 20h16v2H4v-2z"/></svg>',
    tasbeeh: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" width="22" height="22"><circle cx="12" cy="12" r="8"/><circle cx="12" cy="12" r="3" fill="currentColor"/></svg>',
    school: '<svg viewBox="0 0 24 24" fill="currentColor" width="22" height="22"><path d="M12 3 1 9l11 6 9-4.9V17h2V9L12 3zm0 14L5 13.2V17l7 4 7-4v-3.8L12 17z"/></svg>',
    person: '<svg viewBox="0 0 24 24" fill="currentColor" width="24" height="24"><path d="M12 12a4 4 0 1 0-4-4 4 4 0 0 0 4 4zm0 2c-4.4 0-8 2-8 4.5V21h16v-2.5c0-2.5-3.6-4.5-8-4.5z"/></svg>',
    payment: '<svg viewBox="0 0 24 24" fill="currentColor" width="22" height="22"><path d="M20 4H4a2 2 0 0 0-2 2v12a2 2 0 0 0 2 2h16a2 2 0 0 0 2-2V6a2 2 0 0 0-2-2zm0 14H4v-6h16v6zm0-10H4V6h16v2z"/></svg>',
    bank: '<svg viewBox="0 0 24 24" fill="currentColor" width="24" height="24"><path d="M12 2L2 7v2h20V7L12 2zM4 11v7h3v-7H4zm6 0v7h4v-7h-4zm7 0v7h3v-7h-3zM2 20v2h20v-2H2z"/></svg>',
    phone: '<svg viewBox="0 0 24 24" fill="currentColor" width="24" height="24"><path d="M17 1H7a2 2 0 0 0-2 2v18a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2V3a2 2 0 0 0-2-2zm-5 20a1.2 1.2 0 1 1 0-2.4 1.2 1.2 0 0 1 0 2.4zm5-4H7V4h10v13z"/></svg>',
    globe: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" width="24" height="24"><circle cx="12" cy="12" r="9"/><path d="M3 12h18M12 3a14 14 0 0 1 0 18M12 3a14 14 0 0 0 0 18"/></svg>',
    copy: '<svg viewBox="0 0 24 24" fill="none" stroke="currentColor" stroke-width="2" width="15" height="15"><rect x="9" y="9" width="13" height="13" rx="2"/><path d="M5 15H4a2 2 0 0 1-2-2V4a2 2 0 0 1 2-2h9a2 2 0 0 1 2 2v1"/></svg>',
    chat: '<svg viewBox="0 0 24 24" fill="currentColor" width="18" height="18"><path d="M20 2H4a2 2 0 0 0-2 2v18l4-4h14a2 2 0 0 0 2-2V4a2 2 0 0 0-2-2zm-2 10H6v-2h12v2zm0-4H6V6h12v2z"/></svg>',
    share: '<svg viewBox="0 0 24 24" fill="currentColor" width="22" height="22"><path d="M18 16a3 3 0 0 0-2.2 1l-7.1-4.1a3.3 3.3 0 0 0 0-1.8l7-4.1A3 3 0 1 0 15 5a3 3 0 0 0 .1.7L8 9.8a3 3 0 1 0 0 4.4l7.1 4.1a3 3 0 1 0 2.9-2.3z"/></svg>',
    install: '<svg viewBox="0 0 24 24" fill="currentColor" width="22" height="22"><path d="M17 1H7a2 2 0 0 0-2 2v18a2 2 0 0 0 2 2h10a2 2 0 0 0 2-2V3a2 2 0 0 0-2-2zm-5 15-4-4h3V7h2v5h3l-4 4z"/></svg>',
    sun: '<svg viewBox="0 0 24 24" fill="currentColor" width="22" height="22"><circle cx="12" cy="12" r="5"/><path d="M12 1v3M12 20v3M4.2 4.2l2.1 2.1M17.7 17.7l2.1 2.1M1 12h3M20 12h3M4.2 19.8l2.1-2.1M17.7 6.3l2.1-2.1" stroke="currentColor" stroke-width="2" stroke-linecap="round"/></svg>',
    twilight: '<svg viewBox="0 0 24 24" fill="currentColor" width="22" height="22"><path d="M12 7a5 5 0 0 0-5 5h10a5 5 0 0 0-5-5zM2 14h20v2H2v-2zm3 4h14v2H5v-2zM11 2h2v3h-2V2z"/></svg>',
    moon: '<svg viewBox="0 0 24 24" fill="currentColor" width="22" height="22"><path d="M21 12.8A9 9 0 1 1 11.2 3a7 7 0 0 0 9.8 9.8z"/></svg>',
    mosque: '<svg viewBox="0 0 24 24" fill="currentColor" width="16" height="16"><path d="M12 2c-.6 1-2 2.4-2 4a2 2 0 0 0 4 0c0-1.6-1.4-3-2-4zm0 6c-4 0-7 2.8-7 6v7h5v-4a2 2 0 0 1 4 0v4h5v-7c0-3.2-3-6-7-6z"/></svg>',
    bell: '<svg viewBox="0 0 24 24" fill="currentColor" width="16" height="16"><path d="M12 22a2 2 0 0 0 2-2h-4a2 2 0 0 0 2 2zm6-6v-5a6 6 0 1 0-12 0v5l-2 2v1h16v-1l-2-2z"/></svg>'
  };

  // ==================== HELPERS ====================
  function escapeHtml(str) {
    return String(str == null ? "" : str)
      .replace(/&/g, "&amp;")
      .replace(/</g, "&lt;")
      .replace(/>/g, "&gt;")
      .replace(/"/g, "&quot;")
      .replace(/'/g, "&#39;");
  }

  function loadJson(key, fallback) {
    try {
      const raw = localStorage.getItem(key);
      return raw ? JSON.parse(raw) : fallback;
    } catch (_) {
      return fallback;
    }
  }

  function saveJson(key, value) {
    try {
      localStorage.setItem(key, JSON.stringify(value));
    } catch (_) {
      // Ignore quota errors
    }
  }

  let toastTimer = null;
  function showToast(message) {
    const el = document.getElementById("toast");
    if (!el) return;
    el.textContent = message;
    el.classList.add("show");
    clearTimeout(toastTimer);
    toastTimer = setTimeout(() => el.classList.remove("show"), 2400);
  }

  function copyToClipboard(label, value) {
    if (navigator.clipboard && navigator.clipboard.writeText) {
      navigator.clipboard.writeText(value).then(
        () => showToast(`${label} copied`),
        () => fallbackCopy(label, value)
      );
    } else {
      fallbackCopy(label, value);
    }
  }

  function fallbackCopy(label, value) {
    const ta = document.createElement("textarea");
    ta.value = value;
    ta.style.position = "fixed";
    ta.style.opacity = "0";
    document.body.appendChild(ta);
    ta.select();
    try {
      document.execCommand("copy");
      showToast(`${label} copied`);
    } catch (_) {
      showToast(`Copy failed: ${value}`);
    }
    document.body.removeChild(ta);
  }

  function openWhatsApp(message) {
    const url = `https://wa.me/${APP_PAYMENT_CONFIG.whatsappInternational}?text=${encodeURIComponent(message)}`;
    window.open(url, "_blank", "noopener,noreferrer");
  }

  function shareApp() {
    const text = "Assalam-o-Alaikum! Check out Quran Pak — 114 Surahs with Urdu translation & audio, Namaz timings, Qibla compass, daily Duain, Tasbeeh counter, and Basri Academy.";
    if (navigator.share) {
      navigator.share({ title: "Quran Pak", text, url: window.location.href }).catch(() => {});
    } else {
      copyToClipboard("Share link", `${text}\n${window.location.href}`);
    }
  }

  function formatDurationSec(sec) {
    const s = Math.max(0, Math.floor(sec || 0));
    const m = Math.floor(s / 60);
    const r = s % 60;
    return `${m}:${String(r).padStart(2, "0")}`;
  }

  // ==================== STATE ====================
  const state = {
    city: findCityById(localStorage.getItem(KEYS.cityId)),
    hanafiAsr: localStorage.getItem(KEYS.hanafiAsr) !== "false",
    lastReadSurah: Number(localStorage.getItem(KEYS.lastSurah)) || 1,
    tasbeeh: Object.assign(
      { count: 0, target: 100, lifetimeCount: 0, selectedDhikrIndex: 0 },
      loadJson(KEYS.tasbeeh, {})
    ),
    enrollments: loadJson(KEYS.enrollments, []),
    backStack: [{ type: "tab", tab: "home" }],

    // Filters & UI state
    quranQuery: "",
    quranFilter: "All",
    duaCategory: "All",
    playingDuaId: null,
    paymentTab: 0,
    selectedCourse: "Quran",

    // Surah Detail
    surahLoading: false,
    surahError: null,
    surahData: null,

    // Audio player
    audioUrl: null,
    audioPreparing: false,
    audioPlaying: false,
    audioPos: 0,
    audioDur: 0,
    audioError: null,

    // Qibla sensor
    hasLiveCompass: false,
    sensorAzimuth: 0,
    manualAzimuth: 0,

    // PWA install prompt
    deferredInstallPrompt: null
  };

  function currentDest() {
    return state.backStack[state.backStack.length - 1] || { type: "tab", tab: "home" };
  }

  function getPrayerSnapshot() {
    const now = Date.now();
    const prayers = PrayerCalculator.calculatePrayerTimes(state.city, now, state.hanafiAsr);
    const { next, countdown } = PrayerCalculator.getNextPrayerCountdown(state.city, prayers, now, state.hanafiAsr);
    return {
      prayers,
      next,
      countdown,
      gregorian: PrayerCalculator.formatGregorianDate(now),
      hijri: PrayerCalculator.getHijriDate(now)
    };
  }

  // ==================== AUDIO PLAYER (Surah MP3) ====================
  const audioEl = document.getElementById("surahAudio");

  audioEl.addEventListener("waiting", () => {
    state.audioPreparing = true;
    updateAudioUiIfVisible();
  });
  audioEl.addEventListener("playing", () => {
    state.audioPreparing = false;
    state.audioPlaying = true;
    state.audioError = null;
    updateAudioUiIfVisible();
  });
  audioEl.addEventListener("pause", () => {
    state.audioPlaying = false;
    updateAudioUiIfVisible();
  });
  audioEl.addEventListener("timeupdate", () => {
    state.audioPos = audioEl.currentTime || 0;
    state.audioDur = isFinite(audioEl.duration) ? audioEl.duration : 0;
    updateAudioUiIfVisible();
  });
  audioEl.addEventListener("loadedmetadata", () => {
    state.audioDur = isFinite(audioEl.duration) ? audioEl.duration : 0;
    updateAudioUiIfVisible();
  });
  audioEl.addEventListener("ended", () => {
    state.audioPlaying = false;
    state.audioPos = state.audioDur;
    updateAudioUiIfVisible();
  });
  audioEl.addEventListener("error", () => {
    if (!state.audioUrl) return;
    state.audioPreparing = false;
    state.audioPlaying = false;
    state.audioError = "Audio unavailable right now. Check internet and tap Retry.";
    updateAudioUiIfVisible();
  });

  function toggleSurahAudio(surahNumber) {
    const url = getSurahAudioUrl(surahNumber);
    if (state.audioUrl === url) {
      if (state.audioPlaying) {
        audioEl.pause();
      } else {
        state.audioPreparing = true;
        state.audioError = null;
        audioEl.play().catch(() => {
          state.audioPreparing = false;
          state.audioPlaying = false;
          state.audioError = "Could not start audio stream. Check internet connection.";
          updateAudioUiIfVisible();
        });
      }
      updateAudioUiIfVisible();
      return;
    }
    state.audioUrl = url;
    state.audioPos = 0;
    state.audioDur = 0;
    state.audioPreparing = true;
    state.audioPlaying = false;
    state.audioError = null;
    audioEl.src = url;
    audioEl.load();
    audioEl.play().catch(() => {
      state.audioPreparing = false;
      state.audioPlaying = false;
      state.audioError = "Could not start audio stream. Check internet connection.";
      updateAudioUiIfVisible();
    });
    updateAudioUiIfVisible();
  }

  function updateAudioUiIfVisible() {
    const dest = currentDest();
    if (dest.type !== "surah") return;
    const surah = findSurahByNumber(dest.surahNumber);
    const active = state.audioUrl === getSurahAudioUrl(surah.number);
    const btn = document.getElementById("surahPlayBtn");
    if (btn) {
      if (active && state.audioPreparing) {
        btn.innerHTML = `<span class="spinner sm"></span><span>Loading</span>`;
      } else if (active && state.audioPlaying) {
        btn.innerHTML = `${ICONS.pause}<span>Pause</span>`;
      } else {
        btn.innerHTML = `${ICONS.play}<span>Play Audio</span>`;
      }
    }
    const sliderWrap = document.getElementById("audioSliderWrap");
    if (sliderWrap) {
      if (active && state.audioDur > 0) {
        sliderWrap.style.display = "block";
        const slider = document.getElementById("audioSlider");
        if (slider && document.activeElement !== slider) {
          slider.max = String(Math.floor(state.audioDur));
          slider.value = String(Math.floor(state.audioPos));
        }
        const curEl = document.getElementById("audioCurTime");
        const durEl = document.getElementById("audioDurTime");
        if (curEl) curEl.textContent = formatDurationSec(state.audioPos);
        if (durEl) durEl.textContent = formatDurationSec(state.audioDur);
      } else {
        sliderWrap.style.display = "none";
      }
    }
    const errEl = document.getElementById("audioErrorEl");
    if (errEl) {
      errEl.textContent = active && state.audioError ? state.audioError : "";
      errEl.style.display = active && state.audioError ? "block" : "none";
    }
  }

  // ==================== DUA TTS SPEAKER ====================
  function stopDuaSpeech() {
    if ("speechSynthesis" in window) {
      window.speechSynthesis.cancel();
    }
    state.playingDuaId = null;
  }

  function toggleSpeakDua(dua) {
    if (!("speechSynthesis" in window)) {
      showToast("Audio speech is not supported in this browser.");
      return;
    }
    if (state.playingDuaId === dua.id) {
      stopDuaSpeech();
      render();
      return;
    }
    window.speechSynthesis.cancel();
    const voices = window.speechSynthesis.getVoices() || [];
    const arVoice = voices.find(v => (v.lang || "").toLowerCase().startsWith("ar"));
    const utter = new SpeechSynthesisUtterance(arVoice ? dua.arabic : dua.englishMeaning);
    if (arVoice) {
      utter.voice = arVoice;
      utter.lang = arVoice.lang;
    } else {
      utter.lang = "en-US";
    }
    utter.rate = 0.85;
    utter.onend = () => {
      state.playingDuaId = null;
      if (currentDest().type === "duain") render();
    };
    utter.onerror = () => {
      state.playingDuaId = null;
      if (currentDest().type === "duain") render();
    };
    state.playingDuaId = dua.id;
    window.speechSynthesis.speak(utter);
    render();
  }

  // ==================== QIBLA COMPASS SENSOR ====================
  let compassListening = false;
  function handleOrientation(event) {
    let heading = null;
    if (typeof event.webkitCompassHeading === "number" && !isNaN(event.webkitCompassHeading)) {
      heading = event.webkitCompassHeading;
    } else if (typeof event.alpha === "number" && !isNaN(event.alpha)) {
      heading = (360 - event.alpha) % 360;
    }
    if (heading !== null) {
      state.hasLiveCompass = true;
      state.sensorAzimuth = heading;
      updateCompassVisual();
    }
  }

  function startCompassListener() {
    if (compassListening) return;
    if (typeof window.DeviceOrientationEvent !== "undefined" && typeof window.DeviceOrientationEvent.requestPermission !== "function") {
      window.addEventListener("deviceorientationabsolute", handleOrientation, true);
      window.addEventListener("deviceorientation", handleOrientation, true);
      compassListening = true;
    }
  }

  function requestIosCompassPermission() {
    if (typeof window.DeviceOrientationEvent !== "undefined" && typeof window.DeviceOrientationEvent.requestPermission === "function") {
      window.DeviceOrientationEvent.requestPermission()
        .then(res => {
          if (res === "granted") {
            window.addEventListener("deviceorientation", handleOrientation, true);
            compassListening = true;
            showToast("Live compass enabled");
            render();
          } else {
            showToast("Compass permission denied. Use the slider to preview.");
          }
        })
        .catch(() => showToast("Could not enable compass sensor."));
    }
  }

  function updateCompassVisual() {
    if (currentDest().type !== "tab" || currentDest().tab !== "qibla") return;
    const bearing = PrayerCalculator.calculateQiblaBearing(state.city.latitude, state.city.longitude);
    const azimuth = state.hasLiveCompass ? state.sensorAzimuth : state.manualAzimuth;
    const rel = (bearing - azimuth + 360) % 360;
    const diff = Math.min(rel, 360 - rel);
    const aligned = Math.abs(diff) <= 6;

    const dial = document.getElementById("compassRoseGroup");
    if (dial) {
      dial.setAttribute("transform", `rotate(${(-azimuth).toFixed(1)} 150 150)`);
    }
    const shell = document.getElementById("compassShell");
    const info = document.getElementById("qiblaInfoCard");
    const label = document.getElementById("qiblaStatusLabel");
    if (shell) shell.classList.toggle("aligned", aligned);
    if (info) info.classList.toggle("aligned", aligned);
    if (label) {
      label.textContent = aligned ? "ALIGNED WITH QIBLA" : "QIBLA DIRECTION";
      label.style.color = aligned ? "var(--emerald-bright)" : "var(--gold)";
    }
  }

  // ==================== SURAH DATA LOADER (CACHE -> API -> BUNDLE) ====================
  async function loadSurahData(surahNumber) {
    const validNum = Math.max(1, Math.min(114, surahNumber));
    state.lastReadSurah = validNum;
    localStorage.setItem(KEYS.lastSurah, String(validNum));

    state.surahLoading = true;
    state.surahError = null;
    state.surahData = null;

    // 1. Check local cache
    const cached = loadJson(KEYS.surahCachePrefix + validNum, null);
    if (Array.isArray(cached) && cached.length > 0) {
      state.surahLoading = false;
      state.surahData = { surah: findSurahByNumber(validNum), ayahs: cached, isOffline: true };
      render();
      return;
    }

    render();

    // 2. Fetch from AlQuran Cloud API
    try {
      const resp = await fetch(`https://api.alquran.cloud/v1/surah/${validNum}/editions/quran-uthmani,ur.jalandhry`, {
        headers: { Accept: "application/json" }
      });
      if (!resp.ok) throw new Error(`HTTP ${resp.status}`);
      const json = await resp.json();
      const data = json && json.data;
      if (!Array.isArray(data) || data.length < 2) throw new Error("Incomplete response");
      const arList = data[0].ayahs || [];
      const urList = data[1].ayahs || [];
      const count = Math.min(arList.length, urList.length);
      const ayahs = [];
      for (let i = 0; i < count; i++) {
        ayahs.push({
          n: arList[i].numberInSurah,
          ar: String(arList[i].text || "").trim(),
          ur: String(urList[i].text || "").trim()
        });
      }
      if (ayahs.length > 0) {
        saveJson(KEYS.surahCachePrefix + validNum, ayahs);
        state.surahLoading = false;
        state.surahData = { surah: findSurahByNumber(validNum), ayahs, isOffline: false };
        if (currentDest().type === "surah" && currentDest().surahNumber === validNum) render();
        return;
      }
    } catch (_) {
      // Fallback below
    }

    // 3. Fallback to bundled essential Surahs
    if (BUNDLED_QURAN[validNum]) {
      state.surahLoading = false;
      state.surahData = { surah: findSurahByNumber(validNum), ayahs: BUNDLED_QURAN[validNum], isOffline: true };
    } else {
      state.surahLoading = false;
      state.surahError = `Please connect to the internet once to download Surah ${findSurahByNumber(validNum).englishName}. It will be cached offline afterward.`;
    }
    if (currentDest().type === "surah" && currentDest().surahNumber === validNum) render();
  }

  // ==================== NAVIGATION ====================
  function navigateToTab(tab) {
    stopDuaSpeech();
    state.backStack = [{ type: "tab", tab }];
    if (tab === "qibla") startCompassListener();
    render();
    document.getElementById("viewport").scrollTop = 0;
  }

  function navigateTo(dest) {
    if (dest.type === "surah") {
      loadSurahData(dest.surahNumber);
    }
    state.backStack.push(dest);
    render();
    document.getElementById("viewport").scrollTop = 0;
  }

  function navigateBack() {
    if (state.backStack.length > 1) {
      const popped = state.backStack.pop();
      if (popped.type === "duain") stopDuaSpeech();
      render();
      document.getElementById("viewport").scrollTop = 0;
      return;
    }
    const cur = currentDest();
    if (cur.type === "tab" && cur.tab !== "home") {
      navigateToTab("home");
    }
  }

  function updateBottomNav() {
    const nav = document.getElementById("bottomNav");
    const dest = currentDest();
    const isTab = dest.type === "tab";
    nav.classList.toggle("hidden", !isTab);
    if (!isTab) return;

    const map = {
      home: [ICONS.home, ICONS.homeFill],
      quran: [ICONS.book, ICONS.bookFill],
      namaz: [ICONS.clock, ICONS.clockFill],
      qibla: [ICONS.compass, ICONS.compassFill],
      more: [ICONS.menu, ICONS.menu]
    };
    nav.querySelectorAll(".nav-item").forEach(btn => {
      const t = btn.dataset.tab;
      const active = dest.tab === t;
      btn.classList.toggle("active", active);
      const pill = document.getElementById(`nav-icon-${t}`);
      if (pill && map[t]) pill.innerHTML = active ? map[t][1] : map[t][0];
    });
  }

  // ==================== TOP BAR HELPER ====================
  function renderTopBar(title, subtitle, showBack, trailingArabic) {
    return `
      <header class="top-bar">
        ${showBack ? `<button class="top-bar-back" id="topBarBack" aria-label="Navigate back">${ICONS.back}</button>` : ""}
        <div class="top-bar-titles">
          <div class="top-bar-title">${escapeHtml(title)}</div>
          ${subtitle ? `<div class="top-bar-subtitle">${escapeHtml(subtitle)}</div>` : ""}
        </div>
        ${trailingArabic ? `<div class="top-bar-trailing">${escapeHtml(trailingArabic)}</div>` : ""}
      </header>
    `;
  }

  // ==================== SCREENS ====================
  function renderHome(vp) {
    const snap = getPrayerSnapshot();
    const lastSurah = findSurahByNumber(state.lastReadSurah);

    vp.innerHTML = `
      <div class="screen-inner">
        <div class="home-header">
          <div class="logo-circle">
            <img src="./assets/img_quran_pak_logo.png" alt="Quran Pak Golden Logo" />
          </div>
          <div class="home-brand">
            <h1>QURAN PAK</h1>
            <div class="ar-sub">القرآن الکریم</div>
          </div>
          <button class="city-pill" id="homeCityBtn" aria-label="Change city">
            ${ICONS.pin}
            <span>${escapeHtml(state.city.name)}</span>
          </button>
        </div>

        <div class="hero-prayer" id="homeHeroPrayer">
          <img src="./assets/img_hero_mosque_gold.jpg" alt="" class="hero-bg" />
          <div class="hero-grad"></div>
          <div class="hero-prayer-body">
            <div class="hero-hijri" id="liveHijri">${escapeHtml(snap.hijri.formatted)}</div>
            <div class="hero-greg" id="liveGreg">${escapeHtml(snap.gregorian)}</div>
            <div class="hero-loc" id="homeLocChange">${escapeHtml(state.city.name)}, ${escapeHtml(state.city.region)}, ${escapeHtml(state.city.country)} • Tap to change</div>
            <div class="hero-next-strip">
              <div>
                <div class="hero-next-label">NEXT NAMAZ</div>
                <div class="hero-next-name-row">
                  <span class="hero-next-name" id="liveNextName">${escapeHtml(snap.next.name)}</span>
                  <span class="hero-next-time" id="liveNextTime">${escapeHtml(snap.next.formattedTime)}</span>
                </div>
              </div>
              <div style="text-align:right;">
                <div style="font-size:10px;color:var(--text-muted);letter-spacing:1px;">IN</div>
                <div class="hero-countdown" id="liveCountdown">${escapeHtml(snap.countdown)}</div>
              </div>
            </div>
          </div>
        </div>

        <div class="gold-card bordered clickable" id="homeContinueCard">
          <div class="continue-card">
            <div class="surah-num-badge">${lastSurah.number}</div>
            <div style="flex:1;min-width:0;">
              <div style="font-size:10px;letter-spacing:1px;color:var(--gold);font-weight:700;">CONTINUE READING</div>
              <div style="font-size:15px;font-weight:700;white-space:nowrap;overflow:hidden;text-overflow:ellipsis;">Surah ${escapeHtml(lastSurah.englishName)} • ${lastSurah.totalAyahs} Ayahs</div>
            </div>
            <div class="ar gold-light" style="font-size:20px;">${escapeHtml(lastSurah.arabicName)}</div>
            <span class="gold-text" style="display:flex;">${ICONS.arrowRight}</span>
          </div>
        </div>

        <div class="section-label">ESSENTIALS</div>

        <div class="feature-grid">
          <button class="feature-card" id="cardNamaz">
            <div class="feature-card-top">
              <div class="feature-icon-box">${ICONS.clock}</div>
              <div class="feature-ar">أوقات الصلاة</div>
            </div>
            <div>
              <div class="feature-title">Namaz Timings</div>
              <div class="feature-sub" id="homeNamazSub">${escapeHtml(snap.next.name)} at ${escapeHtml(snap.next.formattedTime)}</div>
            </div>
          </button>

          <button class="feature-card" id="cardQuran">
            <div class="feature-card-top">
              <div class="feature-icon-box">${ICONS.book}</div>
              <div class="feature-ar">القرآن</div>
            </div>
            <div>
              <div class="feature-title">Quran</div>
              <div class="feature-sub">114 Surahs • Urdu &amp; Audio</div>
            </div>
          </button>

          <button class="feature-card" id="cardDuain">
            <div class="feature-card-top">
              <div class="feature-icon-box">${ICONS.duaHands}</div>
              <div class="feature-ar">الأدعية</div>
            </div>
            <div>
              <div class="feature-title">Duain</div>
              <div class="feature-sub">24+ Daily Masnoon Duain</div>
            </div>
          </button>

          <button class="feature-card" id="cardQibla">
            <div class="feature-card-top">
              <div class="feature-icon-box">${ICONS.compass}</div>
              <div class="feature-ar">القبلة</div>
            </div>
            <div>
              <div class="feature-title">Qibla Compass</div>
              <div class="feature-sub">Live Direction for ${escapeHtml(state.city.name)}</div>
            </div>
          </button>

          <button class="feature-card" id="cardTasbeeh">
            <div class="feature-card-top">
              <div class="feature-icon-box">${ICONS.tasbeeh}</div>
              <div class="feature-ar">التسبيح</div>
            </div>
            <div>
              <div class="feature-title">Tasbeeh Counter</div>
              <div class="feature-sub">Targets 100 • 500 • 1000</div>
            </div>
          </button>

          <button class="feature-card" id="cardAcademy">
            <div class="feature-card-top">
              <div class="feature-icon-box">${ICONS.school}</div>
              <div class="feature-ar">أكاديمية بصري</div>
            </div>
            <div>
              <div class="feature-title">Basri Academy</div>
              <div class="feature-sub">Quran • Arabic • Studies</div>
            </div>
          </button>
        </div>

        <button class="plans-promo" id="cardPlans" style="width:100%;text-align:left;">
          <div class="promo-circle">${ICONS.sparkle}</div>
          <div style="flex:1;min-width:0;">
            <div class="gold-light" style="font-size:16px;font-weight:700;">Subscription Plans</div>
            <div style="font-size:12px;color:var(--text-ivory);margin-top:2px;">Student $1/Month • Teacher $5/Lifetime</div>
          </div>
          <span class="gold-text">${ICONS.star}</span>
        </button>
      </div>
    `;

    document.getElementById("homeCityBtn").onclick = openCitySheet;
    document.getElementById("homeLocChange").onclick = e => { e.stopPropagation(); openCitySheet(); };
    document.getElementById("homeHeroPrayer").onclick = () => navigateToTab("namaz");
    document.getElementById("homeContinueCard").onclick = () => navigateTo({ type: "surah", surahNumber: lastSurah.number });
    document.getElementById("cardNamaz").onclick = () => navigateToTab("namaz");
    document.getElementById("cardQuran").onclick = () => navigateToTab("quran");
    document.getElementById("cardDuain").onclick = () => navigateTo({ type: "duain" });
    document.getElementById("cardQibla").onclick = () => navigateToTab("qibla");
    document.getElementById("cardTasbeeh").onclick = () => navigateTo({ type: "tasbeeh" });
    document.getElementById("cardAcademy").onclick = () => navigateTo({ type: "academy" });
    document.getElementById("cardPlans").onclick = () => navigateTo({ type: "plans" });
  }

  function renderQuranList(vp) {
    const q = state.quranQuery.trim().toLowerCase();
    const filtered = SURAHS.filter(s => {
      const okFilter = state.quranFilter === "All" || s.revelationType === state.quranFilter;
      const okQuery =
        !q ||
        s.englishName.toLowerCase().includes(q) ||
        s.meaning.toLowerCase().includes(q) ||
        s.arabicName.includes(state.quranQuery.trim()) ||
        String(s.number) === q;
      return okFilter && okQuery;
    });

    vp.innerHTML = `
      ${renderTopBar("Quran Pak", "All 114 Surahs • Arabic, Urdu & Full Audio", false)}
      <div class="screen-inner" style="padding-top:12px;">
        <div class="input-wrap">
          ${ICONS.search}
          <input id="quranSearchInput" type="text" class="gold-input has-icon ${state.quranQuery ? "has-clear" : ""}" value="${escapeHtml(state.quranQuery)}" placeholder="e.g. Yaseen, 36, Fatihah..." aria-label="Search Surah by name or number" />
          ${state.quranQuery ? `<button class="input-clear-btn" id="clearQuranSearch" aria-label="Clear search">${ICONS.close}</button>` : ""}
        </div>

        <div class="chip-row">
          ${["All", "Makki", "Madani"].map(f => {
            const label = f === "All" ? "All (114)" : f === "Makki" ? "Makki (86)" : "Madani (28)";
            return `<button class="chip ${state.quranFilter === f ? "active" : ""}" data-filter="${f}">${label}</button>`;
          }).join("")}
        </div>

        <div id="surahListRows" style="display:flex;flex-direction:column;gap:10px;">
          ${filtered.length === 0 ? `
            <div class="center-state">
              <p class="muted">No Surahs matched "${escapeHtml(state.quranQuery)}". Try searching by number 1–114.</p>
            </div>
          ` : filtered.map(s => {
            const last = s.number === state.lastReadSurah;
            return `
              <div class="gold-card clickable ${last ? "highlighted" : ""}" data-surah="${s.number}" style="${last ? "background:rgba(44,35,12,0.72);" : ""}">
                <div class="surah-row">
                  <div class="surah-num-badge ${last ? "active" : ""}">${s.number}</div>
                  <div class="surah-row-info">
                    <div class="surah-row-name">${escapeHtml(s.englishName)}</div>
                    <div class="surah-row-meta">${escapeHtml(s.meaning)} • ${s.revelationType} • ${s.totalAyahs} Ayahs</div>
                  </div>
                  <div class="surah-row-right">
                    <div class="surah-row-ar">${escapeHtml(s.arabicName)}</div>
                    <div class="surah-row-tag">${ICONS.play}<span>${last ? "Last read" : "Open"}</span></div>
                  </div>
                </div>
              </div>
            `;
          }).join("")}
        </div>
      </div>
    `;

    const searchInput = document.getElementById("quranSearchInput");
    searchInput.addEventListener("input", e => {
      state.quranQuery = e.target.value;
      const pos = e.target.selectionStart;
      renderQuranList(vp);
      const nextInput = document.getElementById("quranSearchInput");
      if (nextInput) {
        nextInput.focus();
        nextInput.setSelectionRange(pos, pos);
      }
    });
    const clearBtn = document.getElementById("clearQuranSearch");
    if (clearBtn) clearBtn.onclick = () => { state.quranQuery = ""; renderQuranList(vp); };

    vp.querySelectorAll(".chip").forEach(btn => {
      btn.onclick = () => { state.quranFilter = btn.dataset.filter; renderQuranList(vp); };
    });
    vp.querySelectorAll("[data-surah]").forEach(row => {
      row.onclick = () => navigateTo({ type: "surah", surahNumber: Number(row.dataset.surah) });
    });
  }

  function renderSurahDetail(vp, surahNumber) {
    const surah = findSurahByNumber(surahNumber);
    const active = state.audioUrl === getSurahAudioUrl(surah.number);

    let bodyHtml = "";
    if (state.surahLoading) {
      bodyHtml = `
        <div class="center-state">
          <div class="spinner"></div>
          <div class="gold-light" style="font-size:16px;font-weight:600;margin-top:6px;">Loading Surah ${escapeHtml(surah.englishName)}...</div>
          <div class="muted" style="font-size:12px;">Fetching full Arabic text &amp; Urdu translation</div>
        </div>
      `;
    } else if (state.surahError) {
      bodyHtml = `
        <div class="screen-inner">
          <div class="gold-card bordered" style="padding:24px;text-align:center;">
            <h2 class="disp gold-text" style="font-size:20px;">Could Not Load Surah</h2>
            <p style="font-size:14px;color:var(--text-ivory);margin:10px 0 18px;">${escapeHtml(state.surahError)}</p>
            <button class="btn-primary" id="retrySurahBtn">${ICONS.refresh}<span>Retry</span></button>
          </div>
        </div>
      `;
    } else if (state.surahData) {
      const { ayahs, isOffline } = state.surahData;
      bodyHtml = `
        <div class="screen-inner" style="padding-top:10px;gap:12px;">
          ${surah.number !== 9 && surah.number !== 1 ? `<div class="bismillah-box">بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ</div>` : ""}
          ${isOffline ? `<div style="text-align:center;font-size:11px;color:var(--gold);font-weight:600;">Saved offline • Arabic Uthmani &amp; Urdu Translation (Jalandhry)</div>` : ""}
          ${ayahs.map(a => `
            <article class="gold-card ayah-card">
              <div class="ayah-head">
                <div class="ayah-badge">${a.n}</div>
                <div class="ayah-ref">Ayah ${surah.number}:${a.n}</div>
              </div>
              <div class="ayah-arabic">${escapeHtml(a.ar)}</div>
              <div class="gold-divider"></div>
              <div class="ayah-urdu">${escapeHtml(a.ur)}</div>
            </article>
          `).join("")}
          <div style="text-align:center;padding:18px 0;">
            <div class="ar gold-text" style="font-size:22px;">صَدَقَ اللَّهُ الْعَظِيمُ</div>
            <div class="muted" style="font-size:12px;margin-top:4px;">End of Surah ${escapeHtml(surah.englishName)}</div>
          </div>
        </div>
      `;
    }

    vp.innerHTML = `
      ${renderTopBar(surah.englishName, `Surah ${surah.number} • ${surah.revelationType} • ${surah.totalAyahs} Ayahs`, true, surah.arabicName)}
      <div class="audio-player-bar">
        <div class="audio-player-row">
          <div class="audio-icon-circle">${ICONS.volume}</div>
          <div style="flex:1;min-width:0;">
            <div class="gold-light" style="font-size:13px;font-weight:700;">Full Surah Audio Recitation</div>
            <div class="muted" style="font-size:11px;">Qari Mishary Rashid Alafasy</div>
          </div>
          <button class="btn-primary" id="surahPlayBtn" style="min-height:44px;padding:10px 14px;font-size:13px;">
            ${active && state.audioPreparing ? `<span class="spinner sm"></span><span>Loading</span>` : active && state.audioPlaying ? `${ICONS.pause}<span>Pause</span>` : `${ICONS.play}<span>Play Audio</span>`}
          </button>
        </div>
        <div id="audioSliderWrap" style="display:${active && state.audioDur > 0 ? "block" : "none"};">
          <input type="range" id="audioSlider" class="audio-slider" min="0" max="${Math.floor(state.audioDur)}" value="${Math.floor(state.audioPos)}" />
          <div class="audio-times">
            <span id="audioCurTime" class="gold-light">${formatDurationSec(state.audioPos)}</span>
            <span id="audioDurTime">${formatDurationSec(state.audioDur)}</span>
          </div>
        </div>
        <div id="audioErrorEl" class="error-text" style="margin-top:6px;display:${active && state.audioError ? "block" : "none"};">${escapeHtml(active && state.audioError ? state.audioError : "")}</div>
      </div>
      ${bodyHtml}
    `;

    document.getElementById("topBarBack").onclick = navigateBack;
    document.getElementById("surahPlayBtn").onclick = () => toggleSurahAudio(surah.number);
    const slider = document.getElementById("audioSlider");
    if (slider) {
      slider.addEventListener("input", e => {
        audioEl.currentTime = Number(e.target.value);
      });
    }
    const retryBtn = document.getElementById("retrySurahBtn");
    if (retryBtn) retryBtn.onclick = () => loadSurahData(surah.number);
  }

  function renderNamaz(vp) {
    const snap = getPrayerSnapshot();
    const prayerIcon = name => {
      if (name === "Fajr" || name === "Maghrib") return ICONS.twilight;
      if (name === "Isha") return ICONS.moon;
      return ICONS.sun;
    };

    vp.innerHTML = `
      ${renderTopBar("Namaz Timings", `${state.city.name}, ${state.city.region}, ${state.city.country}`, false)}
      <div class="screen-inner">
        <div class="namaz-hero">
          <div style="display:inline-flex;align-items:center;gap:6px;color:var(--gold);font-size:11px;font-weight:700;letter-spacing:1.6px;">
            ${ICONS.bell}
            <span>NEXT PRAYER COUNTDOWN</span>
          </div>
          <div class="disp" id="namazNextTitle" style="font-size:20px;font-weight:600;margin-top:8px;">
            ${escapeHtml(snap.next.name)} • ${escapeHtml(snap.next.formattedTime)}
          </div>
          <div class="namaz-countdown-big" id="liveCountdown">${escapeHtml(snap.countdown)}</div>
          <div class="muted" id="namazDates" style="font-size:12px;">${escapeHtml(snap.hijri.formatted)} • ${escapeHtml(snap.gregorian)}</div>
          <div style="margin-top:14px;">
            <button class="btn-outlined" id="namazCityBtn">${ICONS.pin}<span>Change City (${escapeHtml(state.city.name)})</span></button>
          </div>
        </div>

        <div style="display:flex;flex-direction:column;gap:10px;">
          ${snap.prayers.map(p => `
            <div class="gold-card prayer-row ${p.isNext ? "next" : ""}">
              <div class="prayer-icon">${prayerIcon(p.name)}</div>
              <div style="flex:1;min-width:0;">
                <div style="display:flex;align-items:center;">
                  <span style="font-size:16px;font-weight:700;color:${p.isNext ? "var(--gold-light)" : "var(--text-white)"};">${escapeHtml(p.name)}</span>
                  ${p.isNext ? `<span class="next-badge">NEXT</span>` : ""}
                </div>
                <div style="display:flex;gap:8px;font-size:13px;color:var(--text-muted);margin-top:2px;">
                  <span class="ar">${escapeHtml(p.arabicName)}</span>
                  <span class="ur">• ${escapeHtml(p.urduName)}</span>
                </div>
              </div>
              <div style="font-size:18px;font-weight:700;color:${p.isNext ? "var(--gold)" : "var(--text-ivory)"};font-variant-numeric:tabular-nums;">
                ${escapeHtml(p.formattedTime)}
              </div>
            </div>
          `).join("")}
        </div>

        <div class="gold-card switch-row">
          <div>
            <div style="font-size:15px;font-weight:600;">Hanafi Asr Calculation</div>
            <div class="muted" style="font-size:12px;margin-top:2px;">University of Islamic Sciences, Karachi (Pakistan standard)</div>
          </div>
          <label class="toggle-switch" aria-label="Hanafi Asr Calculation">
            <input type="checkbox" id="hanafiToggle" ${state.hanafiAsr ? "checked" : ""} />
            <span class="toggle-track"></span>
          </label>
        </div>
      </div>
    `;

    document.getElementById("namazCityBtn").onclick = openCitySheet;
    document.getElementById("hanafiToggle").addEventListener("change", e => {
      state.hanafiAsr = e.target.checked;
      localStorage.setItem(KEYS.hanafiAsr, String(state.hanafiAsr));
      renderNamaz(vp);
    });
  }

  function renderQibla(vp) {
    const bearing = PrayerCalculator.calculateQiblaBearing(state.city.latitude, state.city.longitude);
    const cardinal = PrayerCalculator.bearingToCardinal(bearing);
    const distKm = PrayerCalculator.distanceToKaabaKm(state.city.latitude, state.city.longitude);
    const azimuth = state.hasLiveCompass ? state.sensorAzimuth : state.manualAzimuth;
    const rel = (bearing - azimuth + 360) % 360;
    const aligned = Math.abs(Math.min(rel, 360 - rel)) <= 6;
    const needsIosPerm = typeof window.DeviceOrientationEvent !== "undefined" && typeof window.DeviceOrientationEvent.requestPermission === "function" && !state.hasLiveCompass;

    // Build SVG ticks
    let ticks = "";
    for (let deg = 0; deg < 360; deg += 5) {
      const isMajor = deg % 30 === 0;
      const isCard = deg % 90 === 0;
      const rad = ((deg - 90) * Math.PI) / 180;
      const r1 = isCard ? 114 : isMajor ? 122 : 129;
      const r2 = 138;
      const color = deg === 0 ? "#F0D278" : isMajor ? "#D4AF37" : "rgba(156,122,27,0.6)";
      const sw = isCard ? 3 : isMajor ? 2 : 1;
      ticks += `<line x1="${(150 + r1 * Math.cos(rad)).toFixed(1)}" y1="${(150 + r1 * Math.sin(rad)).toFixed(1)}" x2="${(150 + r2 * Math.cos(rad)).toFixed(1)}" y2="${(150 + r2 * Math.sin(rad)).toFixed(1)}" stroke="${color}" stroke-width="${sw}" stroke-linecap="round"/>`;
    }

    vp.innerHTML = `
      ${renderTopBar("Qibla Compass", `${state.city.name}, ${state.city.region}, ${state.city.country} • No GPS popup`, false)}
      <div class="screen-inner" style="align-items:center;">
        <div class="gold-card bordered qibla-info-card ${aligned ? "aligned" : ""}" id="qiblaInfoCard" style="width:100%;">
          <div>
            <div id="qiblaStatusLabel" style="font-size:10px;letter-spacing:1.2px;font-weight:700;color:${aligned ? "var(--emerald-bright)" : "var(--gold)"};">
              ${aligned ? "ALIGNED WITH QIBLA" : "QIBLA DIRECTION"}
            </div>
            <div class="disp" style="font-size:21px;font-weight:600;margin-top:2px;">${bearing.toFixed(1)}° ${cardinal}</div>
          </div>
          <div style="text-align:right;">
            <div class="muted" style="font-size:10px;letter-spacing:0.6px;">DISTANCE TO KAABA</div>
            <div class="gold-light" style="font-size:16px;font-weight:700;margin-top:2px;">${distKm.toLocaleString()} km</div>
          </div>
        </div>

        <div class="compass-shell ${aligned ? "aligned" : ""}" id="compassShell">
          <div class="compass-top-marker">${ICONS.mosque}</div>
          <svg viewBox="0 0 300 300" aria-label="Qibla Compass Dial">
            <circle cx="150" cy="150" r="142" fill="none" stroke="rgba(212,175,55,0.34)" stroke-width="2" />
            <circle cx="150" cy="150" r="108" fill="none" stroke="rgba(212,175,55,0.18)" stroke-width="1" />
            <g id="compassRoseGroup" transform="rotate(${(-azimuth).toFixed(1)} 150 150)">
              ${ticks}
              <text x="150" y="64" text-anchor="middle" fill="#F0D278" font-size="18" font-weight="700">N</text>
              <text x="242" y="156" text-anchor="middle" fill="#A6A092" font-size="16" font-weight="700">E</text>
              <text x="150" y="250" text-anchor="middle" fill="#A6A092" font-size="16" font-weight="700">S</text>
              <text x="58" y="156" text-anchor="middle" fill="#A6A092" font-size="16" font-weight="700">W</text>
              <g transform="rotate(${bearing.toFixed(1)} 150 150)">
                <polygon points="150,48 136,150 164,150" fill="url(#needleGrad)" />
                <polygon points="150,204 140,150 160,150" fill="rgba(156,122,27,0.55)" />
                <circle cx="150" cy="36" r="10" fill="#000000" stroke="#D4AF37" stroke-width="2.5" />
              </g>
            </g>
            <defs>
              <linearGradient id="needleGrad" x1="0" y1="0" x2="0" y2="1">
                <stop offset="0%" stop-color="#FFE599" />
                <stop offset="100%" stop-color="#D4AF37" />
              </linearGradient>
            </defs>
            <circle cx="150" cy="150" r="10" fill="#D4AF37" />
            <circle cx="150" cy="150" r="4" fill="#000000" />
          </svg>
        </div>

        <p style="font-size:13px;color:var(--text-ivory);text-align:center;line-height:1.5;max-width:360px;">
          ${state.hasLiveCompass
            ? "Hold your phone flat and rotate until the golden needle aligns with the top Kaaba icon."
            : `From ${escapeHtml(state.city.name)}, face <strong>${bearing.toFixed(1)}° (${cardinal})</strong> clockwise from North toward the Holy Kaaba.`}
        </p>

        ${needsIosPerm ? `<button class="btn-primary" id="enableCompassBtn">Enable Live Compass Sensor</button>` : ""}

        ${!state.hasLiveCompass ? `
          <div class="gold-card" style="width:100%;padding:14px;">
            <div class="gold-light" style="font-size:13px;font-weight:700;">Preview Facing Direction: <span id="manualAzLabel">${Math.round(state.manualAzimuth)}°</span></div>
            <div class="muted" style="font-size:11px;margin-top:2px;">No compass sensor active; drag to simulate facing direction.</div>
            <input type="range" id="qiblaSlider" class="audio-slider" min="0" max="360" value="${Math.round(state.manualAzimuth)}" />
          </div>
        ` : ""}

        <button class="btn-outlined" id="qiblaCityBtn">${ICONS.pin}<span>Change City (${escapeHtml(state.city.name)})</span></button>
      </div>
    `;

    document.getElementById("qiblaCityBtn").onclick = openCitySheet;
    const permBtn = document.getElementById("enableCompassBtn");
    if (permBtn) permBtn.onclick = requestIosCompassPermission;
    const slider = document.getElementById("qiblaSlider");
    if (slider) {
      slider.addEventListener("input", e => {
        state.manualAzimuth = Number(e.target.value);
        document.getElementById("manualAzLabel").textContent = `${Math.round(state.manualAzimuth)}°`;
        updateCompassVisual();
      });
    }
  }

  function renderDuain(vp) {
    const filtered = state.duaCategory === "All"
      ? ALL_DUAIN
      : ALL_DUAIN.filter(d => d.category === state.duaCategory);

    vp.innerHTML = `
      ${renderTopBar("Daily Duain", `${ALL_DUAIN.length} Authentic Masnoon Duain with Urdu & Audio`, true)}
      <div class="screen-inner" style="padding-top:10px;gap:12px;">
        <div class="chip-row">
          ${DUA_CATEGORIES.map(c => `<button class="chip ${state.duaCategory === c ? "active" : ""}" data-cat="${escapeHtml(c)}">${escapeHtml(c)}</button>`).join("")}
        </div>
        ${filtered.map(dua => {
          const playing = state.playingDuaId === dua.id;
          return `
            <article class="gold-card ${playing ? "highlighted" : ""}" style="padding:16px;${playing ? "background:var(--gold-container);" : ""}">
              <div style="display:flex;align-items:center;gap:10px;margin-bottom:12px;">
                <div class="ayah-badge">${dua.id}</div>
                <div style="flex:1;min-width:0;">
                  <div style="font-size:15px;font-weight:700;">${escapeHtml(dua.title)}</div>
                  <div style="font-size:11px;color:var(--gold);">${escapeHtml(dua.category)} • ${escapeHtml(dua.reference)}</div>
                </div>
              </div>
              <div class="ayah-arabic" style="font-size:23px;">${escapeHtml(dua.arabic)}</div>
              <div class="gold-divider"></div>
              <div class="ayah-urdu" style="font-size:17px;">${escapeHtml(dua.urdu)}</div>
              <p style="font-size:12px;color:var(--text-ivory);margin-top:8px;">${escapeHtml(dua.englishMeaning)}</p>
              <button class="btn-primary full" data-play-dua="${dua.id}" style="margin-top:12px;min-height:46px;">
                ${playing ? `${ICONS.stop}<span>Stop Audio</span>` : `${ICONS.play}<span>Play Audio</span>`}
              </button>
            </article>
          `;
        }).join("")}
      </div>
    `;

    document.getElementById("topBarBack").onclick = navigateBack;
    vp.querySelectorAll(".chip").forEach(btn => {
      btn.onclick = () => { state.duaCategory = btn.dataset.cat; renderDuain(vp); };
    });
    vp.querySelectorAll("[data-play-dua]").forEach(btn => {
      btn.onclick = () => {
        const dua = ALL_DUAIN.find(d => d.id === Number(btn.dataset.playDua));
        if (dua) toggleSpeakDua(dua);
      };
    });
  }

  function renderTasbeeh(vp) {
    const t = state.tasbeeh;
    const dhikr = DHIKR_OPTIONS[t.selectedDhikrIndex] || DHIKR_OPTIONS[0];
    const progress = Math.min(1, t.count / Math.max(1, t.target));
    const complete = t.count >= t.target;
    const r = 112;
    const circ = 2 * Math.PI * r;
    const dashOffset = circ * (1 - progress);

    vp.innerHTML = `
      ${renderTopBar("Tasbeeh Counter", `Auto-saved • Lifetime total: ${t.lifetimeCount}`, true)}
      <div class="screen-inner" style="align-items:center;gap:14px;">
        <div class="chip-row" style="width:100%;">
          ${DHIKR_OPTIONS.map((d, idx) => `<button class="chip ${idx === t.selectedDhikrIndex ? "active" : ""}" data-dhikr="${idx}">${escapeHtml(d.title)}</button>`).join("")}
        </div>

        <div class="gold-card" style="width:100%;padding:14px 16px;text-align:center;">
          <div class="ar gold-light" style="font-size:28px;line-height:1.5;">${escapeHtml(dhikr.arabic)}</div>
          <div class="ur muted" style="font-size:15px;">${escapeHtml(dhikr.urduMeaning)}</div>
        </div>

        <div class="target-row" style="width:100%;">
          ${[100, 500, 1000].map(val => `<button class="target-btn ${t.target === val ? "active" : ""}" data-target="${val}">Target ${val}</button>`).join("")}
        </div>

        <button class="tasbeeh-circle-btn ${complete ? "complete" : ""}" id="tasbeehBigBtn" aria-label="Tap to count Tasbeeh">
          <svg class="ring" viewBox="0 0 252 252">
            <defs>
              <linearGradient id="goldRingGrad" x1="0" y1="0" x2="1" y2="1">
                <stop offset="0%" stop-color="#9C7A1B" />
                <stop offset="50%" stop-color="#F0D278" />
                <stop offset="100%" stop-color="#D4AF37" />
              </linearGradient>
            </defs>
            <circle cx="126" cy="126" r="${r}" fill="none" stroke="#222222" stroke-width="14" />
            <circle cx="126" cy="126" r="${r}" fill="none" stroke="url(#goldRingGrad)" stroke-width="14" stroke-linecap="round"
              stroke-dasharray="${circ.toFixed(1)}" stroke-dashoffset="${dashOffset.toFixed(1)}" style="transition:stroke-dashoffset 0.25s ease;" />
          </svg>
          <div class="tasbeeh-center">
            <div class="tasbeeh-count">${t.count}</div>
            <div class="muted" style="font-size:16px;margin-top:4px;">/ ${t.target}</div>
            <div style="font-size:11px;font-weight:700;margin-top:6px;color:${complete ? "var(--emerald-bright)" : "var(--gold)"};">
              ${complete ? "Target Complete! MashAllah" : "Tap to count"}
            </div>
          </div>
        </button>

        <div style="display:grid;grid-template-columns:1fr 1.6fr;gap:12px;width:100%;">
          <button class="btn-outlined" id="tasbeehResetBtn">${ICONS.refresh}<span>Reset</span></button>
          <button class="btn-primary" id="tasbeehPlusBtn">${ICONS.plus}<span>+1 Count</span></button>
        </div>

        <p class="muted" style="font-size:12px;text-align:center;">Your count is saved automatically on this device.</p>
      </div>
    `;

    const doIncrement = () => {
      if (navigator.vibrate) navigator.vibrate(15);
      state.tasbeeh.count += 1;
      state.tasbeeh.lifetimeCount += 1;
      saveJson(KEYS.tasbeeh, state.tasbeeh);
      renderTasbeeh(vp);
      const circle = document.getElementById("tasbeehBigBtn");
      if (circle) {
        void circle.offsetWidth;
        circle.classList.add("pulse");
        setTimeout(() => circle.classList.remove("pulse"), 110);
      }
    };

    document.getElementById("topBarBack").onclick = navigateBack;
    document.getElementById("tasbeehBigBtn").onclick = doIncrement;
    document.getElementById("tasbeehPlusBtn").onclick = doIncrement;
    document.getElementById("tasbeehResetBtn").onclick = () => {
      openModal(`
        <h2 class="disp gold-text" style="font-size:20px;">Reset Tasbeeh Count?</h2>
        <p style="font-size:14px;color:var(--text-ivory);line-height:1.5;">
          This will reset your current count (${state.tasbeeh.count}) back to 0. Your lifetime total (${state.tasbeeh.lifetimeCount}) will remain saved.
        </p>
        <div style="display:flex;justify-content:flex-end;gap:10px;margin-top:6px;">
          <button class="btn-outlined sm" id="cancelResetBtn" style="border-color:var(--gold-border-subtle);color:var(--text-muted);">Cancel</button>
          <button class="btn-primary sm" id="confirmResetBtn" style="min-height:40px;padding:8px 16px;font-size:13px;">Reset</button>
        </div>
      `);
      document.getElementById("cancelResetBtn").onclick = closeModal;
      document.getElementById("confirmResetBtn").onclick = () => {
        state.tasbeeh.count = 0;
        saveJson(KEYS.tasbeeh, state.tasbeeh);
        closeModal();
        renderTasbeeh(vp);
      };
    };

    vp.querySelectorAll("[data-dhikr]").forEach(btn => {
      btn.onclick = () => {
        state.tasbeeh.selectedDhikrIndex = Number(btn.dataset.dhikr);
        saveJson(KEYS.tasbeeh, state.tasbeeh);
        renderTasbeeh(vp);
      };
    });
    vp.querySelectorAll("[data-target]").forEach(btn => {
      btn.onclick = () => {
        state.tasbeeh.target = Number(btn.dataset.target);
        saveJson(KEYS.tasbeeh, state.tasbeeh);
        renderTasbeeh(vp);
      };
    });
  }

  function renderBasriAcademy(vp) {
    vp.innerHTML = `
      ${renderTopBar("Basri Academy", "Online Quran • Arabic • Islamic Studies", true)}
      <div class="screen-inner">
        <div class="academy-banner">
          <img src="./assets/img_basri_academy_banner.jpg" alt="Basri Academy Banner" />
          <div class="overlay"></div>
          <div class="content">
            <div class="ar gold-light" style="font-size:22px;">أكاديمية بصري للقرآن</div>
            <div class="disp gold-text" style="font-size:24px;font-weight:700;margin-top:2px;">Basri Academy</div>
            <div style="font-size:12px;color:var(--text-ivory);margin-top:4px;line-height:1.4;">1-on-1 Live Classes • Kids &amp; Adults<br/>Qualified Scholars • WhatsApp Support</div>
          </div>
        </div>

        <div class="section-label">COURSES OFFERED</div>
        ${ACADEMY_COURSES.map(c => `
          <div class="gold-card clickable ${state.selectedCourse === c.title ? "highlighted" : ""}" data-select-course="${escapeHtml(c.title)}" style="padding:16px;">
            <div style="display:flex;align-items:center;justify-content:space-between;gap:8px;">
              <div style="display:flex;align-items:center;gap:10px;">
                <div style="width:38px;height:38px;border-radius:10px;background:var(--gold-container);color:var(--gold);display:flex;align-items:center;justify-content:center;">${ICONS.school}</div>
                <strong style="font-size:16px;">${escapeHtml(c.title)}</strong>
              </div>
              <span class="ar gold-light" style="font-size:17px;">${escapeHtml(c.arabicTitle)}</span>
            </div>
            <p style="font-size:13px;color:var(--text-ivory);margin:8px 0;line-height:1.45;">${escapeHtml(c.description)}</p>
            <div class="gold-light" style="font-size:11px;font-weight:600;">${escapeHtml(c.duration)} • ${escapeHtml(c.schedule)}</div>
          </div>
        `).join("")}

        <div class="section-label">FACULTY &amp; TEACHERS</div>
        ${TEACHERS.map(t => `
          <div class="gold-card" style="padding:14px;display:flex;align-items:center;gap:12px;">
            <div style="width:48px;height:48px;border-radius:50%;background:var(--gold-container);border:1px solid var(--gold-border);color:var(--gold);display:flex;align-items:center;justify-content:center;flex-shrink:0;">${ICONS.person}</div>
            <div>
              <div class="gold-light" style="font-size:15px;font-weight:700;">${escapeHtml(t.name)}</div>
              <div style="font-size:12px;color:var(--text-white);margin-top:1px;">${escapeHtml(t.role)}</div>
              <div class="muted" style="font-size:11px;margin-top:2px;">${escapeHtml(t.experience)} • ${escapeHtml(t.languages)}</div>
            </div>
          </div>
        `).join("")}

        <form id="admissionForm" class="gold-card highlighted" style="padding:18px;display:flex;flex-direction:column;gap:12px;">
          <h2 class="disp gold-text" style="font-size:20px;">Admission Form</h2>
          <p class="muted" style="font-size:12px;line-height:1.4;">Fill your details below to enroll in Basri Academy. Our team will contact you on WhatsApp.</p>

          <div class="field-group">
            <label class="field-label" for="studentName">Student Name</label>
            <input id="studentName" type="text" class="gold-input" placeholder="Enter full name" />
          </div>
          <div class="field-group">
            <label class="field-label" for="fatherName">Father Name</label>
            <input id="fatherName" type="text" class="gold-input" placeholder="Enter father's name" />
          </div>
          <div style="display:grid;grid-template-columns:0.4fr 0.6fr;gap:10px;">
            <div class="field-group">
              <label class="field-label" for="studentAge">Age</label>
              <input id="studentAge" type="number" min="3" max="120" class="gold-input" placeholder="e.g. 12" />
            </div>
            <div class="field-group">
              <label class="field-label" for="studentWa">WhatsApp Number</label>
              <input id="studentWa" type="tel" class="gold-input" placeholder="03XX-XXXXXXX" />
            </div>
          </div>
          <div class="field-group">
            <span class="field-label">Select Course</span>
            <div class="chip-row">
              ${["Quran", "Arabic", "Islamic Studies"].map(c => `<button type="button" class="chip ${state.selectedCourse === c ? "active" : ""}" data-form-course="${escapeHtml(c)}">${escapeHtml(c)}</button>`).join("")}
            </div>
          </div>
          <div id="formError" class="error-text" style="display:none;"></div>
          <button type="submit" class="btn-primary full">Submit Admission Form</button>
          <button type="button" id="academyPlansLink" style="text-align:left;padding:12px 14px;border-radius:14px;background:var(--gold-container);border:1px solid var(--gold-border-subtle);color:var(--gold-light);font-size:13px;font-weight:600;">
            View Subscription Plans (Student $1/mo • Teacher $5/Lifetime) →
          </button>
        </form>

        ${state.enrollments.length > 0 ? `
          <div class="section-label">SAVED SUBMISSIONS (${state.enrollments.length})</div>
          ${state.enrollments.slice(0, 3).map(r => `
            <div class="gold-card" style="padding:14px;display:flex;align-items:center;gap:10px;">
              <span style="color:var(--emerald);display:flex;">${ICONS.checkCircle}</span>
              <div>
                <div style="font-size:14px;font-weight:700;">${escapeHtml(r.studentName)} • ${escapeHtml(r.course)}</div>
                <div class="muted" style="font-size:12px;">S/O ${escapeHtml(r.fatherName)} • Age ${escapeHtml(r.age)} • ${escapeHtml(r.whatsappNumber)}</div>
              </div>
            </div>
          `).join("")}
        ` : ""}
      </div>
    `;

    document.getElementById("topBarBack").onclick = navigateBack;
    document.getElementById("academyPlansLink").onclick = () => navigateTo({ type: "plans" });

    vp.querySelectorAll("[data-select-course]").forEach(card => {
      card.onclick = () => {
        state.selectedCourse = card.dataset.selectCourse;
        renderBasriAcademy(vp);
      };
    });
    vp.querySelectorAll("[data-form-course]").forEach(chip => {
      chip.onclick = () => {
        state.selectedCourse = chip.dataset.formCourse;
        vp.querySelectorAll("[data-form-course]").forEach(x => x.classList.toggle("active", x.dataset.formCourse === state.selectedCourse));
      };
    });

    document.getElementById("admissionForm").addEventListener("submit", e => {
      e.preventDefault();
      const sName = document.getElementById("studentName").value.trim();
      const fName = document.getElementById("fatherName").value.trim();
      const age = document.getElementById("studentAge").value.trim();
      const wa = document.getElementById("studentWa").value.trim();
      const errEl = document.getElementById("formError");

      let err = null;
      if (!sName) err = "Please enter Student Name.";
      else if (!fName) err = "Please enter Father Name.";
      else if (!age) err = "Please enter Student Age.";
      else if (wa.length < 7) err = "Please enter a valid WhatsApp Number.";

      if (err) {
        errEl.textContent = err;
        errEl.style.display = "block";
        return;
      }
      errEl.style.display = "none";

      const rec = {
        studentName: sName,
        fatherName: fName,
        age,
        whatsappNumber: wa,
        course: state.selectedCourse,
        timestampMillis: Date.now()
      };
      state.enrollments.unshift(rec);
      state.enrollments = state.enrollments.slice(0, 20);
      saveJson(KEYS.enrollments, state.enrollments);
      renderBasriAcademy(vp);

      openModal(`
        <div style="text-align:center;color:var(--emerald);">${ICONS.checkCircle.replace('width="20" height="20"', 'width="44" height="44"')}</div>
        <h2 class="disp gold-text" style="font-size:20px;text-align:center;">Form Submitted</h2>
        <p style="font-size:14px;color:var(--text-white);text-align:center;">Form Submitted — Basri Academy will contact on WhatsApp.</p>
        <div style="background:var(--card-elevated);border-radius:12px;padding:12px;font-size:12px;color:var(--gold-light);line-height:1.6;">
          Student: ${escapeHtml(rec.studentName)}<br/>
          Father: ${escapeHtml(rec.fatherName)}<br/>
          Age: ${escapeHtml(rec.age)}<br/>
          Course: ${escapeHtml(rec.course)}<br/>
          WhatsApp: ${escapeHtml(rec.whatsappNumber)}
        </div>
        <div style="display:flex;gap:10px;margin-top:4px;">
          <button class="btn-outlined" id="doneModalBtn" style="flex:1;">Done</button>
          <button class="btn-primary whatsapp" id="waModalBtn" style="flex:1.5;">${ICONS.chat}<span>Open WhatsApp</span></button>
        </div>
      `);
      document.getElementById("doneModalBtn").onclick = closeModal;
      document.getElementById("waModalBtn").onclick = () => {
        const msg = `Assalam-o-Alaikum Basri Academy! I submitted the admission form.\nStudent: ${rec.studentName}\nFather: ${rec.fatherName}\nAge: ${rec.age}\nCourse: ${rec.course}\nWhatsApp: ${rec.whatsappNumber}`;
        openWhatsApp(msg);
        closeModal();
      };
    });
  }

  function renderPlans(vp) {
    vp.innerHTML = `
      ${renderTopBar("Subscription Plans", "Support Quran Pak & unlock full access", true)}
      <div class="screen-inner" style="gap:16px;">
        <div style="text-align:center;padding:4px 6px;">
          <h2 class="disp gold-light" style="font-size:24px;">Choose Your Plan</h2>
          <p class="muted" style="font-size:13px;margin-top:6px;line-height:1.5;">
            Simple, transparent pricing with JazzCash, Easypaisa, Pakistan Bank Transfer &amp; International payments.
          </p>
        </div>

        ${PLANS.map(p => {
          const featured = p.id === "teacher";
          return `
            <div class="plan-card ${featured ? "featured" : ""}">
              <div style="display:flex;align-items:center;justify-content:space-between;gap:8px;">
                <div style="display:flex;align-items:center;gap:8px;">
                  <span class="gold-text" style="display:flex;">${ICONS.star}</span>
                  <span class="disp gold-light" style="font-size:20px;font-weight:600;">${escapeHtml(p.name)}</span>
                </div>
                ${p.badge ? `<span class="plan-badge">${escapeHtml(p.badge)}</span>` : ""}
              </div>
              <div class="plan-price-row">
                <span class="plan-price">${escapeHtml(p.price)}</span>
                <span class="gold-text" style="font-size:16px;font-weight:600;">${escapeHtml(p.billingCycle)}</span>
              </div>
              <div style="display:flex;flex-direction:column;gap:8px;">
                ${p.features.map(f => `<div class="plan-feature">${ICONS.checkCircle}<span>${escapeHtml(f)}</span></div>`).join("")}
              </div>
              <button class="btn-primary full" data-subscribe="${escapeHtml(p.id)}" style="margin-top:4px;">Subscribe</button>
            </div>
          `;
        }).join("")}

        <p class="muted" style="font-size:12px;text-align:center;line-height:1.45;">
          After clicking Subscribe, you will choose JazzCash / Easypaisa, Bank Transfer (UBL), or International Payment and confirm via WhatsApp.
        </p>
      </div>
    `;

    document.getElementById("topBarBack").onclick = navigateBack;
    vp.querySelectorAll("[data-subscribe]").forEach(btn => {
      btn.onclick = () => {
        const plan = PLANS.find(p => p.id === btn.dataset.subscribe) || PLANS[0];
        navigateTo({ type: "payment", plan });
      };
    });
  }

  function renderPayment(vp, plan) {
    const methodLabel = state.paymentTab === 0
      ? "JazzCash / Easypaisa Pakistan"
      : state.paymentTab === 1
        ? "Bank Transfer Pakistan (UBL)"
        : "International Payment (Wise / Remitly / Bank)";
    const proofMsg = `Assalam-o-Alaikum! I have paid for the Quran Pak ${plan.name} (${plan.price} ${plan.billingCycle}) via ${methodLabel}. Please verify my payment screenshot.`;

    const copyRow = (label, value, id) => `
      <div class="detail-row">
        <div style="min-width:0;flex:1;">
          <div class="detail-row-label">${escapeHtml(label)}</div>
          <div class="detail-row-val">${escapeHtml(value)}</div>
        </div>
        <button class="btn-outlined sm" data-copy-label="${escapeHtml(label)}" data-copy-val="${escapeHtml(value)}" id="${id}">
          ${ICONS.copy}<span>COPY</span>
        </button>
      </div>
    `;

    let tabBody = "";
    if (state.paymentTab === 0) {
      tabBody = `
        <div class="gold-card bordered" style="padding:18px;display:flex;flex-direction:column;gap:12px;">
          <div style="display:flex;align-items:center;gap:10px;color:var(--gold);">
            ${ICONS.phone}
            <strong class="gold-light" style="font-size:18px;">JazzCash / Easypaisa</strong>
          </div>
          ${copyRow("Account Title", APP_PAYMENT_CONFIG.walletAccountTitle, "copyWalletTitle")}
          ${copyRow("JazzCash Number", APP_PAYMENT_CONFIG.jazzcashNumber, "copyJazz")}
          ${copyRow("Easypaisa Number", APP_PAYMENT_CONFIG.easypaisaNumber, "copyEasy")}
          <div style="background:var(--card-elevated);border:1px solid var(--gold-border-subtle);border-radius:14px;padding:14px;text-align:center;">
            <div class="gold-light" style="font-size:13px;font-weight:700;">Payment bhejne ke baad screenshot WhatsApp par bhejein</div>
            <div style="font-size:12px;color:var(--text-ivory);margin-top:4px;">WhatsApp: ${APP_PAYMENT_CONFIG.whatsappDisplayNumber}</div>
          </div>
          <button class="btn-primary full" id="payWaBtn">${ICONS.chat}<span>Open WhatsApp (${APP_PAYMENT_CONFIG.whatsappDisplayNumber})</span></button>
        </div>
      `;
    } else if (state.paymentTab === 1) {
      tabBody = `
        <div class="gold-card bordered" style="padding:18px;display:flex;flex-direction:column;gap:12px;">
          <div style="display:flex;align-items:center;gap:10px;color:var(--gold);">
            ${ICONS.bank}
            <strong class="gold-light" style="font-size:18px;">Bank Transfer</strong>
          </div>
          <div class="detail-row">
            <div>
              <div class="detail-row-label">Bank Name</div>
              <div class="detail-row-val">${escapeHtml(APP_PAYMENT_CONFIG.bankName)}</div>
            </div>
          </div>
          ${copyRow("Account Title", APP_PAYMENT_CONFIG.accountTitle, "copyBankTitle")}
          ${copyRow("Account Number", APP_PAYMENT_CONFIG.accountNumber, "copyBankAcc")}
          ${copyRow("IBAN", APP_PAYMENT_CONFIG.iban, "copyBankIban")}
          <div class="gold-light" style="font-size:12px;text-align:center;">Payment bhejne ke baad screenshot WhatsApp par bhejein</div>
          <button class="btn-primary full" id="payWaBtn">${ICONS.chat}<span>I Have Paid - Send Proof on WhatsApp</span></button>
        </div>
      `;
    } else {
      tabBody = `
        <div class="gold-card bordered" style="padding:18px;display:flex;flex-direction:column;gap:12px;">
          <div style="display:flex;align-items:center;gap:10px;color:var(--gold);">
            ${ICONS.globe}
            <strong class="gold-light" style="font-size:18px;">International Payment</strong>
          </div>
          <div style="background:var(--card-elevated);border:1px solid var(--gold-border-subtle);border-radius:12px;padding:12px;text-align:center;color:var(--gold-light);font-size:13px;font-weight:600;">
            Send via Wise, Remitly or Bank Transfer
          </div>
          <div class="detail-row">
            <div>
              <div class="detail-row-label">Bank Name</div>
              <div class="detail-row-val">${escapeHtml(APP_PAYMENT_CONFIG.bankName)}</div>
            </div>
          </div>
          ${copyRow("Account Title", APP_PAYMENT_CONFIG.accountTitle, "copyIntlTitle")}
          ${copyRow("Account Number", APP_PAYMENT_CONFIG.accountNumber, "copyIntlAcc")}
          <div class="detail-row">
            <div style="min-width:0;flex:1;">
              <div class="detail-row-label">SWIFT Code</div>
              <div class="detail-row-val">${escapeHtml(APP_PAYMENT_CONFIG.swiftNote)}</div>
            </div>
            <button class="btn-outlined sm" id="reqSwiftBtn">${ICONS.chat}<span>WhatsApp</span></button>
          </div>
          ${copyRow("IBAN", APP_PAYMENT_CONFIG.iban, "copyIntlIban")}
          <button class="btn-primary full" id="payWaBtn">${ICONS.chat}<span>I Have Paid - Send Proof on WhatsApp</span></button>
        </div>
      `;
    }

    vp.innerHTML = `
      ${renderTopBar("Payment Details", `${plan.name} • ${plan.price} ${plan.billingCycle}`, true)}
      <div class="payment-tabs">
        ${["JazzCash / Easy", "Bank Pakistan", "International"].map((label, idx) => `
          <button class="payment-tab ${state.paymentTab === idx ? "active" : ""}" data-ptab="${idx}">${label}</button>
        `).join("")}
      </div>
      <div class="screen-inner">
        <div class="gold-card highlighted" style="background:var(--gold-container);padding:16px;display:flex;align-items:center;justify-content:space-between;gap:10px;">
          <div>
            <div style="font-size:10px;letter-spacing:1.2px;color:var(--gold);font-weight:700;">SELECTED PLAN</div>
            <div class="disp" style="font-size:19px;font-weight:600;margin-top:2px;">${escapeHtml(plan.name)}</div>
          </div>
          <div class="gold-light" style="font-size:18px;font-weight:700;">${escapeHtml(plan.price)} ${escapeHtml(plan.billingCycle)}</div>
        </div>
        ${tabBody}
      </div>
    `;

    document.getElementById("topBarBack").onclick = navigateBack;
    vp.querySelectorAll("[data-ptab]").forEach(btn => {
      btn.onclick = () => { state.paymentTab = Number(btn.dataset.ptab); renderPayment(vp, plan); };
    });
    vp.querySelectorAll("[data-copy-val]").forEach(btn => {
      btn.onclick = () => copyToClipboard(btn.dataset.copyLabel, btn.dataset.copyVal);
    });
    const waBtn = document.getElementById("payWaBtn");
    if (waBtn) waBtn.onclick = () => openWhatsApp(proofMsg);
    const swiftBtn = document.getElementById("reqSwiftBtn");
    if (swiftBtn) {
      swiftBtn.onclick = () => openWhatsApp(`Assalam-o-Alaikum! Please send your UBL SWIFT Code and IBAN for international payment (${plan.name}).`);
    }
  }

  function renderMore(vp) {
    const row = (id, title, sub, icon) => `
      <div class="gold-card clickable" id="${id}">
        <div class="more-row">
          <div class="more-icon-box">${icon}</div>
          <div style="flex:1;min-width:0;">
            <div style="font-size:15px;font-weight:700;">${escapeHtml(title)}</div>
            <div class="muted" style="font-size:12px;margin-top:1px;">${escapeHtml(sub)}</div>
          </div>
          <span class="gold-light" style="display:flex;">${ICONS.chevronRight}</span>
        </div>
      </div>
    `;

    vp.innerHTML = `
      ${renderTopBar("More", "Duain, Tasbeeh, Basri Academy & Settings", false)}
      <div class="screen-inner" style="gap:10px;">
        <div class="section-label">ISLAMIC ESSENTIALS</div>
        ${row("moreDuain", "Daily Duain (24+)", "Masnoon Duain with Arabic, Urdu & Audio", ICONS.duaHands)}
        ${row("moreTasbeeh", "Tasbeeh Counter", "Digital golden counter with targets 100 / 500 / 1000", ICONS.tasbeeh)}

        <div class="section-label">ACADEMY &amp; SUBSCRIPTIONS</div>
        ${row("moreAcademy", "Basri Academy", "Courses, Teachers & Student Admission Form", ICONS.school)}
        ${row("morePlans", "Subscription Plans", "Student $1/Month • Teacher $5/Lifetime", ICONS.sparkle)}
        ${row("morePayment", "Payment Details", "JazzCash, UBL Bank Transfer & International", ICONS.payment)}

        <div class="section-label">SETTINGS &amp; SUPPORT</div>
        ${row("moreCity", "Change City", `Current: ${state.city.name}, ${state.city.region}, ${state.city.country}`, ICONS.pin)}
        ${row("moreWa", "WhatsApp Support", `Contact Basri Academy (${APP_PAYMENT_CONFIG.whatsappDisplayNumber})`, ICONS.chat)}
        ${row("moreInstall", "Install / Add to Home Screen", "Install Quran Pak app on Android, iPhone & Desktop", ICONS.install)}
        ${row("moreShare", "Share Quran Pak", "Invite family & friends to read and learn", ICONS.share)}

        <p class="muted" style="font-size:12px;padding:6px 4px;">Quran Pak v1.0 PWA • Default Location: Jhelum, Punjab, Pakistan</p>
      </div>
    `;

    document.getElementById("moreDuain").onclick = () => navigateTo({ type: "duain" });
    document.getElementById("moreTasbeeh").onclick = () => navigateTo({ type: "tasbeeh" });
    document.getElementById("moreAcademy").onclick = () => navigateTo({ type: "academy" });
    document.getElementById("morePlans").onclick = () => navigateTo({ type: "plans" });
    document.getElementById("morePayment").onclick = () => navigateTo({ type: "payment", plan: PLANS[0] });
    document.getElementById("moreCity").onclick = openCitySheet;
    document.getElementById("moreWa").onclick = () => openWhatsApp("Assalam-o-Alaikum! I am contacting you from the Quran Pak app.");
    document.getElementById("moreShare").onclick = shareApp;
    document.getElementById("moreInstall").onclick = openInstallGuide;
  }

  function openInstallGuide() {
    const canPrompt = Boolean(state.deferredInstallPrompt);
    openModal(`
      <h2 class="disp gold-text" style="font-size:20px;">Add to Home Screen</h2>
      ${canPrompt ? `<button class="btn-primary full" id="pwaPromptBtn">${ICONS.install}<span>Install Quran Pak Now</span></button>` : ""}
      <p style="font-size:13px;color:var(--text-ivory);line-height:1.5;">
        <strong>Android (Chrome):</strong> Tap the menu (⋮) → Select <em>"Install app"</em> or <em>"Add to Home screen"</em>.
      </p>
      <p style="font-size:13px;color:var(--text-ivory);line-height:1.5;">
        <strong>iPhone / iPad (Safari):</strong> Tap the Share button → Select <em>"Add to Home Screen"</em> → Tap <em>"Add"</em> for the full-screen Golden icon.
      </p>
      <button class="btn-outlined full" id="closeInstallBtn">Got It</button>
    `);
    document.getElementById("closeInstallBtn").onclick = closeModal;
    const promptBtn = document.getElementById("pwaPromptBtn");
    if (promptBtn && state.deferredInstallPrompt) {
      promptBtn.onclick = async () => {
        state.deferredInstallPrompt.prompt();
        await state.deferredInstallPrompt.userChoice;
        state.deferredInstallPrompt = null;
        closeModal();
      };
    }
  }

  // ==================== CITY SELECTOR SHEET ====================
  const citySheet = document.getElementById("citySheet");
  const citySearchInput = document.getElementById("citySearchInput");
  const cityListEl = document.getElementById("cityList");

  function openCitySheet() {
    citySearchInput.value = "";
    renderCityList("");
    citySheet.classList.remove("hidden");
  }

  function closeCitySheet() {
    citySheet.classList.add("hidden");
  }

  function renderCityList(query) {
    const q = query.trim().toLowerCase();
    const list = !q
      ? CITIES
      : CITIES.filter(c =>
          c.name.toLowerCase().includes(q) ||
          c.region.toLowerCase().includes(q) ||
          c.country.toLowerCase().includes(q)
        );
    cityListEl.innerHTML = list.map(c => {
      const sel = c.id === state.city.id;
      return `
        <button class="city-item ${sel ? "selected" : ""}" data-city="${escapeHtml(c.id)}">
          <span style="color:${sel ? "var(--gold)" : "var(--text-muted)"};display:flex;">${ICONS.pin}</span>
          <div style="flex:1;min-width:0;">
            <div style="font-size:15px;font-weight:600;color:${sel ? "var(--gold-light)" : "var(--text-white)"};">${escapeHtml(c.name)}</div>
            <div class="muted" style="font-size:12px;">${escapeHtml(c.region)}, ${escapeHtml(c.country)}</div>
          </div>
          ${sel ? `<span class="gold-text" style="display:flex;">${ICONS.checkCircle}</span>` : ""}
        </button>
      `;
    }).join("");

    cityListEl.querySelectorAll("[data-city]").forEach(btn => {
      btn.onclick = () => {
        state.city = findCityById(btn.dataset.city);
        localStorage.setItem(KEYS.cityId, state.city.id);
        closeCitySheet();
        showToast(`City updated to ${state.city.name}`);
        render();
      };
    });
  }

  citySearchInput.addEventListener("input", e => renderCityList(e.target.value));
  document.getElementById("closeCitySheet").onclick = closeCitySheet;
  citySheet.addEventListener("click", e => { if (e.target === citySheet) closeCitySheet(); });

  // ==================== GENERIC MODAL ====================
  const modalOverlay = document.getElementById("modalOverlay");
  const modalContent = document.getElementById("modalContent");

  function openModal(html) {
    modalContent.innerHTML = html;
    modalOverlay.classList.remove("hidden");
  }

  function closeModal() {
    modalOverlay.classList.add("hidden");
    modalContent.innerHTML = "";
  }

  modalOverlay.addEventListener("click", e => { if (e.target === modalOverlay) closeModal(); });

  // ==================== MASTER RENDER ====================
  function render() {
    updateBottomNav();
    const vp = document.getElementById("viewport");
    const dest = currentDest();
    if (dest.type === "tab") {
      if (dest.tab === "home") renderHome(vp);
      else if (dest.tab === "quran") renderQuranList(vp);
      else if (dest.tab === "namaz") renderNamaz(vp);
      else if (dest.tab === "qibla") renderQibla(vp);
      else if (dest.tab === "more") renderMore(vp);
    } else if (dest.type === "surah") {
      renderSurahDetail(vp, dest.surahNumber);
    } else if (dest.type === "duain") {
      renderDuain(vp);
    } else if (dest.type === "tasbeeh") {
      renderTasbeeh(vp);
    } else if (dest.type === "academy") {
      renderBasriAcademy(vp);
    } else if (dest.type === "plans") {
      renderPlans(vp);
    } else if (dest.type === "payment") {
      renderPayment(vp, dest.plan);
    }
  }

  // ==================== LIVE 1-SECOND CLOCK TICKER ====================
  setInterval(() => {
    const dest = currentDest();
    if (dest.type !== "tab") return;
    if (dest.tab !== "home" && dest.tab !== "namaz") return;
    const snap = getPrayerSnapshot();
    const cd = document.getElementById("liveCountdown");
    if (cd) cd.textContent = snap.countdown;
    const hij = document.getElementById("liveHijri");
    if (hij) hij.textContent = snap.hijri.formatted;
    const greg = document.getElementById("liveGreg");
    if (greg) greg.textContent = snap.gregorian;
    const nextName = document.getElementById("liveNextName");
    if (nextName) nextName.textContent = snap.next.name;
    const nextTime = document.getElementById("liveNextTime");
    if (nextTime) nextTime.textContent = snap.next.formattedTime;
    const sub = document.getElementById("homeNamazSub");
    if (sub) sub.textContent = `${snap.next.name} at ${snap.next.formattedTime}`;
    const nTitle = document.getElementById("namazNextTitle");
    if (nTitle) nTitle.textContent = `${snap.next.name} • ${snap.next.formattedTime}`;
  }, 1000);

  // ==================== INITIALIZATION ====================
  document.getElementById("bottomNav").querySelectorAll(".nav-item").forEach(btn => {
    btn.onclick = () => navigateToTab(btn.dataset.tab);
  });

  // PWA Install event
  window.addEventListener("beforeinstallprompt", e => {
    e.preventDefault();
    state.deferredInstallPrompt = e;
  });

  // Handle shortcut query params (?tab=quran / ?tab=namaz)
  const params = new URLSearchParams(window.location.search);
  const startTab = params.get("tab");
  if (["home", "quran", "namaz", "qibla", "more"].includes(startTab)) {
    state.backStack = [{ type: "tab", tab: startTab }];
  }

  // Register Service Worker for offline PWA
  if ("serviceWorker" in navigator) {
    window.addEventListener("load", () => {
      navigator.serviceWorker.register("./sw.js").catch(() => {});
    });
  }

  render();

  // Smooth Splash fade-out
  setTimeout(() => {
    const splash = document.getElementById("splash");
    if (splash) splash.classList.add("hidden");
  }, 1150);
})();
