// Quran Pak PWA — All bundled data ported directly from the Android app

const APP_PAYMENT_CONFIG = {
  walletAccountTitle: "OMAR SHAHZAD",
  jazzcashNumber: "03295676002",
  easypaisaNumber: "03295676002",
  whatsappDisplayNumber: "03161528322",
  whatsappInternational: "923161528322",
  bankName: "UBL (United Bank Limited)",
  bankShortName: "UBL",
  accountTitle: "Umar Shahzad",
  accountNumber: "2864343178211",
  iban: "PK67UNIL0109000343178211",
  swiftNote: "Confirm on WhatsApp (03161528322)"
};

const DEFAULT_CITY = {
  id: "jhelum",
  name: "Jhelum",
  region: "Punjab",
  country: "Pakistan",
  latitude: 32.9405,
  longitude: 73.7276,
  utcOffsetHours: 5.0
};

const CITIES = [
  DEFAULT_CITY,
  { id: "islamabad", name: "Islamabad", region: "ICT", country: "Pakistan", latitude: 33.6844, longitude: 73.0479, utcOffsetHours: 5.0 },
  { id: "rawalpindi", name: "Rawalpindi", region: "Punjab", country: "Pakistan", latitude: 33.5651, longitude: 73.0169, utcOffsetHours: 5.0 },
  { id: "lahore", name: "Lahore", region: "Punjab", country: "Pakistan", latitude: 31.5204, longitude: 74.3587, utcOffsetHours: 5.0 },
  { id: "karachi", name: "Karachi", region: "Sindh", country: "Pakistan", latitude: 24.8607, longitude: 67.0011, utcOffsetHours: 5.0 },
  { id: "faisalabad", name: "Faisalabad", region: "Punjab", country: "Pakistan", latitude: 31.4504, longitude: 73.1350, utcOffsetHours: 5.0 },
  { id: "multan", name: "Multan", region: "Punjab", country: "Pakistan", latitude: 30.1575, longitude: 71.5249, utcOffsetHours: 5.0 },
  { id: "peshawar", name: "Peshawar", region: "KPK", country: "Pakistan", latitude: 34.0151, longitude: 71.5249, utcOffsetHours: 5.0 },
  { id: "quetta", name: "Quetta", region: "Balochistan", country: "Pakistan", latitude: 30.1798, longitude: 66.9750, utcOffsetHours: 5.0 },
  { id: "gujranwala", name: "Gujranwala", region: "Punjab", country: "Pakistan", latitude: 32.1877, longitude: 74.1945, utcOffsetHours: 5.0 },
  { id: "sialkot", name: "Sialkot", region: "Punjab", country: "Pakistan", latitude: 32.4945, longitude: 74.5229, utcOffsetHours: 5.0 },
  { id: "gujrat", name: "Gujrat", region: "Punjab", country: "Pakistan", latitude: 32.5731, longitude: 74.0750, utcOffsetHours: 5.0 },
  { id: "chakwal", name: "Chakwal", region: "Punjab", country: "Pakistan", latitude: 32.9328, longitude: 72.8630, utcOffsetHours: 5.0 },
  { id: "mirpur", name: "Mirpur", region: "AJK", country: "Pakistan", latitude: 33.1480, longitude: 73.7518, utcOffsetHours: 5.0 },
  { id: "sargodha", name: "Sargodha", region: "Punjab", country: "Pakistan", latitude: 32.0836, longitude: 72.6711, utcOffsetHours: 5.0 },
  { id: "hyderabad", name: "Hyderabad", region: "Sindh", country: "Pakistan", latitude: 25.3960, longitude: 68.3578, utcOffsetHours: 5.0 },
  { id: "bahawalpur", name: "Bahawalpur", region: "Punjab", country: "Pakistan", latitude: 29.3956, longitude: 71.6836, utcOffsetHours: 5.0 },
  { id: "makkah", name: "Makkah", region: "Hejaz", country: "Saudi Arabia", latitude: 21.4225, longitude: 39.8262, utcOffsetHours: 3.0 },
  { id: "madinah", name: "Madinah", region: "Hejaz", country: "Saudi Arabia", latitude: 24.4672, longitude: 39.6111, utcOffsetHours: 3.0 },
  { id: "dubai", name: "Dubai", region: "Dubai", country: "UAE", latitude: 25.2048, longitude: 55.2708, utcOffsetHours: 4.0 },
  { id: "london", name: "London", region: "England", country: "UK", latitude: 51.5072, longitude: -0.1276, utcOffsetHours: 0.0 },
  { id: "birmingham", name: "Birmingham", region: "England", country: "UK", latitude: 52.4862, longitude: -1.8904, utcOffsetHours: 0.0 },
  { id: "toronto", name: "Toronto", region: "Ontario", country: "Canada", latitude: 43.6532, longitude: -79.3832, utcOffsetHours: -5.0 },
  { id: "new_york", name: "New York", region: "NY", country: "USA", latitude: 40.7128, longitude: -74.0060, utcOffsetHours: -5.0 }
];

function findCityById(id) {
  return CITIES.find(c => c.id === id) || DEFAULT_CITY;
}

const SURAHS = [
  { number: 1, arabicName: "الفاتحة", englishName: "Al-Fatihah", meaning: "The Opening", revelationType: "Makki", totalAyahs: 7 },
  { number: 2, arabicName: "البقرة", englishName: "Al-Baqarah", meaning: "The Cow", revelationType: "Madani", totalAyahs: 286 },
  { number: 3, arabicName: "آل عمران", englishName: "Aal-E-Imran", meaning: "Family of Imran", revelationType: "Madani", totalAyahs: 200 },
  { number: 4, arabicName: "النساء", englishName: "An-Nisa", meaning: "The Women", revelationType: "Madani", totalAyahs: 176 },
  { number: 5, arabicName: "المائدة", englishName: "Al-Ma'idah", meaning: "The Table Spread", revelationType: "Madani", totalAyahs: 120 },
  { number: 6, arabicName: "الأنعام", englishName: "Al-An'am", meaning: "The Cattle", revelationType: "Makki", totalAyahs: 165 },
  { number: 7, arabicName: "الأعراف", englishName: "Al-A'raf", meaning: "The Heights", revelationType: "Makki", totalAyahs: 206 },
  { number: 8, arabicName: "الأنفال", englishName: "Al-Anfal", meaning: "The Spoils of War", revelationType: "Madani", totalAyahs: 75 },
  { number: 9, arabicName: "التوبة", englishName: "At-Tawbah", meaning: "The Repentance", revelationType: "Madani", totalAyahs: 129 },
  { number: 10, arabicName: "يونس", englishName: "Yunus", meaning: "Jonah", revelationType: "Makki", totalAyahs: 109 },
  { number: 11, arabicName: "هود", englishName: "Hud", meaning: "Hud", revelationType: "Makki", totalAyahs: 123 },
  { number: 12, arabicName: "يوسف", englishName: "Yusuf", meaning: "Joseph", revelationType: "Makki", totalAyahs: 111 },
  { number: 13, arabicName: "الرعد", englishName: "Ar-Ra'd", meaning: "The Thunder", revelationType: "Madani", totalAyahs: 43 },
  { number: 14, arabicName: "إبراهيم", englishName: "Ibrahim", meaning: "Abraham", revelationType: "Makki", totalAyahs: 52 },
  { number: 15, arabicName: "الحجر", englishName: "Al-Hijr", meaning: "The Rocky Tract", revelationType: "Makki", totalAyahs: 99 },
  { number: 16, arabicName: "النحل", englishName: "An-Nahl", meaning: "The Bee", revelationType: "Makki", totalAyahs: 128 },
  { number: 17, arabicName: "الإسراء", englishName: "Al-Isra", meaning: "The Night Journey", revelationType: "Makki", totalAyahs: 111 },
  { number: 18, arabicName: "الكهف", englishName: "Al-Kahf", meaning: "The Cave", revelationType: "Makki", totalAyahs: 110 },
  { number: 19, arabicName: "مريم", englishName: "Maryam", meaning: "Mary", revelationType: "Makki", totalAyahs: 98 },
  { number: 20, arabicName: "طه", englishName: "Taha", meaning: "Ta-Ha", revelationType: "Makki", totalAyahs: 135 },
  { number: 21, arabicName: "الأنبياء", englishName: "Al-Anbiya", meaning: "The Prophets", revelationType: "Makki", totalAyahs: 112 },
  { number: 22, arabicName: "الحج", englishName: "Al-Hajj", meaning: "The Pilgrimage", revelationType: "Madani", totalAyahs: 78 },
  { number: 23, arabicName: "المؤمنون", englishName: "Al-Mu'minun", meaning: "The Believers", revelationType: "Makki", totalAyahs: 118 },
  { number: 24, arabicName: "النور", englishName: "An-Nur", meaning: "The Light", revelationType: "Madani", totalAyahs: 64 },
  { number: 25, arabicName: "الفرقان", englishName: "Al-Furqan", meaning: "The Criterion", revelationType: "Makki", totalAyahs: 77 },
  { number: 26, arabicName: "الشعراء", englishName: "Ash-Shu'ara", meaning: "The Poets", revelationType: "Makki", totalAyahs: 227 },
  { number: 27, arabicName: "النمل", englishName: "An-Naml", meaning: "The Ant", revelationType: "Makki", totalAyahs: 93 },
  { number: 28, arabicName: "القصص", englishName: "Al-Qasas", meaning: "The Stories", revelationType: "Makki", totalAyahs: 88 },
  { number: 29, arabicName: "العنكبوت", englishName: "Al-Ankabut", meaning: "The Spider", revelationType: "Makki", totalAyahs: 69 },
  { number: 30, arabicName: "الروم", englishName: "Ar-Rum", meaning: "The Romans", revelationType: "Makki", totalAyahs: 60 },
  { number: 31, arabicName: "لقمان", englishName: "Luqman", meaning: "Luqman", revelationType: "Makki", totalAyahs: 34 },
  { number: 32, arabicName: "السجدة", englishName: "As-Sajdah", meaning: "The Prostration", revelationType: "Makki", totalAyahs: 30 },
  { number: 33, arabicName: "الأحزاب", englishName: "Al-Ahzab", meaning: "The Combined Forces", revelationType: "Madani", totalAyahs: 73 },
  { number: 34, arabicName: "سبأ", englishName: "Saba", meaning: "Sheba", revelationType: "Makki", totalAyahs: 54 },
  { number: 35, arabicName: "فاطر", englishName: "Fatir", meaning: "Originator", revelationType: "Makki", totalAyahs: 45 },
  { number: 36, arabicName: "يس", englishName: "Ya-Sin", meaning: "Ya-Sin", revelationType: "Makki", totalAyahs: 83 },
  { number: 37, arabicName: "الصافات", englishName: "As-Saffat", meaning: "Those Drawn Up in Ranks", revelationType: "Makki", totalAyahs: 182 },
  { number: 38, arabicName: "ص", englishName: "Sad", meaning: "Sad", revelationType: "Makki", totalAyahs: 88 },
  { number: 39, arabicName: "الزمر", englishName: "Az-Zumar", meaning: "The Troops", revelationType: "Makki", totalAyahs: 75 },
  { number: 40, arabicName: "غافر", englishName: "Ghafir", meaning: "The Forgiver", revelationType: "Makki", totalAyahs: 85 },
  { number: 41, arabicName: "فصلت", englishName: "Fussilat", meaning: "Explained in Detail", revelationType: "Makki", totalAyahs: 54 },
  { number: 42, arabicName: "الشورى", englishName: "Ash-Shura", meaning: "The Consultation", revelationType: "Makki", totalAyahs: 53 },
  { number: 43, arabicName: "الزخرف", englishName: "Az-Zukhruf", meaning: "Ornaments of Gold", revelationType: "Makki", totalAyahs: 89 },
  { number: 44, arabicName: "الدخان", englishName: "Ad-Dukhan", meaning: "The Smoke", revelationType: "Makki", totalAyahs: 59 },
  { number: 45, arabicName: "الجاثية", englishName: "Al-Jathiyah", meaning: "The Crouching", revelationType: "Makki", totalAyahs: 37 },
  { number: 46, arabicName: "الأحقاف", englishName: "Al-Ahqaf", meaning: "Wind-Curved Sandhills", revelationType: "Makki", totalAyahs: 35 },
  { number: 47, arabicName: "محمد", englishName: "Muhammad", meaning: "Muhammad", revelationType: "Madani", totalAyahs: 38 },
  { number: 48, arabicName: "الفتح", englishName: "Al-Fath", meaning: "The Victory", revelationType: "Madani", totalAyahs: 29 },
  { number: 49, arabicName: "الحجرات", englishName: "Al-Hujurat", meaning: "The Rooms", revelationType: "Madani", totalAyahs: 18 },
  { number: 50, arabicName: "ق", englishName: "Qaf", meaning: "Qaf", revelationType: "Makki", totalAyahs: 45 },
  { number: 51, arabicName: "الذاريات", englishName: "Adh-Dhariyat", meaning: "Winnowing Winds", revelationType: "Makki", totalAyahs: 60 },
  { number: 52, arabicName: "الطور", englishName: "At-Tur", meaning: "The Mount", revelationType: "Makki", totalAyahs: 49 },
  { number: 53, arabicName: "النجم", englishName: "An-Najm", meaning: "The Star", revelationType: "Makki", totalAyahs: 62 },
  { number: 54, arabicName: "القمر", englishName: "Al-Qamar", meaning: "The Moon", revelationType: "Makki", totalAyahs: 55 },
  { number: 55, arabicName: "الرحمن", englishName: "Ar-Rahman", meaning: "The Beneficent", revelationType: "Madani", totalAyahs: 78 },
  { number: 56, arabicName: "الواقعة", englishName: "Al-Waqi'ah", meaning: "The Inevitable", revelationType: "Makki", totalAyahs: 96 },
  { number: 57, arabicName: "الحديد", englishName: "Al-Hadid", meaning: "The Iron", revelationType: "Madani", totalAyahs: 29 },
  { number: 58, arabicName: "المجادلة", englishName: "Al-Mujadila", meaning: "The Pleading Woman", revelationType: "Madani", totalAyahs: 22 },
  { number: 59, arabicName: "الحشر", englishName: "Al-Hashr", meaning: "The Exile", revelationType: "Madani", totalAyahs: 24 },
  { number: 60, arabicName: "الممتحنة", englishName: "Al-Mumtahanah", meaning: "She to Be Examined", revelationType: "Madani", totalAyahs: 13 },
  { number: 61, arabicName: "الصف", englishName: "As-Saff", meaning: "The Ranks", revelationType: "Madani", totalAyahs: 14 },
  { number: 62, arabicName: "الجمعة", englishName: "Al-Jumu'ah", meaning: "Friday", revelationType: "Madani", totalAyahs: 11 },
  { number: 63, arabicName: "المنافقون", englishName: "Al-Munafiqun", meaning: "The Hypocrites", revelationType: "Madani", totalAyahs: 11 },
  { number: 64, arabicName: "التغابن", englishName: "At-Taghabun", meaning: "Mutual Disillusion", revelationType: "Madani", totalAyahs: 18 },
  { number: 65, arabicName: "الطلاق", englishName: "At-Talaq", meaning: "The Divorce", revelationType: "Madani", totalAyahs: 12 },
  { number: 66, arabicName: "التحريم", englishName: "At-Tahrim", meaning: "The Prohibition", revelationType: "Madani", totalAyahs: 12 },
  { number: 67, arabicName: "الملك", englishName: "Al-Mulk", meaning: "The Sovereignty", revelationType: "Makki", totalAyahs: 30 },
  { number: 68, arabicName: "القلم", englishName: "Al-Qalam", meaning: "The Pen", revelationType: "Makki", totalAyahs: 52 },
  { number: 69, arabicName: "الحاقة", englishName: "Al-Haqqah", meaning: "The Reality", revelationType: "Makki", totalAyahs: 52 },
  { number: 70, arabicName: "المعارج", englishName: "Al-Ma'arij", meaning: "The Ascending Stairways", revelationType: "Makki", totalAyahs: 44 },
  { number: 71, arabicName: "نوح", englishName: "Nuh", meaning: "Noah", revelationType: "Makki", totalAyahs: 28 },
  { number: 72, arabicName: "الجن", englishName: "Al-Jinn", meaning: "The Jinn", revelationType: "Makki", totalAyahs: 28 },
  { number: 73, arabicName: "المزمل", englishName: "Al-Muzzammil", meaning: "The Enshrouded One", revelationType: "Makki", totalAyahs: 20 },
  { number: 74, arabicName: "المدثر", englishName: "Al-Muddaththir", meaning: "The Cloaked One", revelationType: "Makki", totalAyahs: 56 },
  { number: 75, arabicName: "القيامة", englishName: "Al-Qiyamah", meaning: "The Resurrection", revelationType: "Makki", totalAyahs: 40 },
  { number: 76, arabicName: "الإنسان", englishName: "Al-Insan", meaning: "The Man", revelationType: "Madani", totalAyahs: 31 },
  { number: 77, arabicName: "المرسلات", englishName: "Al-Mursalat", meaning: "The Emissaries", revelationType: "Makki", totalAyahs: 50 },
  { number: 78, arabicName: "النبأ", englishName: "An-Naba", meaning: "The Tidings", revelationType: "Makki", totalAyahs: 40 },
  { number: 79, arabicName: "النازعات", englishName: "An-Nazi'at", meaning: "Those Who Drag Forth", revelationType: "Makki", totalAyahs: 46 },
  { number: 80, arabicName: "عبس", englishName: "Abasa", meaning: "He Frowned", revelationType: "Makki", totalAyahs: 42 },
  { number: 81, arabicName: "التكوير", englishName: "At-Takwir", meaning: "The Overthrowing", revelationType: "Makki", totalAyahs: 29 },
  { number: 82, arabicName: "الانفطار", englishName: "Al-Infitar", meaning: "The Cleaving", revelationType: "Makki", totalAyahs: 19 },
  { number: 83, arabicName: "المطففين", englishName: "Al-Mutaffifin", meaning: "Defrauding", revelationType: "Makki", totalAyahs: 36 },
  { number: 84, arabicName: "الانشقاق", englishName: "Al-Inshiqaq", meaning: "The Splitting Open", revelationType: "Makki", totalAyahs: 25 },
  { number: 85, arabicName: "البروج", englishName: "Al-Buruj", meaning: "Mansions of the Stars", revelationType: "Makki", totalAyahs: 22 },
  { number: 86, arabicName: "الطارق", englishName: "At-Tariq", meaning: "The Morning Star", revelationType: "Makki", totalAyahs: 17 },
  { number: 87, arabicName: "الأعلى", englishName: "Al-A'la", meaning: "The Most High", revelationType: "Makki", totalAyahs: 19 },
  { number: 88, arabicName: "الغاشية", englishName: "Al-Ghashiyah", meaning: "The Overwhelming", revelationType: "Makki", totalAyahs: 26 },
  { number: 89, arabicName: "الفجر", englishName: "Al-Fajr", meaning: "The Dawn", revelationType: "Makki", totalAyahs: 30 },
  { number: 90, arabicName: "البلد", englishName: "Al-Balad", meaning: "The City", revelationType: "Makki", totalAyahs: 20 },
  { number: 91, arabicName: "الشمس", englishName: "Ash-Shams", meaning: "The Sun", revelationType: "Makki", totalAyahs: 15 },
  { number: 92, arabicName: "الليل", englishName: "Al-Layl", meaning: "The Night", revelationType: "Makki", totalAyahs: 21 },
  { number: 93, arabicName: "الضحى", englishName: "Ad-Duha", meaning: "The Morning Hours", revelationType: "Makki", totalAyahs: 11 },
  { number: 94, arabicName: "الشرح", englishName: "Ash-Sharh", meaning: "The Relief", revelationType: "Makki", totalAyahs: 8 },
  { number: 95, arabicName: "التين", englishName: "At-Tin", meaning: "The Fig", revelationType: "Makki", totalAyahs: 8 },
  { number: 96, arabicName: "العلق", englishName: "Al-Alaq", meaning: "The Clot", revelationType: "Makki", totalAyahs: 19 },
  { number: 97, arabicName: "القدر", englishName: "Al-Qadr", meaning: "The Power", revelationType: "Makki", totalAyahs: 5 },
  { number: 98, arabicName: "البينة", englishName: "Al-Bayyinah", meaning: "The Clear Proof", revelationType: "Madani", totalAyahs: 8 },
  { number: 99, arabicName: "الزلزلة", englishName: "Az-Zalzalah", meaning: "The Earthquake", revelationType: "Madani", totalAyahs: 8 },
  { number: 100, arabicName: "العاديات", englishName: "Al-Adiyat", meaning: "The Courser", revelationType: "Makki", totalAyahs: 11 },
  { number: 101, arabicName: "القارعة", englishName: "Al-Qari'ah", meaning: "The Calamity", revelationType: "Makki", totalAyahs: 11 },
  { number: 102, arabicName: "التكاثر", englishName: "At-Takathur", meaning: "Rivalry in Increase", revelationType: "Makki", totalAyahs: 8 },
  { number: 103, arabicName: "العصر", englishName: "Al-Asr", meaning: "The Declining Day", revelationType: "Makki", totalAyahs: 3 },
  { number: 104, arabicName: "الهمزة", englishName: "Al-Humazah", meaning: "The Traducer", revelationType: "Makki", totalAyahs: 9 },
  { number: 105, arabicName: "الفيل", englishName: "Al-Fil", meaning: "The Elephant", revelationType: "Makki", totalAyahs: 5 },
  { number: 106, arabicName: "قريش", englishName: "Quraysh", meaning: "Quraysh", revelationType: "Makki", totalAyahs: 4 },
  { number: 107, arabicName: "الماعون", englishName: "Al-Ma'un", meaning: "Small Kindnesses", revelationType: "Makki", totalAyahs: 7 },
  { number: 108, arabicName: "الكوثر", englishName: "Al-Kawthar", meaning: "Abundance", revelationType: "Makki", totalAyahs: 3 },
  { number: 109, arabicName: "الكافرون", englishName: "Al-Kafirun", meaning: "The Disbelievers", revelationType: "Makki", totalAyahs: 6 },
  { number: 110, arabicName: "النصر", englishName: "An-Nasr", meaning: "Divine Support", revelationType: "Madani", totalAyahs: 3 },
  { number: 111, arabicName: "المسد", englishName: "Al-Masad", meaning: "The Palm Fiber", revelationType: "Makki", totalAyahs: 5 },
  { number: 112, arabicName: "الإخلاص", englishName: "Al-Ikhlas", meaning: "The Sincerity", revelationType: "Makki", totalAyahs: 4 },
  { number: 113, arabicName: "الفلق", englishName: "Al-Falaq", meaning: "The Daybreak", revelationType: "Makki", totalAyahs: 5 },
  { number: 114, arabicName: "الناس", englishName: "An-Nas", meaning: "Mankind", revelationType: "Makki", totalAyahs: 6 }
];

function findSurahByNumber(number) {
  return SURAHS.find(s => s.number === number) || SURAHS[0];
}

function getSurahAudioUrl(number) {
  return `https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/${number}.mp3`;
}

const BUNDLED_QURAN = {
  1: [
    { n: 1, ar: "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", ur: "شروع اللہ کے نام سے جو بڑا مہربان نہایت رحم والا ہے" },
    { n: 2, ar: "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ", ur: "سب تعریفیں اللہ ہی کے لیے ہیں جو تمام جہانوں کا رب ہے" },
    { n: 3, ar: "الرَّحْمَٰنِ الرَّحِيمِ", ur: "بڑا مہربان نہایت رحم والا ہے" },
    { n: 4, ar: "مَالِكِ يَوْمِ الدِّينِ", ur: "انصاف کے دن کا مالک ہے" },
    { n: 5, ar: "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ", ur: "ہم تیری ہی عبادت کرتے ہیں اور تجھ ہی سے مدد مانگتے ہیں" },
    { n: 6, ar: "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ", ur: "ہمیں سیدھے راستے پر چلا" },
    { n: 7, ar: "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ", ur: "ان لوگوں کا راستہ جن پر تو نے انعام کیا، نہ کہ ان کا جن پر غضب ہوا اور نہ گمراہوں کا" }
  ],
  103: [
    { n: 1, ar: "وَالْعَصْرِ", ur: "زمانے کی قسم ہے" },
    { n: 2, ar: "إِنَّ الْإِنْسَانَ لَفِي خُسْرٍ", ur: "بیشک انسان خسارے میں ہے" },
    { n: 3, ar: "إِلَّا الَّذِينَ آمَنُوا وَعَمِلُوا الصَّالِحَاتِ وَتَوَاصَوْا بِالْحَقِّ وَتَوَاصَوْا بِالصَّبْرِ", ur: "مگر وہ لوگ جو ایمان لائے اور نیک عمل کیے اور آپس میں حق اور صبر کی وصیت کی" }
  ],
  108: [
    { n: 1, ar: "إِنَّا أَعْطَيْنَاكَ الْكَوْثَرَ", ur: "بیشک ہم نے آپ کو کوثر عطا فرمایا" },
    { n: 2, ar: "فَصَلِّ لِرَبِّكَ وَانْحَرْ", ur: "پس اپنے رب کے لیے نماز پڑھیں اور قربانی کریں" },
    { n: 3, ar: "إِنَّ شَانِئَكَ هُوَ الْأَبْتَرُ", ur: "بیشک آپ کا دشمن ہی بے نام و نشان ہے" }
  ],
  112: [
    { n: 1, ar: "قُلْ هُوَ اللَّهُ أَحَدٌ", ur: "کہہ دیجیے کہ وہ اللہ ایک ہے" },
    { n: 2, ar: "اللَّهُ الصَّمَدُ", ur: "اللہ بے نیاز ہے" },
    { n: 3, ar: "لَمْ يَلِدْ وَلَمْ يُولَدْ", ur: "نہ اس کی کوئی اولاد ہے اور نہ وہ کسی کی اولاد ہے" },
    { n: 4, ar: "وَلَمْ يَكُنْ لَهُ كُفُوًا أَحَدٌ", ur: "اور کوئی اس کے برابر نہیں ہے" }
  ],
  113: [
    { n: 1, ar: "قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ", ur: "کہہ دیجیے میں صبح کے رب کی پناہ مانگتا ہوں" },
    { n: 2, ar: "مِنْ شَرِّ مَا خَلَقَ", ur: "اس چیز کے شر سے جو اس نے پیدا کی" },
    { n: 3, ar: "وَمِنْ شَرِّ غَاسِقٍ إِذَا وَقَبَ", ur: "اور اندھیری رات کے شر سے جب وہ چھا جائے" },
    { n: 4, ar: "وَمِنْ شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ", ur: "اور گرہوں میں پھونکنے والیوں کے شر سے" },
    { n: 5, ar: "وَمِنْ شَرِّ حَاسِدٍ إِذَا حَسَدَ", ur: "اور حسد کرنے والے کے شر سے جب وہ حسد کرے" }
  ],
  114: [
    { n: 1, ar: "قُلْ أَعُوذُ بِرَبِّ النَّاسِ", ur: "کہہ دیجیے میں لوگوں کے رب کی پناہ مانگتا ہوں" },
    { n: 2, ar: "مَلِكِ النَّاسِ", ur: "لوگوں کے بادشاہ کی" },
    { n: 3, ar: "إِلَٰهِ النَّاسِ", ur: "لوگوں کے معبود کی" },
    { n: 4, ar: "مِنْ شَرِّ الْوَسْوَاسِ الْخَنَّاسِ", ur: "وسوسہ ڈالنے والے پیچھے ہٹ جانے والے کے شر سے" },
    { n: 5, ar: "الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ", ur: "جو لوگوں کے سینوں میں وسوسہ ڈالتا ہے" },
    { n: 6, ar: "مِنَ الْجِنَّةِ وَالنَّاسِ", ur: "جنات میں سے ہو یا انسانوں میں سے" }
  ]
};

const DUA_CATEGORIES = ["All", "Daily", "Protection", "Namaz", "Travel", "Forgiveness"];

const ALL_DUAIN = [
  { id: 1, title: "Before Eating", category: "Daily", arabic: "بِسْمِ اللَّهِ وَعَلَى بَرَكَةِ اللَّهِ", urdu: "اللہ کے نام سے اور اللہ کی برکت پر۔", englishMeaning: "In the name of Allah and with the blessings of Allah.", reference: "Abu Dawud" },
  { id: 2, title: "After Eating", category: "Daily", arabic: "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنَا وَسَقَانَا وَجَعَلَنَا مُسْلِمِينَ", urdu: "تمام تعریفیں اللہ کے لیے ہیں جس نے ہمیں کھلایا اور پلایا اور ہمیں مسلمان بنایا۔", englishMeaning: "All praise is due to Allah who fed us, gave us drink, and made us Muslims.", reference: "Abu Dawud" },
  { id: 3, title: "Before Sleeping", category: "Daily", arabic: "اللَّهُمَّ بِاسْمِكَ أَمُوتُ وَأَحْيَا", urdu: "اے اللہ! میں تیرے نام کے ساتھ مرتا اور جیتا ہوں۔", englishMeaning: "O Allah, in Your name I die and I live.", reference: "Sahih al-Bukhari" },
  { id: 4, title: "Upon Waking Up", category: "Daily", arabic: "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ", urdu: "تمام تعریفیں اللہ کے لیے ہیں جس نے ہمیں مارنے کے بعد زندہ کیا اور اسی کی طرف لوٹ کر جانا ہے۔", englishMeaning: "All praise is for Allah who gave us life after death, and to Him is the resurrection.", reference: "Sahih al-Bukhari" },
  { id: 5, title: "Entering the Mosque", category: "Namaz", arabic: "اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ", urdu: "اے اللہ! میرے لیے اپنی رحمت کے دروازے کھول دے۔", englishMeaning: "O Allah, open the doors of Your mercy for me.", reference: "Sahih Muslim" },
  { id: 6, title: "Leaving the Mosque", category: "Namaz", arabic: "اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ", urdu: "اے اللہ! میں تجھ سے تیرے فضل کا سوال کرتا ہوں۔", englishMeaning: "O Allah, I ask You from Your bounty.", reference: "Sahih Muslim" },
  { id: 7, title: "For Knowledge", category: "Daily", arabic: "رَبِّ زِدْنِي عِلْمًا", urdu: "اے میرے رب! میرے علم میں اضافہ فرما۔", englishMeaning: "My Lord, increase me in knowledge.", reference: "Surah Taha 20:114" },
  { id: 8, title: "For Parents", category: "Forgiveness", arabic: "رَبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا", urdu: "اے میرے رب! ان دونوں پر رحم فرما جیسا کہ انہوں نے بچپن میں میری پرورش کی۔", englishMeaning: "My Lord, have mercy upon them as they brought me up when I was small.", reference: "Surah Al-Isra 17:24" },
  { id: 9, title: "Entering the Home", category: "Daily", arabic: "اللَّهُمَّ إِنِّي أَسْأَلُكَ خَيْرَ الْمَوْلِجِ وَخَيْرَ الْمَخْرَجِ بِسْمِ اللَّهِ وَلَجْنَا", urdu: "اے اللہ! میں تجھ سے داخل ہونے اور نکلنے کی بھلائی مانگتا ہوں، اللہ کے نام سے ہم داخل ہوئے۔", englishMeaning: "O Allah, I ask You for the best entry and exit; in Allah's name we enter.", reference: "Abu Dawud" },
  { id: 10, title: "Leaving the Home", category: "Travel", arabic: "بِسْمِ اللَّهِ تَوَكَّلْتُ عَلَى اللَّهِ وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ", urdu: "اللہ کے نام سے، میں نے اللہ پر بھروسہ کیا، اور گناہ سے بچنے کی طاقت اور نیکی کی قوت اللہ ہی کی توفیق سے ہے۔", englishMeaning: "In the name of Allah, I trust in Allah; there is no power nor strength except through Allah.", reference: "Tirmidhi" },
  { id: 11, title: "Starting a Journey", category: "Travel", arabic: "سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَٰذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ وَإِنَّا إِلَىٰ رَبِّنَا لَمُنْقَلِبُونَ", urdu: "پاک ہے وہ ذات جس نے اسے ہمارے تابع کر دیا حالانکہ ہم اس کے قابل نہ تھے، اور بیشک ہمیں اپنے رب ہی کی طرف لوٹنا ہے۔", englishMeaning: "Glory to Him who subjected this to us, and surely to our Lord we will return.", reference: "Surah Az-Zukhruf 43:13-14" },
  { id: 12, title: "Morning & Evening Protection", category: "Protection", arabic: "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ", urdu: "اس اللہ کے نام کے ساتھ جس کے نام کی برکت سے زمین و آسمان کی کوئی چیز نقصان نہیں پہنچا سکتی اور وہ خوب سننے والا جاننے والا ہے۔", englishMeaning: "In the name of Allah, with whose name nothing on earth or heaven can cause harm.", reference: "Abu Dawud" },
  { id: 13, title: "Ayat-ul-Kursi (Protection)", category: "Protection", arabic: "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ", urdu: "اللہ ہی معبود ہے جس کے سوا کوئی عبادت کے لائق نہیں، وہ زندہ ہے، سب کا تھامنے والا ہے، اسے نہ اونگھ آتی ہے نہ نیند۔", englishMeaning: "Allah — there is no deity except Him, the Ever-Living, the Sustainer of all existence.", reference: "Surah Al-Baqarah 2:255" },
  { id: 14, title: "Sayyidul Istighfar", category: "Forgiveness", arabic: "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَٰهَ إِلَّا أَنْتَ خَلَقْتَنِي وَأَنَا عَبْدُكَ فَاغْفِرْ لِي", urdu: "اے اللہ! تو میرا رب ہے، تیرے سوا کوئی معبود نہیں، تو نے مجھے پیدا کیا اور میں تیرا بندہ ہوں، پس مجھے بخش دے۔", englishMeaning: "O Allah, You are my Lord; none has the right to be worshipped but You. Forgive me.", reference: "Sahih al-Bukhari" },
  { id: 15, title: "Good in Both Worlds", category: "Daily", arabic: "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ", urdu: "اے ہمارے رب! ہمیں دنیا میں بھی بھلائی دے اور آخرت میں بھی بھلائی دے اور ہمیں آگ کے عذاب سے بچا۔", englishMeaning: "Our Lord, give us good in this world and good in the Hereafter, and protect us from the Fire.", reference: "Surah Al-Baqarah 2:201" },
  { id: 16, title: "Relief from Anxiety & Grief", category: "Protection", arabic: "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْهَمِّ وَالْحَزَنِ وَالْعَجْزِ وَالْكَسَلِ", urdu: "اے اللہ! میں تیری پناہ مانگتا ہوں فکر اور غم سے، اور عاجزی اور سستی سے۔", englishMeaning: "O Allah, I seek refuge in You from worry and grief, helplessness and laziness.", reference: "Sahih al-Bukhari" },
  { id: 17, title: "After Wudu (Ablution)", category: "Namaz", arabic: "أَشْهَدُ أَنْ لَا إِلَٰهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ", urdu: "میں گواہی دیتا ہوں کہ اللہ کے سوا کوئی معبود نہیں، وہ اکیلا ہے اس کا کوئی شریک نہیں اور محمد ﷺ اس کے بندے اور رسول ہیں۔", englishMeaning: "I testify that none has the right to be worshipped except Allah, and Muhammad is His messenger.", reference: "Sahih Muslim" },
  { id: 18, title: "Before Reading Quran", category: "Namaz", arabic: "أَعُوذُ بِاللَّهِ مِنَ الشَّيْطَانِ الرَّجِيمِ بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", urdu: "میں شیطان مردود سے اللہ کی پناہ مانگتا ہوں۔ شروع اللہ کے نام سے جو بڑا مہربان نہایت رحم والا ہے۔", englishMeaning: "I seek refuge with Allah from the accursed Satan. In the name of Allah, Most Gracious, Most Merciful.", reference: "Surah An-Nahl 16:98" },
  { id: 19, title: "Seeking Forgiveness (Astaghfirullah)", category: "Forgiveness", arabic: "أَسْتَغْفِرُ اللَّهَ الْعَظِيمَ الَّذِي لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ وَأَتُوبُ إِلَيْهِ", urdu: "میں عظمت والے اللہ سے معافی مانگتا ہوں جس کے سوا کوئی معبود نہیں، جو زندہ و قائم رکھنے والا ہے، اور میں اسی کی طرف توبہ کرتا ہوں۔", englishMeaning: "I seek forgiveness from Allah the Almighty, the Ever-Living, and I repent to Him.", reference: "Tirmidhi" },
  { id: 20, title: "When Looking in the Mirror", category: "Daily", arabic: "اللَّهُمَّ كَمَا حَسَّنْتَ خَلْقِي فَحَسِّنْ خُلُقِي", urdu: "اے اللہ! جیسا تو نے میری صورت خوبصورت بنائی ہے، ویسے ہی میرے اخلاق بھی خوبصورت بنا دے۔", englishMeaning: "O Allah, just as You have made my appearance good, make my character good.", reference: "Musnad Ahmad" },
  { id: 21, title: "When It Rains", category: "Daily", arabic: "اللَّهُمَّ صَيِّبًا نَافِعًا", urdu: "اے اللہ! اسے فائدہ دینے والی بارش بنا دے۔", englishMeaning: "O Allah, make it a beneficial rain.", reference: "Sahih al-Bukhari" },
  { id: 22, title: "Visiting the Sick / Shifa", category: "Protection", arabic: "أَذْهِبِ الْبَاسَ رَبَّ النَّاسِ اشْفِ وَأَنْتَ الشَّافِي", urdu: "اے لوگوں کے رب! تکلیف دور کر دے، شفا عطا فرما، تو ہی شفا دینے والا ہے۔", englishMeaning: "Remove the hardship, O Lord of mankind, and grant healing, for You are the Healer.", reference: "Sahih al-Bukhari" },
  { id: 23, title: "Dua-e-Qunoot (Opening)", category: "Namaz", arabic: "اللَّهُمَّ إِنَّا نَسْتَعِينُكَ وَنَسْتَغْفِرُكَ وَنُؤْمِنُ بِكَ وَنَتَوَكَّلُ عَلَيْكَ", urdu: "اے اللہ! ہم تجھ سے مدد مانگتے ہیں اور تجھ سے بخشش چاہتے ہیں اور تجھ پر ایمان لاتے ہیں اور تجھ پر بھروسہ کرتے ہیں۔", englishMeaning: "O Allah, we seek Your help, ask Your forgiveness, believe in You, and put our trust in You.", reference: "Sunan Al-Kubra" },
  { id: 24, title: "Dua of Prophet Yunus (AS)", category: "Forgiveness", arabic: "لَا إِلَٰهَ إِلَّا أَنْتَ سُبْحَانَكَ إِنِّي كُنْتُ مِنَ الظَّالِمِينَ", urdu: "تیرے سوا کوئی معبود نہیں، تو پاک ہے، بیشک میں ہی ظالموں میں سے ہوں۔", englishMeaning: "There is no deity except You; exalted are You. Indeed, I have been of the wrongdoers.", reference: "Surah Al-Anbiya 21:87" }
];

const ACADEMY_COURSES = [
  {
    id: "quran",
    title: "Quran",
    arabicTitle: "القرآن الکریم",
    description: "Qaida Noorania, Nazra Quran with proper Tajweed rules, and structured Hifz-ul-Quran memorization for kids and adults.",
    duration: "Flexible • 30–45 min/day",
    schedule: "Mon–Fri • 1-on-1 Live Classes"
  },
  {
    id: "arabic",
    title: "Arabic",
    arabicTitle: "اللغة العربية",
    description: "Quranic Arabic grammar, vocabulary building, reading fluency, and practical spoken Arabic tailored for Urdu & English learners.",
    duration: "6–12 Months Track",
    schedule: "3 or 5 Days/Week"
  },
  {
    id: "islamic_studies",
    title: "Islamic Studies",
    arabicTitle: "العلوم الإسلامية",
    description: "Essential Fiqh, Namaz & Wudu guidance, Masnoon Duain, Prophets' stories (Seerah), and Islamic manners (Adab).",
    duration: "Ongoing Guided Levels",
    schedule: "Weekend & Weekday Slots"
  }
];

const TEACHERS = [
  {
    name: "Qari Umar Shahzad",
    role: "Principal & Senior Tajweed Teacher",
    experience: "8+ Years Teaching Experience",
    languages: "Urdu • Arabic • English"
  },
  {
    name: "Maulana Hafiz Bilal",
    role: "Hifz & Islamic Studies Scholar",
    experience: "Certified Huffaz Mentor",
    languages: "Urdu • Arabic"
  },
  {
    name: "Ustadah Ayesha",
    role: "Female Quran & Kids Qaida Instructor",
    experience: "Dedicated Sisters & Kids Classes",
    languages: "Urdu • English"
  }
];

const PLANS = [
  {
    id: "student",
    name: "Student Plan",
    price: "$1",
    billingCycle: "/ Month",
    badge: "POPULAR",
    features: [
      "Ad-free premium Quran Pak reading experience",
      "Unlimited offline Surah caching & Urdu translation",
      "Priority Basri Academy class support on WhatsApp",
      "Complete 24+ daily Duain with audio recitation",
      "Saved Tasbeeh history & progress tracking"
    ]
  },
  {
    id: "teacher",
    name: "Teacher Plan",
    price: "$5",
    billingCycle: "/ Lifetime",
    badge: "BEST VALUE",
    features: [
      "One-time lifetime access — no monthly renewals",
      "All Student Plan features unlocked permanently",
      "Priority Basri Academy Teacher & Student Portal updates",
      "Direct WhatsApp verification & support line",
      "Early access to new Tafseer & Arabic courses"
    ]
  }
];

const DHIKR_OPTIONS = [
  { title: "SubhanAllah", arabic: "سُبْحَانَ اللَّهِ", urduMeaning: "اللہ پاک ہے" },
  { title: "Alhamdulillah", arabic: "الْحَمْدُ لِلَّهِ", urduMeaning: "تمام تعریفیں اللہ کے لیے ہیں" },
  { title: "Allahu Akbar", arabic: "اللَّهُ أَكْبَرُ", urduMeaning: "اللہ سب سے بڑا ہے" },
  { title: "Astaghfirullah", arabic: "أَسْتَغْفِرُ اللَّهَ", urduMeaning: "میں اللہ سے معافی مانگتا ہوں" },
  { title: "Durood Sharif", arabic: "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ", urduMeaning: "اے اللہ محمد ﷺ پر رحمت بھیج" }
];
