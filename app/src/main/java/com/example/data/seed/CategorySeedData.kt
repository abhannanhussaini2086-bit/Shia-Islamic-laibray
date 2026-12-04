package com.example.data.seed

import com.example.data.local.AdminUserRecordEntity
import com.example.data.local.AnnouncementEntity
import com.example.data.local.CategoryEntity

object CategorySeedData {
    val categories = listOf(
        // Dua categories
        CategoryEntity("dua_daily", "DUA", "দৈনন্দিন দোয়া", "الأدعية اليومية", "Daily Duas", 1),
        CategoryEntity("dua_morning_evening", "DUA", "সকাল ও সন্ধ্যার দোয়া", "أدعية الصباح والمساء", "Morning & Evening Duas", 2),
        CategoryEntity("dua_major", "DUA", "প্রসিদ্ধ শিয়া দোয়া", "الأدعية المشهورة", "Major Authentic Duas", 3),
        CategoryEntity("dua_ramadan", "DUA", "রমজানের দোয়া", "أدعية شهر رمضان", "Ramadan Duas", 4),
        CategoryEntity("dua_ziyarat_related", "DUA", "জিয়ারত সম্পর্কিত দোয়া", "أدعية الزيارات", "Ziyarat-Related Duas", 5),
        CategoryEntity("dua_other", "DUA", "অন্যান্য নির্ভরযোগ্য দোয়া", "أدعية مأثورة أخرى", "Other Authentic Shia Duas", 6),

        // Ziyarat categories
        CategoryEntity("ziyarat_karbala", "ZIYARAT", "কারবালা ও ইমাম হুসাইন (আ.)", "زيارات الإمام الحسين (ع)", "Imam Hussain (a.s.) & Karbala", 1),
        CategoryEntity("ziyarat_jamea", "ZIYARAT", "জামেয়া ও সাধারণ জিয়ারত", "الزيارات الجامعة", "Jame'a & General Ziyarat", 2),
        CategoryEntity("ziyarat_imams", "ZIYARAT", "মাসুম ইমামগণ (আ.)", "زيارات الأئمة المعصومين (ع)", "Imams of Ahl al-Bayt (a.s.)", 3),
        CategoryEntity("ziyarat_ahlulbayt", "ZIYARAT", "ফাতেমা যাহরা (সা.আ.) ও আহলে বাইত", "الزهراء (ع) وأهل البيت", "Fatima Zahra (s.a.) & Ahl al-Bayt", 4),

        // Ahkam sections (18 requested sections)
        CategoryEntity("taharah", "AHKAM", "তাহারাত (পবিত্রতা)", "الطهارة", "Taharah", 1),
        CategoryEntity("wudu", "AHKAM", "ওজু", "الوضوء", "Wudu", 2),
        CategoryEntity("ghusl", "AHKAM", "গোসল", "الغسل", "Ghusl", 3),
        CategoryEntity("tayammum", "AHKAM", "তায়াম্মুম", "التيمم", "Tayammum", 4),
        CategoryEntity("salah", "AHKAM", "সালাত (নামাজ)", "الصلاة", "Salah", 5),
        CategoryEntity("fasting", "AHKAM", "রোজা (সিয়াম)", "الصوم", "Fasting", 6),
        CategoryEntity("khums", "AHKAM", "খুমুস", "الخمس", "Khums", 7),
        CategoryEntity("zakat", "AHKAM", "জাকাত", "الزكاة", "Zakat", 8),
        CategoryEntity("hajj", "AHKAM", "হজ", "الحج", "Hajj", 9),
        CategoryEntity("umrah", "AHKAM", "ওমরাহ", "العمرة", "Umrah", 10),
        CategoryEntity("marriage", "AHKAM", "বিবাহ", "النكاح", "Marriage", 11),
        CategoryEntity("divorce", "AHKAM", "তালাক", "الطلاق", "Divorce", 12),
        CategoryEntity("business", "AHKAM", "ব্যবসা ও লেনদেন", "المعاملات", "Business Transactions", 13),
        CategoryEntity("inheritance", "AHKAM", "মিরাস (উত্তরাধিকার)", "المواريث", "Inheritance", 14),
        CategoryEntity("food_drink", "AHKAM", "খাদ্য ও পানীয়", "الأطعمة والأشربة", "Food and Drink", 15),
        CategoryEntity("dress", "AHKAM", "পোশাক ও পর্দা", "اللباس", "Dress", 16),
        CategoryEntity("daily_rulings", "AHKAM", "দৈনন্দিন ইসলামিক হুকুম", "الأحكام اليومية", "Daily Islamic Rulings", 17),
        CategoryEntity("qa", "AHKAM", "প্রশ্ন ও উত্তর (ইসতিফতা)", "الاستفتاءات", "Questions & Answers", 18)
    )

    val announcements = listOf(
        AnnouncementEntity(
            id = "ann_welcome",
            titleBn = "শিয়া ইসলামিক লাইব্রেরিতে স্বাগতম",
            titleAr = "أهلاً بكم في المكتبة الإسلامية الشيعية",
            titleEn = "Welcome to Shia Islamic Library",
            bodyBn = "এই অ্যাপের সকল দোয়া, জিয়ারত, হাদিস ও ফিকহি মাসআলা নির্ভরযোগ্য মূল শিয়া গ্রন্থের রেফারেন্সসহ সংকলিত। কুরআন ও আপডেট প্যাক অফলাইনে সংরক্ষণ করা যায়।",
            bodyAr = "جميع الأدعية والزيارات والأحاديث والأحكام في هذا التطبيق موثقة بمصادرها الأصلية المعتبرة.",
            bodyEn = "All duas, ziyarat, hadith, and fiqh rulings in this library cite verified classical Shia sources. You can save Surahs and content packs for offline reading.",
            createdAtMillis = 1767225600000L,
            isPinned = true
        )
    )

    val initialAdminUsers = listOf(
        AdminUserRecordEntity(
            id = "admin_primary",
            displayName = "Library Administrator",
            handle = "admin@shialibrary.local",
            role = "ADMIN",
            active = true,
            createdAtMillis = 1767225600000L
        ),
        AdminUserRecordEntity(
            id = "editor_bengali",
            displayName = "Bangla Translation Reviewer",
            handle = "translator.bn@shialibrary.local",
            role = "EDITOR",
            active = true,
            createdAtMillis = 1767225600000L
        )
    )
}
