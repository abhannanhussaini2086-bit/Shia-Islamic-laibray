package com.example.data.seed

import com.example.data.local.HadithEntity

data class ImamCategory(
    val id: Int,
    val nameBn: String,
    val nameAr: String,
    val nameEn: String,
    val subtitleEn: String
)

object HadithSeedData {
    val imamCategories = listOf(
        ImamCategory(1, "মহানবী মুহাম্মাদ (সা.আ.)", "النبي محمد (ص)", "Prophet Muhammad (s.a.w.)", "Khatam al-Anbiya"),
        ImamCategory(2, "ইমাম আলী (আ.)", "الإمام علي (ع)", "Imam Ali (a.s.)", "1st Imam - Amir al-Mu'minin"),
        ImamCategory(3, "ইমাম হাসান (আ.)", "الإمام الحسن (ع)", "Imam Hasan (a.s.)", "2nd Imam - Al-Mujtaba"),
        ImamCategory(4, "ইমাম হুসাইন (আ.)", "الإمام الحسين (ع)", "Imam Hussain (a.s.)", "3rd Imam - Sayyid al-Shuhada"),
        ImamCategory(5, "ইমাম জয়নুল আবেদীন (আ.)", "الإمام زين العابدين (ع)", "Imam Zayn al-Abidin (a.s.)", "4th Imam - Al-Sajjad"),
        ImamCategory(6, "ইমাম মুহাম্মাদ আল-বাকির (আ.)", "الإمام محمد الباقر (ع)", "Imam Muhammad al-Baqir (a.s.)", "5th Imam - Baqir al-Ulum"),
        ImamCategory(7, "ইমাম জাফর আল-সাদিক (আ.)", "الإمام جعفر الصادق (ع)", "Imam Ja'far al-Sadiq (a.s.)", "6th Imam - Al-Sadiq"),
        ImamCategory(8, "ইমাম মূসা আল-কাজিম (আ.)", "الإمام موسى الكاظم (ع)", "Imam Musa al-Kazim (a.s.)", "7th Imam - Al-Kazim"),
        ImamCategory(9, "ইমাম আলী আল-রেজা (আ.)", "الإمام علي الرضا (ع)", "Imam Ali al-Rida (a.s.)", "8th Imam - Al-Rida"),
        ImamCategory(10, "ইমাম মুহাম্মাদ আল-জাওয়াদ (আ.)", "الإمام محمد الجواد (ع)", "Imam Muhammad al-Jawad (a.s.)", "9th Imam - Al-Taqi"),
        ImamCategory(11, "ইমাম আলী আল-হাদী (আ.)", "الإمام علي الهادي (ع)", "Imam Ali al-Hadi (a.s.)", "10th Imam - Al-Naqi"),
        ImamCategory(12, "ইমাম হাসান আল-আসকারী (আ.)", "الإمام الحسن العسكري (ع)", "Imam Hasan al-Askari (a.s.)", "11th Imam - Al-Askari"),
        ImamCategory(13, "ইমাম আল-মাহদী (আ.)", "الإمام المهدي (عج)", "Imam al-Mahdi (a.s.)", "12th Imam - Al-Hujjah")
    )

    val hadiths = listOf(
        // 1. Prophet Muhammad (s.a.w.)
        HadithEntity(
            id = "hadith_prophet_1",
            imamId = 1,
            narratorBn = "মহানবী হযরত মুহাম্মাদ (সা.আ.)",
            narratorAr = "رسول الله محمد (ص)",
            narratorEn = "Prophet Muhammad (s.a.w.)",
            arabicText = "إِنِّي تَارِكٌ فِيكُمُ الثَّقَلَيْنِ: كِتَابَ اللَّهِ وَعِتْرَتِي أَهْلَ بَيْتِي، مَا إِنْ تَمَسَّكْتُمْ بِهِمَا لَنْ تَضِلُّوا بَعْدِي أَبَداً، وَإِنَّهُمَا لَنْ يَفْتَرِقَا حَتَّىٰ يَرِدَا عَلَيَّ الْحَوْضَ.",
            translationBn = "নিশ্চয়ই আমি তোমাদের মাঝে দুটি ভারী ও মূল্যবান জিনিস রেখে যাচ্ছি: আল্লাহর কিতাব (কুরআন) এবং আমার বংশধর—আমার আহলে বাইত। যতক্ষণ তোমরা এ দুটিকে দৃঢ়ভাবে আঁকড়ে ধরে থাকবে, আমার পরে কখনোই পথভ্রষ্ট হবে না। আর হাউজে কাউসারে আমার কাছে পৌঁছানো পর্যন্ত এ দুটি কখনো পরস্পর থেকে বিচ্ছিন্ন হবে না।",
            translationEn = "Verily, I am leaving behind among you two weighty things: the Book of Allah and my progeny, my Ahl al-Bayt. As long as you hold fast to both of them, you will never go astray after me, and the two shall never separate from each other until they return to me at the Pool (of Kawthar).",
            sourceBook = "Al-Kafi (Shaykh al-Kulayni), Vol. 1; Sahih Muslim, Book 44, Hadith 55 (Mutawatir)",
            chapterRef = "Kitab al-Hujjah / Hadith al-Thaqalayn",
            hadithNumber = "Mutawatir (Widely Transmitted)",
            grading = "AUTHENTIC",
            gradingNoteBn = "মুতাওয়াতির — শিয়া ও সুন্নি উভয় নির্ভরযোগ্য হাদিস গ্রন্থে অসংখ্য সনদে বর্ণিত।",
            gradingNoteAr = "متواتر ومجمع على صحته بين الفريقين.",
            gradingNoteEn = "Mutawatir — universally authenticated across multiple independent chains."
        ),
        HadithEntity(
            id = "hadith_prophet_2",
            imamId = 1,
            narratorBn = "মহানবী হযরত মুহাম্মাদ (সা.আ.)",
            narratorAr = "رسول الله محمد (ص)",
            narratorEn = "Prophet Muhammad (s.a.w.)",
            arabicText = "مَنْ كُنْتُ مَوْلَاهُ فَهَٰذَا عَلِيٌّ مَوْلَاهُ، اللَّهُمَّ وَالِ مَنْ وَالَاهُ وَعَادِ مَنْ عَادَاهُ.",
            translationBn = "আমি যার মাওলা (অভিভাবক ও নেতা), এই আলীও তার মাওলা। হে আল্লাহ, যে আলীকে ভালোবাসে ও তার অভিভাবকত্ব মানে তুমি তাকে বন্ধু বানাও, আর যে তার সাথে শত্রুতা করে তুমি তার প্রতি বিমুখ হও।",
            translationEn = "Of whomever I am the Mawla (master/guardian), this Ali is his Mawla. O Allah, befriend whoever befriends him, and oppose whoever opposes him.",
            sourceBook = "Al-Ghadir (Allamah al-Amini), Vol. 1; Al-Kafi, Vol. 1, p. 295",
            chapterRef = "Sermon of Ghadir Khumm",
            hadithNumber = "Mutawatir (110+ Companions)",
            grading = "AUTHENTIC",
            gradingNoteBn = "মুতাওয়াতির — গাদীর-ই খুম্মের প্রসিদ্ধ ও সর্বজনস্বীকৃত সনদ।",
            gradingNoteAr = "حديث متواتر رواه أكثر من مئة صحابي في واقعة غدير خم.",
            gradingNoteEn = "Mutawatir — transmitted by over 110 companions at Ghadir Khumm."
        ),

        // 2. Imam Ali (a.s.)
        HadithEntity(
            id = "hadith_ali_1",
            imamId = 2,
            narratorBn = "ইমাম আলী ইবনে আবি তালিব (আ.)",
            narratorAr = "الإمام علي بن أبي طالب (ع)",
            narratorEn = "Imam Ali ibn Abi Talib (a.s.)",
            arabicText = "النَّاسُ صِنْفَانِ: إِمَّا أَخٌ لَكَ فِي الدِّينِ، وَإِمَّا نَظِيرٌ لَكَ فِي الْخَلْقِ.",
            translationBn = "মানুষ দুই প্রকার: হয় সে দ্বীনের দিক থেকে তোমার ভাই, অথবা সৃষ্টির দিক থেকে তোমার সমতুল্য (মানবজাতির অন্তর্ভুক্ত)।",
            translationEn = "People are of two kinds: either your brother in faith or your equal in humanity.",
            sourceBook = "Nahj al-Balagha (Sharif al-Radi)",
            chapterRef = "Letter 53 (Covenant to Malik al-Ashtar)",
            hadithNumber = "Letter 53",
            grading = "AUTHENTIC",
            gradingNoteBn = "সহিহ ও প্রসিদ্ধ — নাহজুল বালাগাহ-র মালিক আল-আশতারের প্রতি লিখিত ঐতিহাসিক ফরমান।",
            gradingNoteAr = "صحيح ومشهور في عهد الإمام لمالك الأشتر.",
            gradingNoteEn = "Authenticated historical epistle preserved in Nahj al-Balagha & Tuhaf al-Uqul."
        ),
        HadithEntity(
            id = "hadith_ali_2",
            imamId = 2,
            narratorBn = "ইমাম আলী ইবনে আবি তালিব (আ.)",
            narratorAr = "الإمام علي بن أبي طالب (ع)",
            narratorEn = "Imam Ali ibn Abi Talib (a.s.)",
            arabicText = "قِيمَةُ كُلِّ امْرِئٍ مَا يُحْسِنُهُ.",
            translationBn = "প্রত্যেক মানুষের প্রকৃত মূল্য নির্ধারিত হয় তার যোগ্যতা ও সে যে উত্তম কাজ করতে জানে তার ওপর।",
            translationEn = "The worth of every person lies in what they excel in doing.",
            sourceBook = "Nahj al-Balagha",
            chapterRef = "Hikam (Sayings)",
            hadithNumber = "Saying 81",
            grading = "RELIABLE",
            gradingNoteBn = "নাহজুল বালাগাহ-র প্রসিদ্ধ হিকমত (ক্লাসিক্যাল শিয়া ও আদব গ্রন্থে বর্ণিত)।",
            gradingNoteAr = "من الحكم المشهورة المروية في نهج البلاغة.",
            gradingNoteEn = "Well-established saying in Nahj al-Balagha and classical biographical sources."
        ),

        // 3. Imam Hasan (a.s.)
        HadithEntity(
            id = "hadith_hasan_1",
            imamId = 3,
            narratorBn = "ইমাম হাসান আল-মুজতাবা (আ.)",
            narratorAr = "الإمام الحسن المجتبى (ع)",
            narratorEn = "Imam Hasan al-Mujtaba (a.s.)",
            arabicText = "صَاحِبِ النَّاسَ مِثْلَ مَا تُحِبُّ أَنْ يُصَاحِبُوكَ بِهِ.",
            translationBn = "মানুষের সাথে ঠিক তেমন আচরণ করো যেমনটি তুমি চাও তারা তোমার সাথে আচরণ করুক।",
            translationEn = "Treat people in the same manner that you would like them to treat you.",
            sourceBook = "Bihar al-Anwar (Allamah al-Majlisi), Vol. 75",
            chapterRef = "Mawa'iz al-Imam al-Hasan (a.s.)",
            hadithNumber = "p. 116 (Baqiyyat al-Mawa'iz)",
            grading = "UNATTRIBUTED",
            gradingNoteBn = "মুরসাল / সনদবিহীনভাবে নসিহত সংকলনে বর্ণিত; অর্থ কুরআন ও সহিহ সুন্নাহসম্মত।",
            gradingNoteAr = "مروي مرسلاً في باب المواعظ والأخلاق.",
            gradingNoteEn = "Transmitted without full chain (Mursal) in moral counsel compilations; content aligns with Qur'anic ethics."
        ),

        // 4. Imam Hussain (a.s.)
        HadithEntity(
            id = "hadith_hussain_1",
            imamId = 4,
            narratorBn = "ইমাম হুসাইন ইবনে আলী (আ.)",
            narratorAr = "الإمام الحسين بن علي (ع)",
            narratorEn = "Imam Hussain ibn Ali (a.s.)",
            arabicText = "إِنِّي لَمْ أَخْرُجْ أَشِراً وَلَا بَطِراً وَلَا مُفْسِداً وَلَا ظَالِماً، وَإِنَّمَا خَرَجْتُ لِطَلَبِ الْإِصْلَاحِ فِي أُمَّةِ جَدِّي، أُرِيدُ أَنْ آمُرَ بِالْمَعْرُوفِ وَأَنْهَىٰ عَنِ الْمُنْكَرِ.",
            translationBn = "আমি অহংকার, দাম্ভিকতা, বিপর্যয় সৃষ্টি কিংবা জুলুম করার জন্য বের হইনি; বরং আমি আমার নানাজান (সা.)-এর উম্মতের সংশোধনের উদ্দেশ্যে বের হয়েছি। আমি সৎকাজের আদেশ দিতে এবং অসৎকাজ থেকে নিষেধ করতে চাই।",
            translationEn = "I have not risen out of arrogance, vanity, mischief, or injustice; rather, I have risen only to seek reform in the community of my grandfather. I desire to enjoin good and forbid evil.",
            sourceBook = "Bihar al-Anwar, Vol. 44, p. 329; Al-Futuh (Ibn A'tham)",
            chapterRef = "Wasiyyat al-Imam al-Hussain to Muhammad ibn al-Hanafiyyah",
            hadithNumber = "Vol. 44, p. 329",
            grading = "RELIABLE",
            gradingNoteBn = "ঐতিহাসিক ও চরিতাভিধান সূত্রে সুপ্রতিষ্ঠিত ওসিয়তনামা।",
            gradingNoteAr = "وصية مشهورة موثقة في المصادر التاريخية والحديثية.",
            gradingNoteEn = "Well-documented testament across classical Shia historical and hadith works."
        ),

        // 5. Imam Zayn al-Abidin (a.s.)
        HadithEntity(
            id = "hadith_sajjad_1",
            imamId = 5,
            narratorBn = "ইমাম আলী জয়নুল আবেদীন (আ.)",
            narratorAr = "الإمام علي زين العابدين (ع)",
            narratorEn = "Imam Ali Zayn al-Abidin (a.s.)",
            arabicText = "حَقُّ الْجَارِ: فَحِفْظُهُ غَائِباً، وَإِكْرَامُهُ شَاهِداً، وَنُصْرَتُهُ إِذَا كَانَ مَظْلُوماً.",
            translationBn = "প্রতিবেশীর অধিকার হলো: তার অনুপস্থিতিতে তার সম্মান ও সম্পদ রক্ষা করা, তার উপস্থিতিতে তাকে সম্মান করা এবং সে নির্যাতিত হলে তাকে সাহায্য করা।",
            translationEn = "The right of your neighbor is that you guard his interests when he is absent, honor him when he is present, and aid him if he is wronged.",
            sourceBook = "Tuhaf al-Uqul (Ibn Shu'bah al-Harrani); Al-Khisal (Shaykh al-Saduq)",
            chapterRef = "Risalat al-Huquq (Treatise on Rights)",
            hadithNumber = "Right No. 26",
            grading = "DISPUTED",
            gradingNoteBn = "তূহফুল উকুলে সনদবিহীন এবং আল-খিসালে সনদসহ বর্ণিত; আলেমদের মাঝে সনদ নিয়ে আলোচনা থাকলেও বিষয়বস্তু নির্ভরযোগ্য।",
            gradingNoteAr = "روي مسنداً في الخصال ومرسلاً في تحف العقول؛ اختلف في بعض طرق إسناده.",
            gradingNoteEn = "Found with chain in al-Khisal and without chain in Tuhaf al-Uqul; chain discussed by rijal scholars though widely accepted."
        ),

        // 6. Imam Muhammad al-Baqir (a.s.)
        HadithEntity(
            id = "hadith_baqir_1",
            imamId = 6,
            narratorBn = "ইমাম মুহাম্মাদ আল-বাকির (আ.)",
            narratorAr = "الإمام محمد الباقر (ع)",
            narratorEn = "Imam Muhammad al-Baqir (a.s.)",
            arabicText = "بُنِيَ الْإِسْلَامُ عَلَىٰ خَمْسٍ: عَلَى الصَّلَاةِ، وَالزَّكَاةِ، وَالصَّوْمِ، وَالْحَجِّ، وَالْوَلَايَةِ، وَلَمْ يُنَادَ بِشَيْءٍ كَمَا نُودِيَ بِالْوَلَايَةِ.",
            translationBn = "ইসলাম পাঁচটি স্তম্ভের ওপর প্রতিষ্ঠিত: সালাত, জাকাত, রোজা, হজ এবং ওয়ালায়াহ (ইমামত ও আহলে বাইতের নেতৃত্ব)। আর ওয়ালায়াহ-র মতো আর কোনো কিছুর প্রতি এত জোরালোভাবে আহ্বান জানানো হয়নি।",
            translationEn = "Islam is built upon five things: prayer, zakat, fasting, pilgrimage (Hajj), and Wilayah; and nothing has been proclaimed with as much emphasis as Wilayah.",
            sourceBook = "Al-Kafi (Shaykh al-Kulayni), Vol. 2",
            chapterRef = "Kitab al-Iman wa al-Kufr, Bab Da'a'im al-Islam",
            hadithNumber = "Hadith 5 (p. 18)",
            grading = "AUTHENTIC",
            gradingNoteBn = "সহিহ (সাদিকাইন/আল-কাফি-তে জুয়ারাহ ইবনে আ'ইয়ান সূত্রে বিশুদ্ধ সনদ)।",
            gradingNoteAr = "صحيح الإسناد في الكافي عن زرارة عن أبي جعفر (ع).",
            gradingNoteEn = "Sahih (Authentic chain via Zurarah ibn A'yan in Al-Kafi, verified by Allamah Majlisi in Mir'at al-Uqul)."
        ),

        // 7. Imam Ja'far al-Sadiq (a.s.)
        HadithEntity(
            id = "hadith_sadiq_1",
            imamId = 7,
            narratorBn = "ইমাম জাফর আল-সাদিক (আ.)",
            narratorAr = "الإمام جعفر الصادق (ع)",
            narratorEn = "Imam Ja'far al-Sadiq (a.s.)",
            arabicText = "كُونُوا دُعَاةً لِلنَّاسِ بِغَيْرِ أَلْسِنَتِكُمْ، لِيَرَوْا مِنْكُمُ الْوَرَعَ وَالِاجْتِهَادَ وَالصَّلَاةَ وَالْخَيْرَ، فَإِنَّ ذَٰلِكَ دَاعِيَةٌ.",
            translationBn = "তোমরা তোমাদের জিহ্বা ব্যতীত (অর্থাৎ চরিত্র ও কর্মের মাধ্যমে) মানুষকে সত্যের দিকে আহ্বানকারী হও; যেন তারা তোমাদের মাঝে পরহেজগারি, প্রচেষ্টা, সালাত ও কল্যাণ দেখতে পায়, কারণ এটিই প্রকৃত আহ্বান।",
            translationEn = "Call people (to righteousness) without your tongues, so that they may see from you piety, diligence, prayer, and goodness, for that indeed is a true call.",
            sourceBook = "Al-Kafi (Shaykh al-Kulayni), Vol. 2",
            chapterRef = "Kitab al-Iman wa al-Kufr, Bab al-Wara'",
            hadithNumber = "Hadith 14 (p. 78)",
            grading = "AUTHENTIC",
            gradingNoteBn = "সহিহ / মু'তাবার সনদে আল-কাফি গ্রন্থে সংকলিত।",
            gradingNoteAr = "معتبر الإسناد في أصول الكافي.",
            gradingNoteEn = "Authentic/Reliable (Mu'tabar) narration in Usul al-Kafi."
        ),
        HadithEntity(
            id = "hadith_sadiq_2",
            imamId = 7,
            narratorBn = "ইমাম জাফর আল-সাদিক (আ.)",
            narratorAr = "الإمام جعفر الصادق (ع)",
            narratorEn = "Imam Ja'far al-Sadiq (a.s.)",
            arabicText = "لَيْسَ مِنَّا مَنْ لَمْ يُحَاسِبْ نَفْسَهُ فِي كُلِّ يَوْمٍ، فَإِنْ عَمِلَ حَسَناً اسْتَزَادَ اللَّهَ مِنْهُ، وَإِنْ عَمِلَ سَيِّئاً اسْتَغْفَرَ اللَّهَ مِنْهُ وَتَابَ إِلَيْهِ.",
            translationBn = "সে আমাদের অন্তর্ভুক্ত নয় যে প্রতিদিন নিজের আত্মসমালোচনা ও হিসাব গ্রহণ করে না; অতঃপর সে ভালো কাজ করলে আল্লাহর কাছে তা বৃদ্ধির প্রার্থনা করে এবং মন্দ কাজ করলে আল্লাহর কাছে ক্ষমা চায় ও তাওবা করে।",
            translationEn = "He is not of us who does not take account of himself every day: if he has done good, he asks Allah to increase it, and if he has done evil, he seeks Allah's forgiveness and repents to Him.",
            sourceBook = "Al-Kafi (Shaykh al-Kulayni), Vol. 2",
            chapterRef = "Kitab al-Iman wa al-Kufr, Bab Muhasabat al-Amal",
            hadithNumber = "Hadith 2 (p. 453)",
            grading = "WEAK",
            gradingNoteBn = "মিরআতুল উকুল গ্রন্থে সনদের একজন রাবী দুর্বল (দঈফ) হিসেবে চিহ্নিত, যদিও নৈতিক শিক্ষা গ্রহণযোগ্য।",
            gradingNoteAr = "ضعيف السند على المشهور في مرآة العقول مع موافقة مضمونه للأصول العامة.",
            gradingNoteEn = "Graded Weak (Da'if) in Mir'at al-Uqul due to a narrator in the chain, though its ethical message aligns with general Islamic principles."
        ),

        // 8. Imam Musa al-Kazim (a.s.)
        HadithEntity(
            id = "hadith_kazim_1",
            imamId = 8,
            narratorBn = "ইমাম মূসা আল-কাজিম (আ.)",
            narratorAr = "الإمام موسى الكاظم (ع)",
            narratorEn = "Imam Musa al-Kazim (a.s.)",
            arabicText = "يَا هِشَامُ، إِنَّ لِلَّهِ عَلَى النَّاسِ حُجَّتَيْنِ: حُجَّةً ظَاهِرَةً وَحُجَّةً بَاطِنَةً، فَأَمَّا الظَّاهِرَةُ فَالرُّسُلُ وَالْأَنْبِيَاءُ وَالْأَئِمَّةُ، وَأَمَّا الْبَاطِنَةُ فَالْعُقُولُ.",
            translationBn = "হে হিশাম! মানুষের ওপর আল্লাহর দুটি প্রমাণ (হুজ্জাত) রয়েছে: একটি প্রকাশ্য প্রমাণ এবং অপরটি অভ্যন্তরীণ প্রমাণ। প্রকাশ্য প্রমাণ হলেন রাসূলগণ, নবীগণ ও ইমামগণ (আ.), আর অভ্যন্তরীণ প্রমাণ হলো মানুষের বিবেক-বুদ্ধি (আকল)।",
            translationEn = "O Hisham, Allah has two proofs over mankind: an outward proof and an inward proof. As for the outward, they are the Messengers, the Prophets, and the Imams; and as for the inward, it is the intellect (Aql).",
            sourceBook = "Al-Kafi (Shaykh al-Kulayni), Vol. 1",
            chapterRef = "Kitab al-Aql wa al-Jahl",
            hadithNumber = "Hadith 12 (p. 16)",
            grading = "RELIABLE",
            gradingNoteBn = "রিজাল শাস্ত্রমতে মুরসাল/হাসান স্তরের প্রসিদ্ধ বর্ণনা।",
            gradingNoteAr = "حديث مشهور عن هشام بن الحكم في كتاب العقل والجهل.",
            gradingNoteEn = "Celebrated narration to Hisham ibn al-Hakam in Al-Kafi; scholars note parts of the chain are Mursal while upholding its reliability."
        ),

        // 9. Imam Ali al-Rida (a.s.)
        HadithEntity(
            id = "hadith_rida_1",
            imamId = 9,
            narratorBn = "ইমাম আলী আল-রেজা (আ.)",
            narratorAr = "الإمام علي الرضا (ع)",
            narratorEn = "Imam Ali al-Rida (a.s.)",
            arabicText = "كَلِمَةُ لَا إِلَٰهَ إِلَّا اللَّهُ حِصْنِي، فَمَنْ دَخَلَ حِصْنِي أَمِنَ مِنْ عَذَابِي. بِشُرُوطِهَا وَأَنَا مِنْ شُرُوطِهَا.",
            translationBn = "'লা ইলাহা ইল্লাল্লাহ' আমার সুদৃঢ় দুর্গ; যে আমার দুর্গে প্রবেশ করবে সে আমার শাস্তি থেকে নিরাপদ থাকবে। তবে এর শর্তাবলী রয়েছে এবং আমি (ইমামত ও তাওহীদের অনুগামী পথ) সেই শর্তাবলীর অন্তর্ভুক্ত।",
            translationEn = "The word 'La ilaha illallah' is My fortress, and whoever enters My fortress is safe from My punishment — with its conditions, and I am among its conditions.",
            sourceBook = "Uyun Akhbar al-Rida (Shaykh al-Saduq), Vol. 2",
            chapterRef = "Hadith Silsilat al-Dhahab (Nishapur)",
            hadithNumber = "Ch. 37, Hadith 1",
            grading = "AUTHENTIC",
            gradingNoteBn = "হাদিসে সিলসিলাতুয যাহাব — নিশাপুরে বহু সহস্র আলেম ও বর্ণনাকারীর সামনে বর্ণিত ও মু'তাবার।",
            gradingNoteAr = "حديث سلسلة الذهب المشهور المروي في عيون أخبار الرضا.",
            gradingNoteEn = "Authenticated narration of the Golden Chain (Silsilat al-Dhahab) recorded by Shaykh al-Saduq."
        ),

        // 10. Imam Muhammad al-Jawad (a.s.)
        HadithEntity(
            id = "hadith_jawad_1",
            imamId = 10,
            narratorBn = "ইমাম মুহাম্মাদ আল-জাওয়াদ (আ.)",
            narratorAr = "الإمام محمد الجواد (ع)",
            narratorEn = "Imam Muhammad al-Jawad (a.s.)",
            arabicText = "الْمُؤْمِنُ يَحْتَاجُ إِلَىٰ ثَلَاثِ خِصَالٍ: تَوْفِيقٍ مِنَ اللَّهِ، وَوَاعِظٍ مِنْ نَفْسِهِ، وَقَبُولٍ مِمَّنْ يَنْصَحُهُ.",
            translationBn = "একজন মুমিনের তিনটি গুণের প্রয়োজন: আল্লাহর পক্ষ থেকে তাওফিক, নিজের ভেতর থেকে একজন উপদেশদাতা (জাগ্রত বিবেক) এবং যে তাকে সৎ পরামর্শ দেয় তার পরামর্শ গ্রহণ করার মানসিকতা।",
            translationEn = "A believer needs three qualities: divine success (Tawfiq) from Allah, an internal admonisher from within his own self, and acceptance of whoever gives him sincere advice.",
            sourceBook = "Tuhaf al-Uqul; Bihar al-Anwar, Vol. 75",
            chapterRef = "Kalam al-Imam al-Jawad (a.s.)",
            hadithNumber = "Vol. 75, p. 358",
            grading = "UNATTRIBUTED",
            gradingNoteBn = "সনদবিহীনভাবে (মুরসাল) নসিহত গ্রন্থে সংকলিত, যদিও শিয়া নৈতিক সাহিত্যে বহুল উদ্ধৃত।",
            gradingNoteAr = "مروي مرسلاً في تحف العقول وبحار الأنوار.",
            gradingNoteEn = "Recorded without an isnad chain (Mursal) in Tuhaf al-Uqul; widely cited for ethical instruction."
        ),

        // 11. Imam Ali al-Hadi (a.s.)
        HadithEntity(
            id = "hadith_hadi_1",
            imamId = 11,
            narratorBn = "ইমাম আলী আল-হাদী (আ.)",
            narratorAr = "الإمام علي الهادي (ع)",
            narratorEn = "Imam Ali al-Hadi (a.s.)",
            arabicText = "مَنْ رَضِيَ عَنْ نَفْسِهِ كَثُرَ السَّاخِطُونَ عَلَيْهِ.",
            translationBn = "যে ব্যক্তি নিজের ব্যাপারে আত্মতুষ্টিতে ভোগে, তার প্রতি অসন্তুষ্ট মানুষের সংখ্যা বেড়ে যায়।",
            translationEn = "Whoever is overly pleased with himself will find many people displeased with him.",
            sourceBook = "Al-Durra al-Bahira; Bihar al-Anwar, Vol. 75",
            chapterRef = "Mawa'iz al-Imam al-Hadi (a.s.)",
            hadithNumber = "Vol. 75, p. 368",
            grading = "UNATTRIBUTED",
            gradingNoteBn = "সনদবিহীন প্রজ্ঞাময় বাণী (মুরসাল)।",
            gradingNoteAr = "مروي مرسلاً في باب الحكم والمواعظ.",
            gradingNoteEn = "Transmitted without full chain (Mursal) in wisdom collections."
        ),

        // 12. Imam Hasan al-Askari (a.s.)
        HadithEntity(
            id = "hadith_askari_1",
            imamId = 12,
            narratorBn = "ইমাম হাসান আল-আসকারী (আ.)",
            narratorAr = "الإمام الحسن العسكري (ع)",
            narratorEn = "Imam Hasan al-Askari (a.s.)",
            arabicText = "لَيْسَتِ الْعِبَادَةُ كَثْرَةَ الصِّيَامِ وَالصَّلَاةِ، وَإِنَّمَا الْعِبَادَةُ كَثْرَةُ التَّفَكُّرِ فِي أَمْرِ اللَّهِ.",
            translationBn = "ইবাদত কেবল অধিক রোজা ও নামাজের নাম নয়; বরং প্রকৃত ইবাদত হলো আল্লাহর সৃষ্টি ও নির্দেশনা নিয়ে গভীর চিন্তাভাবনা করা।",
            translationEn = "Worship does not consist merely of abundant fasting and prayer; rather, true worship is abundant reflection upon the affair of Allah.",
            sourceBook = "Tuhaf al-Uqul; Bihar al-Anwar, Vol. 75",
            chapterRef = "Kalam al-Imam al-Askari (a.s.)",
            hadithNumber = "Vol. 75, p. 377",
            grading = "UNATTRIBUTED",
            gradingNoteBn = "তূহফুল উকুলে সনদবিহীনভাবে বর্ণিত।",
            gradingNoteAr = "مروي مرسلاً في تحف العقول.",
            gradingNoteEn = "Transmitted without isnad (Mursal) in Tuhaf al-Uqul."
        ),

        // 13. Imam al-Mahdi (a.s.)
        HadithEntity(
            id = "hadith_mahdi_1",
            imamId = 13,
            narratorBn = "ইমাম আল-মাহদী (আ.)",
            narratorAr = "الإمام المهدي المنتظر (عج)",
            narratorEn = "Imam al-Mahdi (a.s.)",
            arabicText = "وَأَمَّا الْحَوَادِثُ الْوَاقِعَةُ فَارْجِعُوا فِيهَا إِلَىٰ رُوَاةِ حَدِيثِنَا، فَإِنَّهُمْ حُجَّتِي عَلَيْكُمْ وَأَنَا حُجَّةُ اللَّهِ عَلَيْهِمْ.",
            translationBn = "আর উদ্ভূত নতুন ঘটনাবলি ও সমস্যাসমূহের ব্যাপারে আমাদের হাদিসের বর্ণনাকারী (ফকিহ ও আলেমদের) নিকট প্রত্যাবর্তন করো; কেননা তারা তোমাদের ওপর আমার হুজ্জাত (প্রমাণ) এবং আমি তাদের ওপর আল্লাহর হুজ্জাত।",
            translationEn = "As for newly occurring events, refer regarding them to the narrators of our traditions (scholars), for verily they are my proof over you, and I am the proof of Allah over them.",
            sourceBook = "Kamal al-Din wa Tamam al-Ni'mah (Shaykh al-Saduq), Vol. 2; Al-Ihtijaj",
            chapterRef = "Tawqi' (Signed Rescript) to Ishaq ibn Ya'qub",
            hadithNumber = "Vol. 2, Ch. 45, Hadith 4",
            grading = "RELIABLE",
            gradingNoteBn = "কামালুদ্দীন গ্রন্থে সনদসহ বর্ণিত; ফকিহদের অনুসরণের (তাকলিদ) অন্যতম মূল দলিল।",
            gradingNoteAr = "توقيع شريف مسند في كمال الدين للشيخ الصدوق؛ يستند إليه الفقهاء في باب المرجعية.",
            gradingNoteEn = "Documented Tawqi' in Shaykh al-Saduq's Kamal al-Din; foundational textual basis cited by jurists for Marja'iyyah."
        )
    )
}
