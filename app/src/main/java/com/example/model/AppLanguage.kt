package com.example.model

enum class AppLanguage(val code: String, val nativeLabel: String) {
    BANGLA("bn", "বাংলা"),
    ARABIC("ar", "العربية"),
    ENGLISH("en", "English");

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: BANGLA
    }
}

enum class ThemeMode(val key: String) {
    SYSTEM("system"),
    LIGHT("light"),
    DARK("dark");

    companion object {
        fun fromKey(key: String?): ThemeMode =
            entries.firstOrNull { it.key == key } ?: SYSTEM
    }
}

data class LocalizedText(
    val bn: String,
    val ar: String,
    val en: String
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.BANGLA -> bn
        AppLanguage.ARABIC -> ar
        AppLanguage.ENGLISH -> en
    }
}

object AppStrings {
    fun appTitle(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "শিয়া ইসলামিক লাইব্রেরি"
        AppLanguage.ARABIC -> "المكتبة الإسلامية الشيعية"
        AppLanguage.ENGLISH -> "Shia Islamic Library"
    }

    fun subtitleBasmala(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "বিসমিল্লাহির রাহমানির রাহিম"
        AppLanguage.ARABIC -> "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ"
        AppLanguage.ENGLISH -> "In the Name of Allah, the Most Merciful"
    }

    fun home(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "হোম"
        AppLanguage.ARABIC -> "الرئيسية"
        AppLanguage.ENGLISH -> "Home"
    }

    fun dua(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "দোয়া"
        AppLanguage.ARABIC -> "الأدعية"
        AppLanguage.ENGLISH -> "Dua"
    }

    fun ziyarat(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "জিয়ারত"
        AppLanguage.ARABIC -> "الزيارات"
        AppLanguage.ENGLISH -> "Ziyarat"
    }

    fun hadith(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "হাদিস"
        AppLanguage.ARABIC -> "الأحاديث"
        AppLanguage.ENGLISH -> "Hadith"
    }

    fun ahkam(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "আহকাম / ফিকহ"
        AppLanguage.ARABIC -> "الأحكام الفقهية"
        AppLanguage.ENGLISH -> "Ahkam / Fiqh"
    }

    fun quran(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "আল-কুরআন"
        AppLanguage.ARABIC -> "القرآن الكريم"
        AppLanguage.ENGLISH -> "Al-Quran"
    }

    fun books(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "ইসলামিক বই"
        AppLanguage.ARABIC -> "الكتب الإسلامية"
        AppLanguage.ENGLISH -> "Islamic Books"
    }

    fun prayerTimes(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "নামাজের সময়"
        AppLanguage.ARABIC -> "أوقات الصلاة"
        AppLanguage.ENGLISH -> "Prayer Times"
    }

    fun qibla(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "কিবলা কম্পাস"
        AppLanguage.ARABIC -> "اتجاه القبلة"
        AppLanguage.ENGLISH -> "Qibla"
    }

    fun tasbih(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "তসবিহ"
        AppLanguage.ARABIC -> "المسبحة"
        AppLanguage.ENGLISH -> "Tasbih"
    }

    fun calendar(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "হিজরি ক্যালেন্ডার"
        AppLanguage.ARABIC -> "التقويم الهجري"
        AppLanguage.ENGLISH -> "Islamic Calendar"
    }

    fun search(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "অনুসন্ধান"
        AppLanguage.ARABIC -> "البحث"
        AppLanguage.ENGLISH -> "Search"
    }

    fun saved(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "সংরক্ষিত"
        AppLanguage.ARABIC -> "المحفوظات"
        AppLanguage.ENGLISH -> "Saved"
    }

    fun settings(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "সেটিংস"
        AppLanguage.ARABIC -> "الإعدادات"
        AppLanguage.ENGLISH -> "Settings"
    }

    fun adminPanel(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "অ্যাডমিন প্যানেল"
        AppLanguage.ARABIC -> "لوحة الإدارة"
        AppLanguage.ENGLISH -> "Admin Panel"
    }

    fun dailyHadith(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "আজকের হাদিস"
        AppLanguage.ARABIC -> "حديث اليوم"
        AppLanguage.ENGLISH -> "Daily Hadith"
    }

    fun dailyDua(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "আজকের দোয়া"
        AppLanguage.ARABIC -> "دعاء اليوم"
        AppLanguage.ENGLISH -> "Daily Dua"
    }

    fun sourceLabel(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "সূত্র / রেফারেন্স"
        AppLanguage.ARABIC -> "المصدر"
        AppLanguage.ENGLISH -> "Source / Reference"
    }

    fun banglaPronunciation(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "বাংলা উচ্চারণ"
        AppLanguage.ARABIC -> "النطق البنغالي"
        AppLanguage.ENGLISH -> "Bangla Pronunciation"
    }

    fun banglaMeaning(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "বাংলা অর্থ"
        AppLanguage.ARABIC -> "الترجمة البنغالية"
        AppLanguage.ENGLISH -> "Bangla Translation"
    }

    fun englishMeaning(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "ইংরেজি অনুবাদ"
        AppLanguage.ARABIC -> "الترجمة الإنجليزية"
        AppLanguage.ENGLISH -> "English Translation"
    }

    fun copy(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "কপি"
        AppLanguage.ARABIC -> "نسخ"
        AppLanguage.ENGLISH -> "Copy"
    }

    fun share(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "শেয়ার"
        AppLanguage.ARABIC -> "مشاركة"
        AppLanguage.ENGLISH -> "Share"
    }

    fun selectMarja(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "মারজা / মুজতাহিদ নির্বাচন"
        AppLanguage.ARABIC -> "اختيار المرجع"
        AppLanguage.ENGLISH -> "Select Marja / Mujtahid"
    }

    fun continueReading(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "পড়া চালিয়ে যান"
        AppLanguage.ARABIC -> "متابعة القراءة"
        AppLanguage.ENGLISH -> "Continue Reading"
    }

    fun offlineReady(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "অফলাইন সংরক্ষিত"
        AppLanguage.ARABIC -> "محفوظ دون إنترنت"
        AppLanguage.ENGLISH -> "Saved Offline"
    }

    fun searchPlaceholder(lang: AppLanguage) = when (lang) {
        AppLanguage.BANGLA -> "দোয়া, জিয়ারত, হাদিস, কুরআন, বই বা আহকাম খুঁজুন..."
        AppLanguage.ARABIC -> "ابحث في الأدعية والزيارات والأحاديث والقرآن والكتب..."
        AppLanguage.ENGLISH -> "Search Dua, Ziyarat, Hadith, Quran, Books, Ahkam..."
    }
}
