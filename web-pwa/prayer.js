// Quran Pak PWA — Prayer Times, Hijri Date, and Qibla Calculator
// Direct port of PrayerCalculator.kt (University of Islamic Sciences, Karachi)

const PrayerCalculator = (function () {
  const KAABA_LAT = 21.422487;
  const KAABA_LNG = 39.826206;

  const HIJRI_MONTHS = [
    "Muharram", "Safar", "Rabi' al-Awwal", "Rabi' al-Thani",
    "Jumada al-Ula", "Jumada al-Akhirah", "Rajab", "Sha'ban",
    "Ramadan", "Shawwal", "Dhul Qa'dah", "Dhul Hijjah"
  ];

  const toRad = d => (d * Math.PI) / 180;
  const toDeg = r => (r * 180) / Math.PI;
  const sinDeg = d => Math.sin(toRad(d));
  const cosDeg = d => Math.cos(toRad(d));
  const tanDeg = d => Math.tan(toRad(d));
  const asinDeg = x => toDeg(Math.asin(x));
  const acosDeg = x => toDeg(Math.acos(x));
  const atan2Deg = (y, x) => toDeg(Math.atan2(y, x));

  function fixAngle(a) {
    const res = a - 360.0 * Math.floor(a / 360.0);
    return res < 0 ? res + 360.0 : res;
  }

  function fixHour(h) {
    const res = h - 24.0 * Math.floor(h / 24.0);
    return res < 0 ? res + 24.0 : res;
  }

  function julianDate(year, month, day) {
    let y = year;
    let m = month;
    if (m <= 2) {
      y -= 1;
      m += 12;
    }
    const a = Math.floor(y / 100.0);
    const b = 2 - a + Math.floor(a / 4.0);
    return Math.floor(365.25 * (y + 4716)) + Math.floor(30.6001 * (m + 1)) + day + b - 1524.5;
  }

  function sunPosition(jd) {
    const d = jd - 2451545.0;
    const g = fixAngle(357.529 + 0.98560028 * d);
    const q = fixAngle(280.459 + 0.98564736 * d);
    const l = fixAngle(q + 1.915 * sinDeg(g) + 0.020 * sinDeg(2 * g));
    const e = 23.439 - 0.00000036 * d;
    const ra = atan2Deg(cosDeg(e) * sinDeg(l), cosDeg(l)) / 15.0;
    const eqTime = q / 15.0 - fixHour(ra);
    const decl = asinDeg(sinDeg(e) * sinDeg(l));
    return { decl, eqTime };
  }

  function hourAngleOffset(angle, lat, decl) {
    let cosVal = (-sinDeg(angle) - sinDeg(lat) * sinDeg(decl)) / (cosDeg(lat) * cosDeg(decl));
    cosVal = Math.max(-1, Math.min(1, cosVal));
    return acosDeg(cosVal) / 15.0;
  }

  function asrHourAngleOffset(factor, lat, decl) {
    const angle = -toDeg(Math.atan(1.0 / (factor + tanDeg(Math.abs(lat - decl)))));
    return hourAngleOffset(angle, lat, decl);
  }

  function calculateQiblaBearing(latitude, longitude) {
    const phiK = toRad(KAABA_LAT);
    const lambdaK = toRad(KAABA_LNG);
    const phi = toRad(latitude);
    const lambda = toRad(longitude);
    const dLambda = lambdaK - lambda;
    const y = Math.sin(dLambda);
    const x = Math.cos(phi) * Math.tan(phiK) - Math.sin(phi) * Math.cos(dLambda);
    const deg = toDeg(Math.atan2(y, x));
    return (deg + 360.0) % 360.0;
  }

  function bearingToCardinal(degrees) {
    const dirs = ["N", "NNE", "NE", "ENE", "E", "ESE", "SE", "SSE", "S", "SSW", "SW", "WSW", "W", "WNW", "NW", "NNW"];
    const index = Math.floor(((degrees + 11.25) % 360.0) / 22.5);
    return dirs[Math.max(0, Math.min(dirs.length - 1, index))];
  }

  function distanceToKaabaKm(latitude, longitude) {
    const r = 6371.0;
    const dLat = toRad(KAABA_LAT - latitude);
    const dLon = toRad(KAABA_LNG - longitude);
    const a =
      Math.sin(dLat / 2) * Math.sin(dLat / 2) +
      Math.cos(toRad(latitude)) * Math.cos(toRad(KAABA_LAT)) *
      Math.sin(dLon / 2) * Math.sin(dLon / 2);
    const c = 2 * Math.atan2(Math.sqrt(a), Math.sqrt(1 - a));
    return Math.floor(r * c);
  }

  function getHijriDate(nowMillis = Date.now()) {
    const dt = new Date(nowMillis);
    const day = dt.getDate();
    const month = dt.getMonth() + 1;
    const year = dt.getFullYear();

    const jd = Math.floor(julianDate(year, month, day));
    const l = jd - 1948440 + 10632;
    const n = Math.floor((l - 1) / 10631);
    const l2 = l - 10631 * n + 354;
    const j =
      Math.floor((10985 - l2) / 5316) * Math.floor((50 * l2) / 17719) +
      Math.floor(l2 / 5670) * Math.floor((43 * l2) / 15238);
    const l3 =
      l2 -
      Math.floor((30 - j) / 15) * Math.floor((17719 * j) / 50) -
      Math.floor(j / 16) * Math.floor((15238 * j) / 43) +
      29;
    const hMonth = Math.max(1, Math.min(12, Math.floor((24 * l3) / 709)));
    const hDay = Math.max(1, Math.min(30, l3 - Math.floor((709 * hMonth) / 24)));
    const hYear = 30 * n + j - 30;
    const monthName = HIJRI_MONTHS[hMonth - 1];

    return {
      day: hDay,
      monthNumber: hMonth,
      monthName,
      year: hYear,
      formatted: `${hDay} ${monthName} ${hYear} AH`
    };
  }

  function formatGregorianDate(nowMillis = Date.now()) {
    const dt = new Date(nowMillis);
    return dt.toLocaleDateString("en-US", {
      weekday: "long",
      day: "numeric",
      month: "long",
      year: "numeric"
    });
  }

  function formatTime12h(utcMillis, tzOffsetMs) {
    const d = new Date(utcMillis + tzOffsetMs);
    let h = d.getUTCHours();
    const m = d.getUTCMinutes();
    const ampm = h >= 12 ? "PM" : "AM";
    h = h % 12;
    if (h === 0) h = 12;
    return `${String(h).padStart(2, "0")}:${String(m).padStart(2, "0")} ${ampm}`;
  }

  function calculatePrayerTimes(city, nowMillis = Date.now(), hanafiAsr = true) {
    const tzOffsetMs = Math.round(city.utcOffsetHours * 3600000);
    const localDt = new Date(nowMillis + tzOffsetMs);
    const year = localDt.getUTCFullYear();
    const month = localDt.getUTCMonth() + 1;
    const day = localDt.getUTCDate();

    const jd = julianDate(year, month, day) - city.longitude / (15.0 * 24.0);
    const { decl, eqTime } = sunPosition(jd);

    const noon = fixHour(12.0 + city.utcOffsetHours - city.longitude / 15.0 - eqTime);
    const fajrAngle = 18.0;
    const ishaAngle = 18.0;
    const sunriseAngle = 0.833;

    const fajrHours = noon - hourAngleOffset(fajrAngle, city.latitude, decl);
    const sunriseHours = noon - hourAngleOffset(sunriseAngle, city.latitude, decl);
    const dhuhrHours = noon + 2.0 / 60.0;
    const asrFactor = hanafiAsr ? 2.0 : 1.0;
    const asrHours = noon + asrHourAngleOffset(asrFactor, city.latitude, decl);
    const maghribHours = noon + hourAngleOffset(sunriseAngle, city.latitude, decl);
    const ishaHours = noon + hourAngleOffset(ishaAngle, city.latitude, decl);

    const cityMidnightUtc = Date.UTC(year, month - 1, day, 0, 0, 0, 0) - tzOffsetMs;

    function buildItem(name, arabicName, urduName, hours) {
      const safeHours = fixHour(hours);
      const roundedMinutes = Math.round(safeHours * 60.0);
      const timeMillis = cityMidnightUtc + roundedMinutes * 60000;
      return {
        name,
        arabicName,
        urduName,
        timeMillis,
        formattedTime: formatTime12h(timeMillis, tzOffsetMs),
        isNext: false
      };
    }

    const raw = [
      buildItem("Fajr", "الفجر", "فجر", fajrHours),
      buildItem("Sunrise", "الشروق", "طلوع آفتاب", sunriseHours),
      buildItem("Dhuhr", "الظهر", "ظہر", dhuhrHours),
      buildItem("Asr", "العصر", "عصر", asrHours),
      buildItem("Maghrib", "المغرب", "مغرب", maghribHours),
      buildItem("Isha", "العشاء", "عشاء", ishaHours)
    ];

    const nextIdx = raw.findIndex(p => p.timeMillis > nowMillis);
    return raw.map((item, idx) => ({ ...item, isNext: idx === nextIdx }));
  }

  function getNextPrayerCountdown(city, prayers, nowMillis = Date.now(), hanafiAsr = true) {
    let next = prayers.find(p => p.timeMillis > nowMillis);
    if (!next) {
      const tomorrow = calculatePrayerTimes(city, nowMillis + 86400000, hanafiAsr);
      next = { ...tomorrow[0], isNext: true };
    }
    const diffSeconds = Math.max(0, Math.floor((next.timeMillis - nowMillis) / 1000));
    const h = Math.floor(diffSeconds / 3600);
    const m = Math.floor((diffSeconds % 3600) / 60);
    const s = diffSeconds % 60;
    const countdown = `${String(h).padStart(2, "0")}:${String(m).padStart(2, "0")}:${String(s).padStart(2, "0")}`;
    return { next, countdown };
  }

  return {
    calculateQiblaBearing,
    bearingToCardinal,
    distanceToKaabaKm,
    getHijriDate,
    formatGregorianDate,
    calculatePrayerTimes,
    getNextPrayerCountdown
  };
})();
