package com.example.data

object AcademyAndPlansData {
    val courses = listOf(
        AcademyCourse(
            id = "quran",
            title = "Quran",
            arabicTitle = "القرآن الکریم",
            description = "Qaida Noorania, Nazra Quran with proper Tajweed rules, and structured Hifz-ul-Quran memorization for kids and adults.",
            duration = "Flexible • 30–45 min/day",
            schedule = "Mon–Fri • 1-on-1 Live Classes"
        ),
        AcademyCourse(
            id = "arabic",
            title = "Arabic",
            arabicTitle = "اللغة العربية",
            description = "Quranic Arabic grammar, vocabulary building, reading fluency, and practical spoken Arabic tailored for Urdu & English learners.",
            duration = "6–12 Months Track",
            schedule = "3 or 5 Days/Week"
        ),
        AcademyCourse(
            id = "islamic_studies",
            title = "Islamic Studies",
            arabicTitle = "العلوم الإسلامية",
            description = "Essential Fiqh, Namaz & Wudu guidance, Masnoon Duain, Prophets' stories (Seerah), and Islamic manners (Adab).",
            duration = "Ongoing Guided Levels",
            schedule = "Weekend & Weekday Slots"
        )
    )

    val teachers = listOf(
        TeacherInfo(
            name = "Qari Umar Shahzad",
            role = "Principal & Senior Tajweed Teacher",
            experience = "8+ Years Teaching Experience",
            languages = "Urdu • Arabic • English"
        ),
        TeacherInfo(
            name = "Maulana Hafiz Bilal",
            role = "Hifz & Islamic Studies Scholar",
            experience = "Certified Huffaz Mentor",
            languages = "Urdu • Arabic"
        ),
        TeacherInfo(
            name = "Ustadah Ayesha",
            role = "Female Quran & Kids Qaida Instructor",
            experience = "Dedicated Sisters & Kids Classes",
            languages = "Urdu • English"
        )
    )

    val plans = listOf(
        SubscriptionPlan(
            id = "student",
            name = "Student Plan",
            price = "$1",
            billingCycle = "/ Month",
            badge = "POPULAR",
            features = listOf(
                "Ad-free premium Quran Pak reading experience",
                "Unlimited offline Surah caching & Urdu translation",
                "Priority Basri Academy class support on WhatsApp",
                "Complete 24+ daily Duain with audio recitation",
                "Saved Tasbeeh history & progress tracking"
            )
        ),
        SubscriptionPlan(
            id = "teacher",
            name = "Teacher Plan",
            price = "$5",
            billingCycle = "/ Lifetime",
            badge = "BEST VALUE",
            features = listOf(
                "One-time lifetime access — no monthly renewals",
                "All Student Plan features unlocked permanently",
                "Priority Basri Academy Teacher & Student Portal updates",
                "Direct WhatsApp verification & support line",
                "Early access to new Tafseer & Arabic courses"
            )
        )
    )

    val dhikrOptions = listOf(
        DhikrOption("SubhanAllah", "سُبْحَانَ اللَّهِ", "اللہ پاک ہے"),
        DhikrOption("Alhamdulillah", "الْحَمْدُ لِلَّهِ", "تمام تعریفیں اللہ کے لیے ہیں"),
        DhikrOption("Allahu Akbar", "اللَّهُ أَكْبَرُ", "اللہ سب سے بڑا ہے"),
        DhikrOption("Astaghfirullah", "أَسْتَغْفِرُ اللَّهَ", "میں اللہ سے معافی مانگتا ہوں"),
        DhikrOption("Durood Sharif", "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ", "اے اللہ محمد ﷺ پر رحمت بھیج")
    )
}
