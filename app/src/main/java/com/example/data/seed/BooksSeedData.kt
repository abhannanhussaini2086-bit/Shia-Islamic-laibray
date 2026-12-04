package com.example.data.seed

import com.example.data.local.BookChapterEntity
import com.example.data.local.BookEntity

object BooksSeedData {
    val books = listOf(
        BookEntity(
            id = "book_nahj",
            categoryKey = "nahj_al_balagha",
            titleBn = "নাহজুল বালাগাহ (বাগ্মিতার রাজপথ)",
            titleAr = "نهج البلاغة",
            titleEn = "Nahj al-Balagha (Peak of Eloquence)",
            authorBn = "সংকলন: শরিফ আর-রাদী (ইমাম আলী আ.-এর খুতবা, পত্র ও হিকমত)",
            authorAr = "جمع الشريف الرضي (من كلام أمير المؤمنين علي ع)",
            authorEn = "Compiled by Al-Sharif al-Radi (Sermons, Letters & Sayings of Imam Ali a.s.)",
            licenseInfo = "Public Domain Classical Text (4th/10th Century CE)",
            sourceReference = "Classical Edition (Subhi al-Salih / Dar al-Kitab al-Lubnani)",
            descriptionBn = "আমিরুল মুমিনীন ইমাম আলী (আ.)-এর ২৪১টি খুতবা, ৭৯টি পত্র এবং ৪৮০টি প্রজ্ঞাময় বাণীর কালজয়ী সংকলন।",
            descriptionAr = "مختارات من خطب ورسائل وحكم أمير المؤمنين علي بن أبي طالب (ع).",
            descriptionEn = "Classical compilation of Imam Ali's (a.s.) sermons, epistles (including Letter 53 to Malik al-Ashtar), and maxims."
        ),
        BookEntity(
            id = "book_sahifa",
            categoryKey = "sahifa_sajjadiya",
            titleBn = "সহিফা আল-সাজ্জাদিয়া",
            titleAr = "الصحيفة السجادية الكاملة",
            titleEn = "Al-Sahifa al-Sajjadiyya",
            authorBn = "ইমাম আলী জয়নুল আবেদীন (আ.)",
            authorAr = "الإمام علي بن الحسين زين العابدين (ع)",
            authorEn = "Imam Ali ibn al-Hussain Zayn al-Abidin (a.s.)",
            licenseInfo = "Public Domain Classical Devotional Text",
            sourceReference = "Standard 54-Supplication Recension (Mutawatir Shia Transmission)",
            descriptionBn = "'যাবূরে আলে মুহাম্মাদ' নামে খ্যাত ৫৪টি গভীর আধ্যাত্মিক দোয়ার সংকলন।",
            descriptionAr = "المعروفة بزبور آل محمد، وتضم أربعة وخمسين دعاءً شريفاً.",
            descriptionEn = "Known as the 'Psalms of the Household of Muhammad' — 54 profound supplications on theology, ethics, and devotion."
        ),
        BookEntity(
            id = "book_alkafi",
            categoryKey = "al_kafi",
            titleBn = "আল-কাফি (উসুল, ফুরু ও রওদা)",
            titleAr = "الكافي",
            titleEn = "Al-Kafi",
            authorBn = "সিকাতুল ইসলাম শায়খ মুহাম্মাদ ইবনে ইয়াকুব আল-কুলাইনী (রহ.)",
            authorAr = "ثقة الإسلام محمد بن يعقوب الكليني",
            authorEn = "Shaykh Muhammad ibn Ya'qub al-Kulayni (d. 329 AH)",
            licenseInfo = "Public Domain Classical Hadith Compilation",
            sourceReference = "Dar al-Kutub al-Islamiyyah 8-Vol. Critical Edition",
            descriptionBn = "শিয়া ইসলামের 'কুতুব আল-আরবাআহ' বা চারটি প্রধান হাদিস গ্রন্থের প্রথম ও সর্বাধিক সমাদৃত সংকলন।",
            descriptionAr = "أول وأهم الكتب الأربعة المعتمدة في الحديث الشيعي الإمامي.",
            descriptionEn = "The first and foremost of the Four Major Shia Hadith Collections (Al-Kutub al-Arba'ah), spanning Usul, Furu, and Rawdah."
        ),
        BookEntity(
            id = "book_faqih",
            categoryKey = "man_la_yahduruhu",
            titleBn = "মান লা ইয়াহদুরুহুল ফাকিহ",
            titleAr = "من لا يحضره الفقيه",
            titleEn = "Man La Yahduruhu al-Faqih",
            authorBn = "শায়খ আস-সাদুক (রহ.)",
            authorAr = "الشيخ الصدوق محمد بن علي بن بابويه القمي",
            authorEn = "Shaykh al-Saduq (d. 381 AH)",
            licenseInfo = "Public Domain Classical Hadith & Fiqh Text",
            sourceReference = "Jami'ah al-Mudarrisin Qom Edition (4 Vols.)",
            descriptionBn = "যাদের নিকট সরাসরি ফকিহ উপস্থিত নেই তাদের জন্য নির্ভরযোগ্য হাদিস ও মাসআলার দ্বিতীয় প্রধান শিয়া গ্রন্থ।",
            descriptionAr = "ثاني الكتب الأربعة، صنفه الشيخ الصدوق في الأحكام الشرعية.",
            descriptionEn = "Second of the Four Major Shia Hadith Books ('For Him Who Has No Jurist Present'), compiling foundational legal traditions."
        ),
        BookEntity(
            id = "book_tahdhib",
            categoryKey = "tahdhib_al_ahkam",
            titleBn = "তাহজীব আল-আহকাম",
            titleAr = "تهذيب الأحكام",
            titleEn = "Tahdhib al-Ahkam",
            authorBn = "শায়খুত তায়িফাহ মুহাম্মাদ ইবনুল হাসান আল-তুসী (রহ.)",
            authorAr = "شيخ الطائفة أبو جعفر محمد بن الحسن الطوسي",
            authorEn = "Shaykh al-Tusi (d. 460 AH)",
            licenseInfo = "Public Domain Classical Jurisprudence Text",
            sourceReference = "Najaf / Tehran 10-Volume Edition",
            descriptionBn = "কুতুব আল-আরবাআহ-র তৃতীয় গ্রন্থ—ফিকহ, ইবাদত ও জিয়ারত সম্পর্কিত ১৩,৫৯০টির বেশি হাদিসের সমন্বয়।",
            descriptionAr = "ثالث الكتب الأربعة، شرح فيه الشيخ الطوسي المقنعة للشيخ المفيد.",
            descriptionEn = "Third of the Four Major Collections, systematically examining practical legal traditions and Ziyarat narrations."
        ),
        BookEntity(
            id = "book_istibsar",
            categoryKey = "al_istibsar",
            titleBn = "আল-ইস্তিবসার",
            titleAr = "الاستبصار فيما اختلف من الأخبار",
            titleEn = "Al-Istibsar",
            authorBn = "শায়খুত তায়িফাহ আল-তুসী (রহ.)",
            authorAr = "شيخ الطائفة أبو جعفر الطوسي",
            authorEn = "Shaykh al-Tusi (d. 460 AH)",
            licenseInfo = "Public Domain Classical Jurisprudence Text",
            sourceReference = "Standard 4-Volume Critical Edition",
            descriptionBn = "কুতুব আল-আরবাআহ-র চতুর্থ গ্রন্থ, যেখানে আপাতবিরোধী হাদিসসমূহের সমন্বয় ও বিচার-বিশ্লেষণ করা হয়েছে।",
            descriptionAr = "رابع الكتب الأربعة في الجمع بين الأخبار المتعارضة.",
            descriptionEn = "Fourth of the Four Major Shia Books, dedicated to reconciling and analyzing seemingly divergent legal traditions."
        ),
        BookEntity(
            id = "book_bihar",
            categoryKey = "bihar_al_anwar",
            titleBn = "বিহার আল-আনওয়ার (আলোর সমুদ্র)",
            titleAr = "بحار الأنوار",
            titleEn = "Bihar al-Anwar",
            authorBn = "আল্লামা মুহাম্মাদ বাকির আল-মাজলিসী (রহ.)",
            authorAr = "العلامة محمد باقر المجلسي",
            authorEn = "Allamah Muhammad Baqir al-Majlisi (d. 1111 AH)",
            licenseInfo = "Public Domain Classical Encyclopedia",
            sourceReference = "Beirut / Tehran 110-Volume Classical Edition",
            descriptionBn = "ইসলামের ইতিহাস, তাফসির, আকাইদ, দোয়া, আখলাক ও আহলে বাইতের জীবনী নিয়ে ১১০ খণ্ডের বিশ্বকোষ।",
            descriptionAr = "موسوعة حديثية وتاريخية كبرى في تراث أهل البيت (ع).",
            descriptionEn = "Monumental 110-volume classical encyclopedia preserving Shia narrations, history, exegesis, and supplications."
        ),
        BookEntity(
            id = "book_mafatih",
            categoryKey = "mafatih_al_jinan",
            titleBn = "মাফাতিহুল জিনান (জান্নাতের চাবিকাঠি)",
            titleAr = "مفاتيح الجنان",
            titleEn = "Mafatih al-Jinan",
            authorBn = "শায়খ আব্বাস আল-কুম্মী (রহ.)",
            authorAr = "الشيخ عباس القمي",
            authorEn = "Shaykh Abbas al-Qummi (d. 1941 CE)",
            licenseInfo = "Public Domain Classical Devotional Manual",
            sourceReference = "Original Arabic Compilation & Open Public-Domain Excerpts",
            descriptionBn = "শিয়া মুসলমানদের সর্বাধিক প্রচলিত দোয়া, জিয়ারত, আমল ও মুনাজাতের নির্ভরযোগ্য গ্রন্থ।",
            descriptionAr = "أشهر كتاب جامع للأدعية والأعمال والزيارات المأثورة.",
            descriptionEn = "The classic compendium of authentic Shia supplications, seasonal devotions, and Ziyarat across the Islamic year."
        ),
        BookEntity(
            id = "book_huquq",
            categoryKey = "other_books",
            titleBn = "রিসালাতুল হুকুক (অধিকারের সনদ)",
            titleAr = "رسالة الحقوق",
            titleEn = "Risalat al-Huquq (Treatise on Rights)",
            authorBn = "ইমাম আলী জয়নুল আবেদীন (আ.)",
            authorAr = "الإمام زين العابدين علي بن الحسين (ع)",
            authorEn = "Imam Ali Zayn al-Abidin (a.s.)",
            licenseInfo = "Public Domain Classical Ethical Treatise",
            sourceReference = "Tuhaf al-Uqul & Al-Khisal",
            descriptionBn = "আল্লাহ, নিজের অঙ্গ-প্রত্যঙ্গ, পিতা-মাতা, সন্তান, প্রতিবেশী ও সমাজের ৫০টি অধিকারের অনন্য সনদ।",
            descriptionAr = "الرسالة الشاملة في الحقوق الخمسين الفردية والاجتماعية.",
            descriptionEn = "Classic 50-part treatise detailing rights owed to God, one's own faculties, family, teachers, neighbors, and society."
        )
    )

    val chapters = listOf(
        // Nahj al-Balagha
        BookChapterEntity(
            id = "ch_nahj_1",
            bookId = "book_nahj",
            chapterOrder = 1,
            titleBn = "খুতবা ১: সৃষ্টির সূচনা ও তাওহীদ",
            titleAr = "الخطبة الأولى: في التوحيد وبداية الخلق",
            titleEn = "Sermon 1: Praise of Allah and Creation of the Universe",
            contentAr = "الْحَمْدُ لِلَّهِ الَّذِي لَا يَبْلُغُ مِدْحَتَهُ الْقَائِلُونَ، وَلَا يُحْصِي نَعْمَاءَهُ الْعَادُّونَ، وَلَا يُؤَدِّي حَقَّهُ الْمُجْتَهِدُونَ، الَّذِي لَا يُدْرِكُهُ بُعْدُ الْهِمَمِ، وَلَا يَنَالُهُ غَوْصُ الْفِطَنِ...",
            contentBn = "সকল প্রশংসা সেই আল্লাহর জন্য যাঁর প্রশংসা বক্তারা সম্পূর্ণরূপে আদায় করতে পারে না, যাঁর নেয়ামত গণনাকারীরা গণনা করে শেষ করতে পারে না এবং প্রচেষ্টাকারীরা যাঁর হক পূর্ণরূপে আদায় করতে অক্ষম। উচ্চাকাঙ্ক্ষার দূরত্ব তাঁকে নাগাল পায় না এবং বুদ্ধির গভীরতা তাঁকে স্পর্শ করতে পারে না। সৃষ্টির সূচনা ও তাওহীদ সম্পর্কে এটি ইমাম আলী (আ.)-এর প্রথম প্রসিদ্ধ খুতবা।",
            contentEn = "Praise be to Allah, Whose worth cannot be described by speakers, Whose blessings cannot be counted by calculators, and Whose claim to obedience cannot be satisfied by those who strive—He Whom the height of intellectual courage cannot appreciate and the diving of understanding cannot reach...",
            sourceNote = "Nahj al-Balagha, Sermon 1"
        ),
        BookChapterEntity(
            id = "ch_nahj_2",
            bookId = "book_nahj",
            chapterOrder = 2,
            titleBn = "পত্র ৫৩: মালিক আল-আশতারের প্রতি শাসননীতি",
            titleAr = "الكتاب ٥٣: عهده (ع) لمالك الأشتر",
            titleEn = "Letter 53: Covenant of Governance to Malik al-Ashtar",
            contentAr = "أَشْعِرْ قَلْبَكَ الرَّحْمَةَ لِلرَّعِيَّةِ، وَالْمَحَبَّةَ لَهُمْ، وَاللُّطْفَ بِهِمْ، وَلَا تَكُونَنَّ عَلَيْهِمْ سَبُعاً ضَارِياً تَغْتَنِمُ أَكْلَهُمْ، فَإِنَّهُمْ صِنْفَانِ: إِمَّا أَخٌ لَكَ فِي الدِّينِ، وَإِمَّا نَظِيرٌ لَكَ فِي الْخَلْقِ.",
            contentBn = "তোমার হৃদয়ে প্রজাদের প্রতি দয়া, ভালোবাসা ও কোমলতা জাগ্রত করো। কখনোই তাদের ওপর হিংস্র পশুর মতো হয়ো না যে তাদের গ্রাস করাকে সুযোগ মনে করে; কারণ মানুষ দুই প্রকার: হয় সে দ্বীনে তোমার ভাই, অথবা সৃষ্টিতে তোমার সমতুল্য।",
            contentEn = "Habituate your heart to mercy for the subjects, and to affection and kindness for them. Do not stand over them like greedy beasts who feel it is enough to devour them, since they are of two kinds: either your brother in religion or one like you in creation.",
            sourceNote = "Nahj al-Balagha, Letter 53"
        ),
        // Sahifa Sajjadiya
        BookChapterEntity(
            id = "ch_sahifa_1",
            bookId = "book_sahifa",
            chapterOrder = 1,
            titleBn = "দোয়া ১: আল্লাহর প্রশংসা ও তাওহীদ",
            titleAr = "الدعاء الأول: في التحميد لله عز وجل",
            titleEn = "Supplication 1: In Praise of Allah",
            contentAr = "الْحَمْدُ لِلَّهِ الْأَوَّلِ بِلَا أَوَّلٍ كَانَ قَبْلَهُ، وَالْآخِرِ بِلَا آخِرٍ يَكُونُ بَعْدَهُ، الَّذِي قَصُرَتْ عَنْ رُؤْيَتِهِ أَبْصَارُ النَّاظِرِينَ، وَعَجَزَتْ عَنْ نَعْتِهِ أَوْهَامُ الْوَاصِفِينَ.",
            contentBn = "সকল প্রশংসা সেই আল্লাহর জন্য, যিনি প্রথম—তাঁর পূর্বে কোনো প্রথম ছিল না; এবং যিনি শেষ—তাঁর পরে কোনো শেষ নেই। দর্শকদের দৃষ্টি তাঁকে দেখতে অক্ষম এবং বর্ণনাকারীদের কল্পনা তাঁর গুণাবলি বর্ণনায় অপারগ।",
            contentEn = "Praise belongs to Allah, the First, without a first before Him, the Last, without a last after Him. Beholders' eyes fall short of seeing Him, and describers' imaginations are not able to depict Him.",
            sourceNote = "Al-Sahifa al-Sajjadiyya, Supplication 1"
        ),
        // Al-Kafi
        BookChapterEntity(
            id = "ch_alkafi_1",
            bookId = "book_alkafi",
            chapterOrder = 1,
            titleBn = "কিতাবুল আকল ওয়াল জাহল: বুদ্ধি ও জ্ঞানের মর্যাদা",
            titleAr = "كتاب العقل والجهل",
            titleEn = "Book of Intellect and Ignorance (Kitab al-Aql)",
            contentAr = "عَنْ أَبِي عَبْدِ اللَّهِ (ع) قَالَ: الْعَقْلُ مَا عُبِدَ بِهِ الرَّحْمَٰنُ وَاكْتُسِبَ بِهِ الْجِنَانُ.",
            contentBn = "ইমাম জাফর আল-সাদিক (আ.) বলেছেন: 'আকল (বুদ্ধি-বিবেক) হলো তাই যার মাধ্যমে পরম করুণাময় আল্লাহর ইবাদত করা হয় এবং জান্নাত অর্জন করা হয়।' উসুল আল-কাফির প্রথম অধ্যায় আকল ও জ্ঞানের গুরুত্ব দিয়ে শুরু হয়েছে।",
            contentEn = "Imam Ja'far al-Sadiq (a.s.) said: 'Intellect (al-Aql) is that through which the All-Merciful is worshipped and Paradise is earned.' Al-Kulayni opens Al-Kafi with the Book of Intellect and Ignorance.",
            sourceNote = "Al-Kafi, Vol. 1, Kitab al-Aql wa al-Jahl, Hadith 3"
        ),
        // Man La Yahduruhu al-Faqih
        BookChapterEntity(
            id = "ch_faqih_1",
            bookId = "book_faqih",
            chapterOrder = 1,
            titleBn = "ভূমিকা: গ্রন্থ রচনার উদ্দেশ্য ও ইবাদতের ফিকহ",
            titleAr = "مقدمة الشيخ الصدوق وباب المياه والطهارة",
            titleEn = "Author's Preface & Purity Traditions",
            contentAr = "إِنَّمَا صَنَّفْتُ هَٰذَا الْكِتَابَ لِأَجْعَلَهُ لِمَنْ لَا يَحْضُرُهُ الْفَقِيهُ عَوْناً وَمَرْجِعاً بِمَا أُفْتِي بِهِ وَأَحْكُمُ بِصِحَّتِهِ.",
            contentBn = "শায়খ আস-সাদুক (রহ.) ভূমিকায় উল্লেখ করেছেন যে তিনি এই গ্রন্থটি সংকলন করেছেন এমন মুমিনদের জন্য নির্ভরযোগ্য সহায়িকা হিসেবে যাঁদের নিকট সরাসরি ফকিহ উপস্থিত নেই—যেখানে তিনি সেইসব হাদিস সংকলন করেছেন যা ফতোয়ার ভিত্তি হিসেবে সহিহ বলে গণ্য।",
            contentEn = "Shaykh al-Saduq states in his preface that he compiled this work as a practical legal reference for believers who lack immediate access to a jurist, selecting traditions he deems authentic bases for legal practice.",
            sourceNote = "Man La Yahduruhu al-Faqih, Vol. 1, Preface"
        ),
        // Tahdhib al-Ahkam
        BookChapterEntity(
            id = "ch_tahdhib_1",
            bookId = "book_tahdhib",
            chapterOrder = 1,
            titleBn = "তাহারাত ও নামাজের সনদ বিশ্লেষণ",
            titleAr = "كتاب الطهارة وباب المزار",
            titleEn = "Book of Purity & Pilgrimage Protocols",
            contentAr = "ذَكَرَ الشَّيْخُ الطُّوسِيُّ فِي تَهْذِيبِ الْأَحْكَامِ الْأَخْبَارَ الْمُتَعَلِّقَةَ بِالْوُضُوءِ وَالصَّلَاةِ وَالزِّيَارَاتِ مَعَ بَيَانِ وُجُوهِ الْجَمْعِ بَيْنَهَا.",
            contentBn = "শায়খ আল-তুসী (রহ.) তাহজীব আল-আহকামে ওজু, গোসল, নামাজ এবং জিয়ারতে আরবাঈন ও ওয়ারিসের মতো প্রসিদ্ধ জিয়ারতগুলোর সনদ ও ফিকহি ব্যাখ্যা সুবিন্যস্ত করেছেন।",
            contentEn = "Shaykh al-Tusi systematically presents legal narrations on ritual purity, prayer, and major Ziyarat texts (such as Ziyarat Arbaeen and Warith) alongside analytical reconciliation.",
            sourceNote = "Tahdhib al-Ahkam, Vol. 1 & Vol. 6"
        ),
        // Al-Istibsar
        BookChapterEntity(
            id = "ch_istibsar_1",
            bookId = "book_istibsar",
            chapterOrder = 1,
            titleBn = "বিরোধপূর্ণ হাদিস সমন্বয়ের মূলনীতি",
            titleAr = "منهج الجمع بين الروايات المختلفة",
            titleEn = "Methodology of Reconciling Divergent Narrations",
            contentAr = "قَسَّمَ الشَّيْخُ الطُّوسِيُّ الرِّوَايَاتِ الْمُخْتَلِفَةَ إِلَىٰ مَا يُمْكِنُ حَمْلُهُ عَلَى التَّقِيَّةِ أَوِ الْخُصُوصِ أَوِ الِاسْتِحْبَابِ.",
            contentBn = "আল-ইস্তিবসারে শায়খ আল-তুসী দেখিয়েছেন কীভাবে আপাতদৃষ্টিতে ভিন্ন দুটি হাদিসকে কুরআন, মুতাওয়াতির সুন্নাহ, আম-খাস (সাধারণ ও বিশেষ) এবং ফরজ-মুস্তাহাবের ভিত্তিতে সমন্বয় করা যায়।",
            contentEn = "In Al-Istibsar, Shaykh al-Tusi classifies narrations showing apparent differences and demonstrates classical juristic reconciliation through general/specific rules, recommendation vs. obligation, and contextual analysis.",
            sourceNote = "Al-Istibsar, Vol. 1, Introduction"
        ),
        // Bihar al-Anwar
        BookChapterEntity(
            id = "ch_bihar_1",
            bookId = "book_bihar",
            chapterOrder = 1,
            titleBn = "কিতাবুল ইলম: জ্ঞান অন্বেষণের ফজিলত",
            titleAr = "كتاب العلم وفضل العلماء",
            titleEn = "Volume 1: Book of Knowledge and Wisdom",
            contentAr = "قَالَ رَسُولُ اللَّهِ (ص): طَلَبُ الْعِلْمِ فَرِيضَةٌ عَلَىٰ كُلِّ مُسْلِمٍ.",
            contentBn = "বিহার আল-আনওয়ারের প্রথম খণ্ড জ্ঞান ও বিবেকের মর্যাদা দিয়ে শুরু হয়েছে, যেখানে মহানবী (সা.)-এর বাণী উদ্ধৃত হয়েছে: 'প্রত্যেক মুসলিমের ওপর জ্ঞান অন্বেষণ করা ফরজ।'",
            contentEn = "Bihar al-Anwar opens with the Book of Intellect and Knowledge, citing the Prophetic tradition: 'Seeking knowledge is an obligation upon every Muslim.'",
            sourceNote = "Bihar al-Anwar, Vol. 1, Kitab al-Ilm"
        ),
        // Mafatih al-Jinan
        BookChapterEntity(
            id = "ch_mafatih_1",
            bookId = "book_mafatih",
            chapterOrder = 1,
            titleBn = "তা'কিবাত: প্রত্যেক নামাজের পরের আমল ও তসবিহে ফাতেমাহ",
            titleAr = "تعقيبات الصلاة المشتركة وتسبيح الزهراء (ع)",
            titleEn = "Post-Prayer Supplications & Tasbih of Fatima (s.a.)",
            contentAr = "اللَّهُ أَكْبَرُ (٣٤ مَرَّةً)، الْحَمْدُ لِلَّهِ (٣٣ مَرَّةً)، سُبْحَانَ اللَّهِ (٣٣ مَرَّةً).",
            contentBn = "মাফাতিহুল জিনানের প্রথম অধ্যায়ে ফরজ নামাজের পর তসবিহে হযরত ফাতেমা যাহরা (সা.আ.) পাঠ করার ফজিলত বর্ণিত হয়েছে: ৩৪ বার 'আল্লাহু আকবার', ৩৩ বার 'আলহামদুলিল্লাহ' এবং ৩৩ বার 'সুবহানাল্লাহ'।",
            contentEn = "The opening chapter of Mafatih al-Jinan details post-prayer devotions, foremost among them the Tasbih of Lady Fatima al-Zahra (s.a.): 34x Allahu Akbar, 33x Alhamdulillah, 33x Subhanallah.",
            sourceNote = "Mafatih al-Jinan, Ch. 1 (Ta'qibat al-Salah)"
        ),
        // Risalat al-Huquq
        BookChapterEntity(
            id = "ch_huquq_1",
            bookId = "book_huquq",
            chapterOrder = 1,
            titleBn = "সর্বশ্রেষ্ঠ হক: আল্লাহর হক ও নিজের আত্মার হক",
            titleAr = "حق الله الأكبر وحق النفس",
            titleEn = "The Greatest Right of Allah & the Right of One's Soul",
            contentAr = "فَأَمَّا حَقُّ اللَّهِ الْأَكْبَرُ عَلَيْكَ فَأَنْ تَعْبُدَهُ لَا تُشْرِكُ بِهِ شَيْئاً...",
            contentBn = "ইমাম জয়নুল আবেদীন (আ.) বলেন: তোমার ওপর আল্লাহর সর্বশ্রেষ্ঠ অধিকার হলো তুমি তাঁর সাথে কোনো কিছুকে শরিক না করে একনিষ্ঠভাবে তাঁর ইবাদত করবে। আর তোমার নিজের ওপর অধিকার হলো নিজের অঙ্গ-প্রত্যঙ্গকে পাপ থেকে রক্ষা করে আল্লাহর আনুগত্যে নিয়োজিত রাখা।",
            contentEn = "Imam Zayn al-Abidin (a.s.) writes: 'The greatest right of Allah against you is that you worship Him without associating anything with Him...' followed by the rights of one's soul, tongue, hearing, sight, parents, and society.",
            sourceNote = "Risalat al-Huquq (Tuhaf al-Uqul, p. 255)"
        )
    )
}
