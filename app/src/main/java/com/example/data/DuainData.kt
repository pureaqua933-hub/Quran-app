package com.example.data

object DuainData {
    val categories = listOf("All", "Daily", "Protection", "Namaz", "Travel", "Forgiveness")

    val allDuain: List<DuaItem> = listOf(
        DuaItem(
            1, "Before Eating", "Daily",
            "بِسْمِ اللَّهِ وَعَلَى بَرَكَةِ اللَّهِ",
            "اللہ کے نام سے اور اللہ کی برکت پر۔",
            "In the name of Allah and with the blessings of Allah.",
            "Abu Dawud"
        ),
        DuaItem(
            2, "After Eating", "Daily",
            "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنَا وَسَقَانَا وَجَعَلَنَا مُسْلِمِينَ",
            "تمام تعریفیں اللہ کے لیے ہیں جس نے ہمیں کھلایا اور پلایا اور ہمیں مسلمان بنایا۔",
            "All praise is due to Allah who fed us, gave us drink, and made us Muslims.",
            "Abu Dawud"
        ),
        DuaItem(
            3, "Before Sleeping", "Daily",
            "اللَّهُمَّ بِاسْمِكَ أَمُوتُ وَأَحْيَا",
            "اے اللہ! میں تیرے نام کے ساتھ مرتا اور جیتا ہوں۔",
            "O Allah, in Your name I die and I live.",
            "Sahih al-Bukhari"
        ),
        DuaItem(
            4, "Upon Waking Up", "Daily",
            "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ",
            "تمام تعریفیں اللہ کے لیے ہیں جس نے ہمیں مارنے کے بعد زندہ کیا اور اسی کی طرف لوٹ کر جانا ہے۔",
            "All praise is for Allah who gave us life after death, and to Him is the resurrection.",
            "Sahih al-Bukhari"
        ),
        DuaItem(
            5, "Entering the Mosque", "Namaz",
            "اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ",
            "اے اللہ! میرے لیے اپنی رحمت کے دروازے کھول دے۔",
            "O Allah, open the doors of Your mercy for me.",
            "Sahih Muslim"
        ),
        DuaItem(
            6, "Leaving the Mosque", "Namaz",
            "اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ",
            "اے اللہ! میں تجھ سے تیرے فضل کا سوال کرتا ہوں۔",
            "O Allah, I ask You from Your bounty.",
            "Sahih Muslim"
        ),
        DuaItem(
            7, "For Knowledge", "Daily",
            "رَبِّ زِدْنِي عِلْمًا",
            "اے میرے رب! میرے علم میں اضافہ فرما۔",
            "My Lord, increase me in knowledge.",
            "Surah Taha 20:114"
        ),
        DuaItem(
            8, "For Parents", "Forgiveness",
            "رَبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا",
            "اے میرے رب! ان دونوں پر رحم فرما جیسا کہ انہوں نے بچپن میں میری پرورش کی۔",
            "My Lord, have mercy upon them as they brought me up when I was small.",
            "Surah Al-Isra 17:24"
        ),
        DuaItem(
            9, "Entering the Home", "Daily",
            "اللَّهُمَّ إِنِّي أَسْأَلُكَ خَيْرَ الْمَوْلِجِ وَخَيْرَ الْمَخْرَجِ بِسْمِ اللَّهِ وَلَجْنَا",
            "اے اللہ! میں تجھ سے داخل ہونے اور نکلنے کی بھلائی مانگتا ہوں، اللہ کے نام سے ہم داخل ہوئے۔",
            "O Allah, I ask You for the best entry and exit; in Allah's name we enter.",
            "Abu Dawud"
        ),
        DuaItem(
            10, "Leaving the Home", "Travel",
            "بِسْمِ اللَّهِ تَوَكَّلْتُ عَلَى اللَّهِ وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ",
            "اللہ کے نام سے، میں نے اللہ پر بھروسہ کیا، اور گناہ سے بچنے کی طاقت اور نیکی کی قوت اللہ ہی کی توفیق سے ہے۔",
            "In the name of Allah, I trust in Allah; there is no power nor strength except through Allah.",
            "Tirmidhi"
        ),
        DuaItem(
            11, "Starting a Journey", "Travel",
            "سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَٰذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ وَإِنَّا إِلَىٰ رَبِّنَا لَمُنْقَلِبُونَ",
            "پاک ہے وہ ذات جس نے اسے ہمارے تابع کر دیا حالانکہ ہم اس کے قابل نہ تھے، اور بیشک ہمیں اپنے رب ہی کی طرف لوٹنا ہے۔",
            "Glory to Him who subjected this to us, and surely to our Lord we will return.",
            "Surah Az-Zukhruf 43:13-14"
        ),
        DuaItem(
            12, "Morning & Evening Protection", "Protection",
            "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ",
            "اس اللہ کے نام کے ساتھ جس کے نام کی برکت سے زمین و آسمان کی کوئی چیز نقصان نہیں پہنچا سکتی اور وہ خوب سننے والا جاننے والا ہے۔",
            "In the name of Allah, with whose name nothing on earth or heaven can cause harm.",
            "Abu Dawud"
        ),
        DuaItem(
            13, "Ayat-ul-Kursi (Protection)", "Protection",
            "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ",
            "اللہ ہی معبود ہے جس کے سوا کوئی عبادت کے لائق نہیں، وہ زندہ ہے، سب کا تھامنے والا ہے، اسے نہ اونگھ آتی ہے نہ نیند۔",
            "Allah — there is no deity except Him, the Ever-Living, the Sustainer of all existence.",
            "Surah Al-Baqarah 2:255"
        ),
        DuaItem(
            14, "Sayyidul Istighfar", "Forgiveness",
            "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَٰهَ إِلَّا أَنْتَ خَلَقْتَنِي وَأَنَا عَبْدُكَ فَاغْفِرْ لِي",
            "اے اللہ! تو میرا رب ہے، تیرے سوا کوئی معبود نہیں، تو نے مجھے پیدا کیا اور میں تیرا بندہ ہوں، پس مجھے بخش دے۔",
            "O Allah, You are my Lord; none has the right to be worshipped but You. Forgive me.",
            "Sahih al-Bukhari"
        ),
        DuaItem(
            15, "Good in Both Worlds", "Daily",
            "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ",
            "اے ہمارے رب! ہمیں دنیا میں بھی بھلائی دے اور آخرت میں بھی بھلائی دے اور ہمیں آگ کے عذاب سے بچا۔",
            "Our Lord, give us good in this world and good in the Hereafter, and protect us from the Fire.",
            "Surah Al-Baqarah 2:201"
        ),
        DuaItem(
            16, "Relief from Anxiety & Grief", "Protection",
            "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْهَمِّ وَالْحَزَنِ وَالْعَجْزِ وَالْكَسَلِ",
            "اے اللہ! میں تیری پناہ مانگتا ہوں فکر اور غم سے، اور عاجزی اور سستی سے۔",
            "O Allah, I seek refuge in You from worry and grief, helplessness and laziness.",
            "Sahih al-Bukhari"
        ),
        DuaItem(
            17, "After Wudu (Ablution)", "Namaz",
            "أَشْهَدُ أَنْ لَا إِلَٰهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ",
            "میں گواہی دیتا ہوں کہ اللہ کے سوا کوئی معبود نہیں، وہ اکیلا ہے اس کا کوئی شریک نہیں اور محمد ﷺ اس کے بندے اور رسول ہیں۔",
            "I testify that none has the right to be worshipped except Allah, and Muhammad is His messenger.",
            "Sahih Muslim"
        ),
        DuaItem(
            18, "Before Reading Quran", "Namaz",
            "أَعُوذُ بِاللَّهِ مِنَ الشَّيْطَانِ الرَّجِيمِ بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
            "میں شیطان مردود سے اللہ کی پناہ مانگتا ہوں۔ شروع اللہ کے نام سے جو بڑا مہربان نہایت رحم والا ہے۔",
            "I seek refuge with Allah from the accursed Satan. In the name of Allah, Most Gracious, Most Merciful.",
            "Surah An-Nahl 16:98"
        ),
        DuaItem(
            19, "Seeking Forgiveness (Astaghfirullah)", "Forgiveness",
            "أَسْتَغْفِرُ اللَّهَ الْعَظِيمَ الَّذِي لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ وَأَتُوبُ إِلَيْهِ",
            "میں عظمت والے اللہ سے معافی مانگتا ہوں جس کے سوا کوئی معبود نہیں، جو زندہ و قائم رکھنے والا ہے، اور میں اسی کی طرف توبہ کرتا ہوں۔",
            "I seek forgiveness from Allah the Almighty, the Ever-Living, and I repent to Him.",
            "Tirmidhi"
        ),
        DuaItem(
            20, "When Looking in the Mirror", "Daily",
            "اللَّهُمَّ كَمَا حَسَّنْتَ خَلْقِي فَحَسِّنْ خُلُقِي",
            "اے اللہ! جیسا تو نے میری صورت خوبصورت بنائی ہے، ویسے ہی میرے اخلاق بھی خوبصورت بنا دے۔",
            "O Allah, just as You have made my appearance good, make my character good.",
            "Musnad Ahmad"
        ),
        DuaItem(
            21, "When It Rains", "Daily",
            "اللَّهُمَّ صَيِّبًا نَافِعًا",
            "اے اللہ! اسے فائدہ دینے والی بارش بنا دے۔",
            "O Allah, make it a beneficial rain.",
            "Sahih al-Bukhari"
        ),
        DuaItem(
            22, "Visiting the Sick / Shifa", "Protection",
            "أَذْهِبِ الْبَاسَ رَبَّ النَّاسِ اشْفِ وَأَنْتَ الشَّافِي",
            "اے لوگوں کے رب! تکلیف دور کر دے، شفا عطا فرما، تو ہی شفا دینے والا ہے۔",
            "Remove the hardship, O Lord of mankind, and grant healing, for You are the Healer.",
            "Sahih al-Bukhari"
        ),
        DuaItem(
            23, "Dua-e-Qunoot (Opening)", "Namaz",
            "اللَّهُمَّ إِنَّا نَسْتَعِينُكَ وَنَسْتَغْفِرُكَ وَنُؤْمِنُ بِكَ وَنَتَوَكَّلُ عَلَيْكَ",
            "اے اللہ! ہم تجھ سے مدد مانگتے ہیں اور تجھ سے بخشش چاہتے ہیں اور تجھ پر ایمان لاتے ہیں اور تجھ پر بھروسہ کرتے ہیں۔",
            "O Allah, we seek Your help, ask Your forgiveness, believe in You, and put our trust in You.",
            "Sunan Al-Kubra"
        ),
        DuaItem(
            24, "Dua of Prophet Yunus (AS)", "Forgiveness",
            "لَا إِلَٰهَ إِلَّا أَنْتَ سُبْحَانَكَ إِنِّي كُنْتُ مِنَ الظَّالِمِينَ",
            "تیرے سوا کوئی معبود نہیں، تو پاک ہے، بیشک میں ہی ظالموں میں سے ہوں۔",
            "There is no deity except You; exalted are You. Indeed, I have been of the wrongdoers.",
            "Surah Al-Anbiya 21:87"
        )
    )
}
