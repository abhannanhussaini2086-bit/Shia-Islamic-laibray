package com.example.model

enum class ContentType(
    val key: String,
    val labelBn: String,
    val labelAr: String,
    val labelEn: String
) {
    QURAN("QURAN", "আল-কুরআন", "القرآن الكريم", "Qur'an"),
    HADITH("HADITH", "হাদিস", "حديث شريف", "Hadith"),
    DUA("DUA", "দোয়া", "دعاء", "Dua"),
    ZIYARAT("ZIYARAT", "জিয়ারত", "زيارة", "Ziyarat"),
    SCHOLARLY_OPINION("SCHOLARLY_OPINION", "আলেমদের অভিমত", "رأي علمي", "Scholarly Opinion"),
    FIQH_RULING("FIQH_RULING", "ফিকহি হুকুম (আহকাম)", "حكم فقهي", "Fiqh Ruling");

    fun label(language: AppLanguage): String = when (language) {
        AppLanguage.BANGLA -> labelBn
        AppLanguage.ARABIC -> labelAr
        AppLanguage.ENGLISH -> labelEn
    }
}

enum class HadithGrading(
    val key: String,
    val labelBn: String,
    val labelAr: String,
    val labelEn: String
) {
    AUTHENTIC("AUTHENTIC", "সহিহ / নির্ভরযোগ্য", "صحيح / معتبر", "Authentic (Sahih / Mu'tabar)"),
    RELIABLE("RELIABLE", "হাসান / মুওয়াসসাক", "حسن / موثق", "Reliable (Hasan / Muwaththaq)"),
    DISPUTED("DISPUTED", "মতভেদপূর্ণ সনদ", "مختلف فيه", "Disputed Grading"),
    WEAK("WEAK", "দুর্বল সনদ (দঈফ)", "ضعيف", "Weak Chain (Da'if)"),
    UNATTRIBUTED("UNATTRIBUTED", "মুরসাল / সনদবিহীন", "مرسل / غير مسند", "Unattributed / Mursal");

    fun label(language: AppLanguage): String = when (language) {
        AppLanguage.BANGLA -> labelBn
        AppLanguage.ARABIC -> labelAr
        AppLanguage.ENGLISH -> labelEn
    }

    companion object {
        fun fromKey(key: String?): HadithGrading =
            entries.firstOrNull { it.key == key } ?: UNATTRIBUTED
    }
}

data class MarjaProfile(
    val id: String,
    val nameBn: String,
    val nameAr: String,
    val nameEn: String,
    val titleBn: String,
    val titleAr: String,
    val titleEn: String,
    val primaryBook: String
) {
    fun name(lang: AppLanguage): String = when (lang) {
        AppLanguage.BANGLA -> nameBn
        AppLanguage.ARABIC -> nameAr
        AppLanguage.ENGLISH -> nameEn
    }

    fun title(lang: AppLanguage): String = when (lang) {
        AppLanguage.BANGLA -> titleBn
        AppLanguage.ARABIC -> titleAr
        AppLanguage.ENGLISH -> titleEn
    }
}

object RecognizedMarjas {
    val all = listOf(
        MarjaProfile(
            id = "sistani",
            nameBn = "আয়াতুল্লাহ আল-উজমা সাইয়্যেদ আলী আল-সিস্তানী",
            nameAr = "آية الله العظمى السيد علي الحسيني السيستاني",
            nameEn = "Grand Ayatollah Sayyid Ali al-Sistani",
            titleBn = "নাজাফ আল-আশরাফ হাওজা",
            titleAr = "المرجعية الدينية في النجف الأشرف",
            titleEn = "Hawza of Najaf al-Ashraf",
            primaryBook = "Tawdih al-Masa'il / Minhaj al-Salihin"
        ),
        MarjaProfile(
            id = "khamenei",
            nameBn = "আয়াতুল্লাহ আল-উজমা সাইয়্যেদ আলী খামেনেয়ী",
            nameAr = "آية الله العظمى السيد علي الحسيني الخامنئي",
            nameEn = "Grand Ayatollah Sayyid Ali Khamenei",
            titleBn = "কোম ইসলামিক সেমিনারি",
            titleAr = "حوزة قم العلمية",
            titleEn = "Islamic Seminary of Qom",
            primaryBook = "Ajwibat al-Istifta'at (Practical Laws of Islam)"
        ),
        MarjaProfile(
            id = "makarem",
            nameBn = "আয়াতুল্লাহ আল-উজমা নাসের মাকারেম শিরাজী",
            nameAr = "آية الله العظمى الشيخ ناصر مكارم الشيرازي",
            nameEn = "Grand Ayatollah Naser Makarem Shirazi",
            titleBn = "কোম হাওজা",
            titleAr = "حوزة قم المقدسة",
            titleEn = "Qom Seminary",
            primaryBook = "Tawdih al-Masa'il (Makarem)"
        ),
        MarjaProfile(
            id = "wahid",
            nameBn = "আয়াতুল্লাহ আল-উজমা হুসাইন ওয়াহিদ খোরাসানী",
            nameAr = "آية الله العظمى الشيخ حسين الوحيد الخراساني",
            nameEn = "Grand Ayatollah Hossein Wahid Khorasani",
            titleBn = "কোম হাওজা",
            titleAr = "حوزة قم المقدسة",
            titleEn = "Qom Seminary",
            primaryBook = "Tawdih al-Masa'il / Minhaj al-Salihin"
        ),
        MarjaProfile(
            id = "fayadh",
            nameBn = "আয়াতুল্লাহ আল-উজমা মুহাম্মাদ ইসহাক আল-ফায়াদ",
            nameAr = "آية الله العظمى الشيخ محمد إسحاق الفياض",
            nameEn = "Grand Ayatollah Muhammad Ishaq al-Fayadh",
            titleBn = "নাজাফ আল-আশরাফ হাওজা",
            titleAr = "النجف الأشرف",
            titleEn = "Najaf al-Ashraf Seminary",
            primaryBook = "Minhaj al-Salihin (Al-Fayadh)"
        )
    )

    fun findById(id: String?): MarjaProfile =
        all.firstOrNull { it.id == id } ?: all.first()
}
