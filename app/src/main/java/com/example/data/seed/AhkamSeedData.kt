package com.example.data.seed

import com.example.data.local.AhkamEntity

object AhkamSeedData {
    val rulings = listOf(
        // Taharah
        AhkamEntity(
            id = "ahkam_taharah_sistani",
            sectionId = "taharah",
            marjaId = "sistani",
            titleBn = "নাজাসাত ও তাহারাতের মূলনীতি",
            titleAr = "أصل الطهارة والمطهرات",
            titleEn = "Principle of Purity and Purifying Agents",
            rulingBn = "ইসলামী শরীয়তে সমস্ত বস্তু মূলত পাক (তাহির), যতক্ষণ না নিশ্চিতভাবে জানা যায় যে তা দশটি নাজাসাতের (রক্ত, প্রস্রাব, মল, মৃতদেহ ইত্যাদি) কোনোটির সংস্পর্শে নাপাক হয়েছে। কুরর পানি (প্রায় ৩৮৪ লিটার) ও প্রবহমান পানি নিজের রঙ, গন্ধ বা স্বাদ অপরিবর্তিত থাকা পর্যন্ত নাপাক হয় না।",
            rulingAr = "كل شيء طاهر حتى تعلم أنه نجس. الماء الكر (حوالي ٣٨٤ لتراً) والماء الجاري لا ينجسان بملاقاة النجاسة ما لم يتغير لونه أو طعمه أو ريحه.",
            rulingEn = "Everything is intrinsically pure (Tahir) until you become certain it has become Najis. Kurr water (approx. 384 liters) and flowing water do not become Najis upon contact with impurity unless their color, taste, or smell changes.",
            sourceReference = "Sayyid al-Sistani, Islamic Laws (Tawdih al-Masa'il), Rulings 18–35, 118",
            contentType = "FIQH_RULING"
        ),
        AhkamEntity(
            id = "ahkam_taharah_khamenei",
            sectionId = "taharah",
            marjaId = "khamenei",
            titleBn = "তাহারাত ও কুরর পানির পরিমাণ",
            titleAr = "مقدار الماء الكر وأحكام الطهارة",
            titleEn = "Kurr Water Volume and Purity Rules",
            rulingBn = "প্রত্যেক বস্তু আসল অবস্থায় পাক যতক্ষণ না নাজাসাত নিশ্চিত হয়। কুরর পানির পরিমাণ হলো প্রায় ৩৮৪ লিটার (প্রতিটি দিক প্রায় ৩.৫ হাত বা ৩৬ ঘন বিঘত)। কলের সাথে যুক্ত পানি কুরর ও প্রবহমান পানির হুকুমে অন্তর্ভুক্ত।",
            rulingAr = "الماء المتصل بالأنابيب (ماء الحنفية) بحكم الكر، والكر ما بلغ حجمه ستة وثلاثين شبراً مكعباً (حوالي ٣٨٤ لتراً).",
            rulingEn = "Tap water connected to a municipal supply carries the ruling of Kurr water. Kurr water is approximately 384 liters, and every object remains Tahir unless Najasah is established with certainty.",
            sourceReference = "Sayyid Ali Khamenei, Ajwibat al-Istifta'at / Practical Laws of Islam, Ch. Taharah",
            contentType = "FIQH_RULING"
        ),
        // Wudu
        AhkamEntity(
            id = "ahkam_wudu_sistani",
            sectionId = "wudu",
            marjaId = "sistani",
            titleBn = "শিয়া জিয়াফরি মাযহাবে ওজুর ফরজ ও ধারাবাহিকতা",
            titleAr = "أفعال الوضوء الواجبة والترتيب",
            titleEn = "Obligatory Acts and Sequence of Wudu",
            rulingBn = "ওজুতে দুটি অংশ ধোয়া ও দুটি অংশ মাসেহ করা ফরজ: ১) কপালের চুল গজানোর স্থান থেকে থুতনির নিচ পর্যন্ত মুখমণ্ডল ওপর থেকে নিচে ধোয়া; ২) কনুই থেকে আঙুলের ডগা পর্যন্ত ডান হাত ও পরে বাম হাত ওপর থেকে নিচে ধোয়া; ৩) হাতের অবশিষ্ট ভেজা অংশ দিয়ে মাথার সামনের অংশ মাসেহ করা; ৪) আঙুলের ডগা থেকে গোড়ালির উঁচু হাড় (কাব) পর্যন্ত উভয় পায়ের ওপরের পিঠ মাসেহ করা। পায়ের ওপর চামড়া বা মোজা থাকলে সরাসরি পায়ের ত্বকে মাসেহ করা আবশ্যক।",
            rulingAr = "يجب في الوضوء غسل الوجه من قصاص الشعر إلى الذقن، ثم غسل اليد اليمنى ثم اليسرى من المرفق إلى أطراف الأصابع، ثم مسح مقدم الرأس، ثم مسح ظاهر القدمين من أطراف الأصابع إلى الكعبين ببلة الوضوء.",
            rulingEn = "Wudu consists of two washings and two wipings: (1) washing the face top-to-bottom from the hairline to the chin; (2) washing the right then left arm top-to-bottom from the elbow to the fingertips; (3) wiping the front part of the head with remaining Wudu moisture; (4) wiping the top of both feet from the tips of the toes to the raised bone on the instep directly on bare skin.",
            sourceReference = "Sayyid al-Sistani, Tawdih al-Masa'il, Rulings 242–265 (Qur'an 5:6)",
            contentType = "FIQH_RULING"
        ),
        AhkamEntity(
            id = "ahkam_wudu_makarem",
            sectionId = "wudu",
            marjaId = "makarem",
            titleBn = "ওজু ভঙ্গকারী কারণসমূহ",
            titleAr = "مبطلات الوضوء",
            titleEn = "Things That Invalidate Wudu",
            rulingBn = "প্রস্রাব, পায়খানা, বায়ু ত্যাগ, এমন গভীর ঘুম যাতে চোখ দেখে না এবং কান শোনে না, জ্ঞান হারানো বা অজ্ঞান হওয়া, ইস্তিহাজা (নারীদের বিশেষ অবস্থা) এবং যেসব অবস্থায় গোসল ফরজ হয়—এসব দ্বারা ওজু ভেঙে যায়।",
            rulingAr = "يبطل الوضوء بالبول والغائط والريح والنوم الغالب على السمع والبصر وزوال العقل والاستحاضة وكل ما يوجب الغسل.",
            rulingEn = "Wudu is invalidated by urine, feces, passing wind, sleep that overtakes both sight and hearing, loss of consciousness, istihadah, and anything that necessitates Ghusl.",
            sourceReference = "Ayatollah Makarem Shirazi, Tawdih al-Masa'il, Ruling 322",
            contentType = "FIQH_RULING"
        ),
        // Ghusl
        AhkamEntity(
            id = "ahkam_ghusl_sistani",
            sectionId = "ghusl",
            marjaId = "sistani",
            titleBn = "গোসলের প্রকার ও তারতিবি গোসলের নিয়ম",
            titleAr = "أقسام الغسل وكيفية الغسل الترتيبي",
            titleEn = "Obligatory Ghusls and Tartibi Procedure",
            rulingBn = "ফরজ গোসলসমূহ হলো: জানাবাত, হায়েজ, নিফাস, ইস্তিহাজা, মাসসে মাইয়্যিত (মৃতদেহ স্পর্শ) ও মাইয়্যিতের গোসল। তারতিবি গোসলে প্রথমে নিয়ত করে মাথা ও গলা ধুতে হবে, তারপর পুরো শরীর (সতর্কতামূলকভাবে ডান দিক আগে ও বাম দিক পরে বা একবারে) সম্পূর্ণভাবে ধুতে হবে। গোসলে চুল ও ত্বকে পানি পৌঁছাতে বাধা দেয় এমন কিছু (যেমন নেইল পলিশ) থাকলে তা অপসারণ করতে হবে।",
            rulingAr = "الأغسال الواجبة: الجنابة، والحيض، والنفاس، والاستحاضة، ومس الميت، وغسل الميت. في الغسل الترتيبي يغسل الرأس والرقبة أولاً ثم بقية البدن.",
            rulingEn = "Obligatory Ghusls include Janabah, Hayd, Nifas, Istihadah, Touching a Corpse, and Ghusl of the Deceased. In Tartibi Ghusl, after intention, wash the head and neck first, then the rest of the body (as an obligatory precaution right side before left or thoroughly). Any barrier on skin or nails must be removed.",
            sourceReference = "Sayyid al-Sistani, Tawdih al-Masa'il, Rulings 363–381",
            contentType = "FIQH_RULING"
        ),
        // Tayammum
        AhkamEntity(
            id = "ahkam_tayammum_sistani",
            sectionId = "tayammum",
            marjaId = "sistani",
            titleBn = "তায়াম্মুম কখন ও কীভাবে করতে হয়",
            titleAr = "شروط التيمم وكيفيته",
            titleEn = "When and How to Perform Tayammum",
            rulingBn = "পানি না পাওয়া গেলে, পানি ব্যবহার করলে রোগ বৃদ্ধি বা ক্ষতির আশঙ্কা থাকলে, অথবা ওজু/গোসল করলে নামাজের সময় শেষ হয়ে যাওয়ার ভয় থাকলে পবিত্র মাটি, পাথর বা বালির ওপর তায়াম্মুম করতে হয়। নিয়ম: উভয় হাতের তালু একত্রে পাক মাটিতে মারা, পুরো কপাল মাসেহ করা এবং বাম হাত দিয়ে ডান হাতের পিঠ ও ডান হাত দিয়ে বাম হাতের পিঠ মাসেহ করা।",
            rulingAr = "يجوز التيمم عند فقد الماء أو الخوف من الضرر أو ضيق الوقت. يضرب بباطن كفيه على الأرض الطاهرة، ثم يمسح الجبهة والجبينين، ثم يمسح ظهر الكف اليمنى باليسرى وبالعكس.",
            rulingEn = "Tayammum substitutes for Wudu or Ghusl when water is unavailable, harmful to health, or time is too short to obtain/use water. Strike both palms on pure earth/stone, wipe the forehead and temples, then wipe the back of the right hand with the left palm and the back of the left hand with the right palm.",
            sourceReference = "Sayyid al-Sistani, Tawdih al-Masa'il, Rulings 650–700",
            contentType = "FIQH_RULING"
        ),
        // Salah
        AhkamEntity(
            id = "ahkam_salah_sistani",
            sectionId = "salah",
            marjaId = "sistani",
            titleBn = "সিজদায় মাটি/তুরবাহ ব্যবহার ও হাত খুলে নামাজ আদায়",
            titleAr = "السجود على الأرض وما أنبتت والقيام في الصلاة",
            titleEn = "Sujud on Natural Earth (Turbah) and Standing Posture",
            rulingBn = "আহলে বাইত (আ.)-এর ফিকহ অনুযায়ী সিজদা অবশ্যই মাটি, পাথর বা মাটি থেকে উৎপন্ন অখাদ্য ও অপরিধেয় বস্তুর ওপর করতে হবে (যেমন কারবালার পবিত্র মাটির তুরবাহ বা খেজুর পাতার চাটাই)। নামাজে তাকবিরাতুল ইহরামের পর উভয় হাত স্বাভাবিক অবস্থায় শরীরের দুই পাশে ছেড়ে রাখা হয় (হাত বাঁধা ছাড়াই)।",
            rulingAr = "يشترط في السجود أن يكون على الأرض أو ما أنبتت من غير المأكول والملبوس، والأفضل التربة الحسينية.",
            rulingEn = "In Ja'fari jurisprudence, prostration (Sujud) must be performed on natural earth, stone, or non-edible/non-wearable plant material (such as a clay Turbah from Karbala or straw mat). During Qiyam, the arms rest naturally at the sides.",
            sourceReference = "Sayyid al-Sistani, Tawdih al-Masa'il, Rulings 1082–1095; Al-Kafi, Vol. 3",
            contentType = "FIQH_RULING"
        ),
        AhkamEntity(
            id = "ahkam_salah_khamenei",
            sectionId = "salah",
            marjaId = "khamenei",
            titleBn = "সফর অবস্থায় নামাজ কসর হওয়ার দূরত্ব",
            titleAr = "مسافة قصر الصلاة في السفر",
            titleEn = "Travel Distance for Shortened (Qasr) Prayer",
            rulingBn = "স্বীয় শহর থেকে বের হয়ে যাওয়ার বা ফিরে আসার মোট পথ অন্তত ৮ ফারসাখ (প্রায় ৪৪–৪৫ কিলোমিটার) হলে—অথবা যাওয়ার পথে ৪ ফারসাখ ও ফেরার পথে ৪ ফারসাখ হলে—চার রাকাতবিশিষ্ট নামাজ (জোহর, আসর ও ইশা) দুই রাকাত কসর পড়তে হবে (যদি সেখানে ১০ দিন থাকার নিয়ত না থাকে)।",
            rulingAr = "تجب صلاة القصر إذا بلغت المسافة ثمانية فراسخ امتدادية أو تلفيقية (أربعة ذهاباً وأربعة إياباً، حوالي ٤٥ كم) ما لم ينوِ الإقامة عشرة أيام.",
            rulingEn = "Four-rak'ah prayers (Dhuhr, Asr, Isha) are shortened to two rak'ahs when traveling at least 8 Farsakhs (approx. 44–45 km total one-way or combined round-trip of 4+4 Farsakhs) without intending a 10-day stay.",
            sourceReference = "Sayyid Ali Khamenei, Practical Laws of Islam, Rulings on Traveler's Prayer",
            contentType = "FIQH_RULING"
        ),
        // Fasting
        AhkamEntity(
            id = "ahkam_fasting_sistani",
            sectionId = "fasting",
            marjaId = "sistani",
            titleBn = "রোজার নিয়ত ও রোজা ভঙ্গকারী বিষয়সমূহ",
            titleAr = "نية الصوم ومفطراته",
            titleEn = "Intention of Fasting and Things That Break the Fast",
            rulingBn = "রমজানের রোজায় ফজরের আজান থেকে সূর্যাস্তের পর পশ্চিম আকাশের লাল আভা দূর হওয়া পর্যন্ত (মাগরিব) ৯টি বিষয় থেকে বিরত থাকতে হবে: পানাহার, স্ত্রী সহবাস, ইচ্ছাকৃত বীর্যপাত, আল্লাহ/রাসূল/মাসুম ইমামদের নামে মিথ্যা আরোপ, ঘন ধূলিকণা গলায় প্রবেশ করানো (ইহতিয়াতে ওয়াজিব), সম্পূর্ণ মাথা পানিতে ডুবানো (আয়াতুল্লাহ সিস্তানীর মতে ইহতিয়াতে মুস্তাহাব, তবে অন্যান্য কিছু মারজার মতে মাকরূহ বা বাতিলকারী), ফজর পর্যন্ত জানাবাত/হায়েজ অবস্থায় থাকা, তরল এনিমা নেওয়া ও ইচ্ছাকৃত বমি করা।",
            rulingAr = "المفطرات: الأكل والشرب، الجماع، الاستمناء، الكذب على الله ورسوله والأئمة، رمس تمام الرأس في الماء (مكروه أو مبطل على خلاف بين الفقهاء)، إيصال الغبار الغليظ إلى الحلق، البقاء على الجنابة إلى الفجر، الحقنة بالمائع، تعمد القيء.",
            rulingEn = "From Fajr until true Maghrib (disappearance of eastern redness after sunset), a fasting person abstains from food/drink, marital intimacy, intentional emission, attributing falsehood to Allah/Prophet/Imams, dense dust entering the throat (obligatory precaution), liquid enema, intentional vomiting, and remaining in Janabah until Fajr. Submerging the whole head in water is strongly discouraged/precautionarily avoided depending on Marja.",
            sourceReference = "Sayyid al-Sistani, Tawdih al-Masa'il, Rulings 1572–1635",
            contentType = "FIQH_RULING"
        ),
        // Khums
        AhkamEntity(
            id = "ahkam_khums_sistani",
            sectionId = "khums",
            marjaId = "sistani",
            titleBn = "খুমুসের বিধান (বাৎসরিক উদ্বৃত্ত আয়ের এক-পঞ্চমাংশ)",
            titleAr = "أحكام الخمس في أرباح المكاسب",
            titleEn = "Khums on Annual Surplus Income (20%)",
            rulingBn = "সূরা আনফালের ৪১ নম্বর আয়াত অনুযায়ী ৭টি খাতে খুমুস (২০% বা এক-পঞ্চমাংশ) ফরজ। এর মধ্যে সবচেয়ে প্রচলিত হলো সারা বছরের হালাল উপার্জন থেকে পরিবারের ন্যায্য বাৎসরিক খরচ (মাউনাতুস সানাহ) বাদ দেওয়ার পর বছর শেষে যে সঞ্চয় বা উদ্বৃত্ত থাকে তার ওপর খুমুস প্রদান করা। খুমুস দুই ভাগে ব্যয় হয়: সাহমে ইমাম (আ.) ও সাহমে সাদাত (দরিদ্র সৈয়দদের জন্য)।",
            rulingAr = "يجب الخمس في سبعة أشياء منها أرباح المكاسب الزائدة عن مؤونة السنة، ويقسم نصفين: سهم الإمام (ع) وسهم السادة.",
            rulingEn = "Based on Qur'an 8:41, Khums (20%) is obligatory on seven categories, most commonly the net annual surplus income remaining after deducting legitimate yearly living expenses. It is divided equally into Sahm al-Imam and Sahm al-Sadat.",
            sourceReference = "Sayyid al-Sistani, Tawdih al-Masa'il, Rulings 1751–1850 (Qur'an 8:41)",
            contentType = "FIQH_RULING"
        ),
        // Zakat
        AhkamEntity(
            id = "ahkam_zakat_sistani",
            sectionId = "zakat",
            marjaId = "sistani",
            titleBn = "জাকাত এবং জাকাতুল ফিতরাহ",
            titleAr = "أحكام الزكاة وزكاة الفطرة",
            titleEn = "Zakat on Wealth and Zakat al-Fitr",
            rulingBn = "শিয়া ফিকহে জাকাত ৯টি নির্দিষ্ট বস্তুর ওপর ফরজ: গম, যব, খেজুর, কিশমিশ, স্বর্ণ মুদ্রা, রৌপ্য মুদ্রা, উট, গরু ও ছাগল/ভেড়া (নিসাব পূর্ণ হলে)। আধুনিক কাগজের মুদ্রায় জাকাত নয় বরং বাৎসরিক উদ্বৃত্তে খুমুস ফরজ হয়। ঈদুল ফিতরের দিন সামর্থ্যবান প্রত্যেক প্রাপ্তবয়স্ক ব্যক্তির ওপর নিজের ও পরিবারের সদস্যদের পক্ষ থেকে প্রায় ৩ কেজি প্রধান খাদ্য বা তার সমমূল্য জাকাতুল ফিতরাহ দেওয়া ফরজ।",
            rulingAr = "تجب الزكاة في تسعة أشياء: الغلات الأربع والأنعام الثلاثة والنقدين المسكوكين. وتجب زكاة الفطرة على البالغ العاقل غير الفقير بمقدار صاع (حوالي ٣ كغم) عن نفسه ومن يعوله.",
            rulingEn = "In Ja'fari Fiqh, Zakat on assets applies to nine specific items (wheat, barley, dates, raisins, minted gold/silver coins, camels, cattle, sheep/goats), while surplus paper currency savings fall under Khums. Zakat al-Fitr (approx. 3 kg of staple food or its value per dependent) is obligatory on Eid al-Fitr.",
            sourceReference = "Sayyid al-Sistani, Tawdih al-Masa'il, Rulings 1851–1995",
            contentType = "FIQH_RULING"
        ),
        // Hajj
        AhkamEntity(
            id = "ahkam_hajj_sistani",
            sectionId = "hajj",
            marjaId = "sistani",
            titleBn = "হজ ফরজ হওয়ার শর্ত (ইস্তিতায়াত)",
            titleAr = "شروط وجوب الحج والاستطاعة",
            titleEn = "Conditions of Obligation for Hajj (Istita'ah)",
            rulingBn = "জীবনে একবার হজ ফরজ হয় যখন একজন প্রাপ্তবয়স্ক ও সুস্থ বিবেকসম্পন্ন মুসলমানের আর্থ-সামাজিক ও শারীরিক সামর্থ্য (ইস্তিতায়াত) থাকে, যাতায়াতের পথ নিরাপদ হয় এবং হজ থেকে ফিরে আসার পর পরিবার ও নিজের জীবিকার ব্যবস্থা সুরক্ষিত থাকে।",
            rulingAr = "يجب الحج مرة واحدة في العمر على البالغ العاقل المستطيع مالياً وبدنياً مع أمن الطريق.",
            rulingEn = "Hajj is obligatory once in a lifetime upon a sane adult who possesses financial and physical capability (Istita'ah), safe passage, and sufficient livelihood after returning.",
            sourceReference = "Sayyid al-Sistani, Manasik al-Hajj, Ruling 1",
            contentType = "FIQH_RULING"
        ),
        // Umrah
        AhkamEntity(
            id = "ahkam_umrah_sistani",
            sectionId = "umrah",
            marjaId = "sistani",
            titleBn = "ওমরাহ মুফরাদাহ ও ওমরাহ তামাত্তু",
            titleAr = "أحكام العمرة المفردة وعمرة التمتع",
            titleEn = "Umrah Mufradah and Umrah al-Tamattu",
            rulingBn = "মীকাত থেকে ইহরাম বেঁধে কাবার ৭ চক্কর তাওয়াফ, মাকামে ইবরাহিমের পেছনে ২ রাকাত তাওয়াফের নামাজ, সাফা ও মারওয়ার মাঝে ৭ বার সাঈ, হজ/ওমরাহর তাকসির (চুল/নখ কাটা) এবং ওমরাহ মুফরাদায় তাওয়াফুন নিসা ও তার ২ রাকাত নামাজ আদায় করা আবশ্যক।",
            rulingAr = "أعمال العمرة المفردة: الإحرام من الميقات، الطواف، صلاة الطواف، السعي بين الصفا والمروة، التقصير، وطواف النساء وصلاته.",
            rulingEn = "Umrah Mufradah consists of Ihram from the Miqat, 7 circuits of Tawaf, 2-rak'ah Tawaf prayer, 7 rounds of Sa'y between Safa and Marwah, Taqsir, and Tawaf al-Nisa with its 2-rak'ah prayer.",
            sourceReference = "Sayyid al-Sistani, Manasik al-Hajj, Ch. on Umrah Mufradah",
            contentType = "FIQH_RULING"
        ),
        // Marriage
        AhkamEntity(
            id = "ahkam_marriage_sistani",
            sectionId = "marriage",
            marjaId = "sistani",
            titleBn = "বিবাহের আকদ ও শর্তাবলী",
            titleAr = "شروط عقد النكاح الصحيح",
            titleEn = "Conditions of a Valid Marriage Contract (Nikah)",
            rulingBn = "বৈধ বিবাহের জন্য বর ও কনের পূর্ণ সম্মতি, নির্দিষ্ট মোহরানা এবং সঠিক আরবি সিগাহ (ইজাব ও কুবুল) পাঠ করা আবশ্যক। শিয়া ফিকহে আকদের সময় দুজন সাক্ষীর উপস্থিতি ফরজ নয় (বরং তালাকের ক্ষেত্রে দুজন ন্যায়পরায়ণ সাক্ষী ফরজ); তবে কুমারী মেয়ের ক্ষেত্রে পিতা বা দাদার অনুমতি আবশ্যক (ইহতিয়াতে ওয়াজিব)।",
            rulingAr = "يشترط في عقد النكاح الرضا المتبادل وإجراء الصيغة العربية الصحيحة، ولا يشترط حضور شاهدين في عقد النكاح بخلاف الطلاق. ويلزم إذن الأب أو الجد للبكر الرشيدة على الأحوط وجوباً.",
            rulingEn = "A valid Nikah requires mutual consent, an agreed Mahr, and proper recitation of the marriage formula (Ijab and Qabul). Two witnesses are not mandatory at Nikah (unlike divorce), though permission of the father or paternal grandfather is required for a maiden daughter by obligatory precaution.",
            sourceReference = "Sayyid al-Sistani, Tawdih al-Masa'il, Rulings 2371–2390",
            contentType = "FIQH_RULING"
        ),
        // Divorce
        AhkamEntity(
            id = "ahkam_divorce_sistani",
            sectionId = "divorce",
            marjaId = "sistani",
            titleBn = "তালাক শুদ্ধ হওয়ার কঠোর শর্তসমূহ",
            titleAr = "شروط صحة الطلاق في الفقه الجعفري",
            titleEn = "Strict Conditions for a Valid Divorce (Talaq)",
            rulingBn = "জিয়াফরি ফিকহ অনুযায়ী তালাক তখনই শুদ্ধ হবে যখন: ১) স্ত্রী হায়েজ ও নিফাস থেকে পবিত্র অবস্থায় থাকেন এবং সেই পবিত্রকালে স্বামী-স্ত্রী সহবাস না হয়ে থাকে; ২) স্বামী সুস্থ বিবেকসম্পন্ন, স্বেচ্ছায় ও নির্দিষ্ট নিয়তে আরবি সিগাহ পাঠ করেন; ৩) তালাকের সময় দুজন ন্যায়পরায়ণ (আদিল) পুরুষ সাক্ষী সরাসরি উপস্থিত থেকে তালাকের বাক্য শোনেন। একসাথে তিন তালাক দিলে তা তিন তালাক হিসেবে গণ্য হয় না।",
            rulingAr = "يشترط في صحة الطلاق أن تكون الزوجة في طهر لم يواقعها فيه، وأن يوقع الصيغة العربية بحضور شاهدين عدلين يسمعانها في مجلس واحد.",
            rulingEn = "In Ja'fari Fiqh, divorce is valid ONLY if: (1) the wife is in a state of purity from menstruation/lochia during which no intimacy occurred; (2) the husband pronounces the exact Arabic formula with clear intention and free will; and (3) two just (Adil) male witnesses are simultaneously present to hear it. Pronouncing 'three divorces' at once does not count as three.",
            sourceReference = "Sayyid al-Sistani, Tawdih al-Masa'il, Rulings 2504–2522",
            contentType = "FIQH_RULING"
        ),
        // Business
        AhkamEntity(
            id = "ahkam_business_sistani",
            sectionId = "business",
            marjaId = "sistani",
            titleBn = "হালাল ব্যবসা ও সুদ (রিবা) নিষিদ্ধতা",
            titleAr = "أحكام التجارة وحرمة الربا",
            titleEn = "Halal Commerce and Prohibition of Usury (Riba)",
            rulingBn = "ক্রয়-বিক্রয়ে উভয় পক্ষের সম্মতি, পণ্যের পরিমাণ ও গুণাগুণ স্পষ্ট থাকা এবং ধোঁকা ও জুয়া (গারার) থেকে মুক্ত থাকা আবশ্যক। যেকোনো ধরনের সুদ (রিবা) হারাম। ইসলামী ব্যাংকিং বা অংশীদারি মুদারাবা/মুরাবাহা পদ্ধতিতে শরয়ী শর্ত মেনে ব্যবসা ও বিনিয়োগ বৈধ।",
            rulingAr = "يحرم الربا والغش والبيع الغرري المجهول، وتصح المعاملات التي تستوفي شروط العقد الشرعي.",
            rulingEn = "Commercial transactions require mutual consent, clear specification of goods and price, and freedom from deception (Gharar) and gambling. All forms of usury/interest (Riba) are strictly forbidden.",
            sourceReference = "Sayyid al-Sistani, Minhaj al-Salihin, Vol. 2 (Transactions)",
            contentType = "FIQH_RULING"
        ),
        // Inheritance
        AhkamEntity(
            id = "ahkam_inheritance_sistani",
            sectionId = "inheritance",
            marjaId = "sistani",
            titleBn = "শিয়া মিরাস (উত্তরাধিকার) ব্যবস্থার স্তরবিন্যাস",
            titleAr = "طبقات الإرث في الفقه الجعفري",
            titleEn = "Tiers of Inheritance in Ja'fari Jurisprudence",
            rulingBn = "মৃত ব্যক্তির ঋণ, ওয়াজিব হজ/খুমুস ও বৈধ ওসিয়ত (এক-তৃতীয়াংশ পর্যন্ত) পরিশোধের পর উত্তরাধিকার ৩টি স্তরে বণ্টিত হয়: ১ম স্তর—মাতা-পিতা এবং সন্তান-সন্ততি (পুত্র ও কন্যা, ও পুত্রের অবর্তমানে একমাত্র কন্যাই সম্পূর্ণ সম্পদ বা স্তরের অংশ পায়); ২য় স্তর—দাদা-দাদি ও ভাই-বোন; ৩য় স্তর—চাচা-ফুফু ও মামা-খালা। পূর্ববর্তী স্তরে কেউ জীবিত থাকলে পরবর্তী স্তর সম্পদ পায় না। স্বামী বা স্ত্রী নিজ নিজ নির্ধারিত অংশ সর্বাবস্থায় পান।",
            rulingAr = "الورثة على ثلاث طبقات: الأولى الأبوان والأولاد، والثانية الأجداد والإخوة، والثالثة الأعمام والأخوال. لا ترث طبقة مع وجود فرد من الطبقة السابقة، ويرث الزوجان سهمهما في كل حال.",
            rulingEn = "After settling debts, obligatory religious dues, and valid bequests (up to 1/3), heirs inherit in three strict tiers: Tier 1 (parents and children—where a lone daughter inherits the entire residue without distant agnates taking it); Tier 2 (grandparents and siblings); Tier 3 (paternal/maternal aunts and uncles). Surviving spouses always receive their Qur'anic share.",
            sourceReference = "Sayyid al-Sistani, Tawdih al-Masa'il, Rulings 2740–2795",
            contentType = "FIQH_RULING"
        ),
        // Food and drink
        AhkamEntity(
            id = "ahkam_food_sistani",
            sectionId = "food_drink",
            marjaId = "sistani",
            titleBn = "হালাল ও হারাম খাদ্য এবং সামুদ্রিক প্রাণীর হুকুম",
            titleAr = "أحكام الأطعمة والأشربة والأسماك",
            titleEn = "Halal Food, Slaughter, and Seafood Rules",
            rulingBn = "গবাদিপশু ও পাখির গোশত হালাল হওয়ার জন্য ইসলামী জবেহ (কিবলামুখী করে, আল্লাহর নাম নিয়ে, লোহার ছুরি দিয়ে চারটি রগ কাটা) শর্ত। সামুদ্রিক প্রাণীর মধ্যে কেবল যেসব মাছের শরীরে আঁশ (scales) রয়েছে তা-ই খাওয়া হালাল (যেমন ইলিশ, রুই ইত্যাদি; আয়াতুল্লাহ সিস্তানী ও প্রসিদ্ধ ফকিহদের মতে চিংড়ি জায়েজ কারণ এর খোলস-আঁশ রয়েছে, তবে কাঁকড়া, স্কুইড, অক্টোপাস ও আঁশবিহীন মাছ খাওয়া জায়েজ নয়)।",
            rulingAr = "لا يحل من حيوان البحر إلا السمك ذو الفلس، ويلزم التذكية الشرعية للأنعام والطيور المحللة.",
            rulingEn = "Land animals and birds require proper Islamic slaughter (Dhabihah) facing Qibla in Allah's name. Among marine creatures, only fish possessing scales (including shrimp/prawns) are permissible; scale-less fish, crab, lobster, and octopus are impermissible in Ja'fari Fiqh.",
            sourceReference = "Sayyid al-Sistani, Tawdih al-Masa'il, Rulings 2628–2640",
            contentType = "FIQH_RULING"
        ),
        // Dress
        AhkamEntity(
            id = "ahkam_dress_sistani",
            sectionId = "dress",
            marjaId = "sistani",
            titleBn = "নামাজের পোশাকের শর্ত ও পর্দা (হিজাব)",
            titleAr = "شروط لباس المصلي وأحكام الحجاب",
            titleEn = "Prayer Garment Conditions and Modesty (Hijab)",
            rulingBn = "নামাজ আদায়কারীর পোশাক পাক হতে হবে, চুরি করা/গাসবি হতে পারবে না, মৃত বা হারাম প্রাণীর চামড়া/লোম থেকে তৈরি হতে পারবে না এবং পুরুষের জন্য খাঁটি রেশম বা স্বর্ণের অলংকার পরা হারাম। পর্দার ক্ষেত্রে প্রাপ্তবয়স্ক নারীর জন্য গায়রে মাহরামের সামনে মুখমণ্ডল ও কবজি পর্যন্ত হাত ব্যতীত সমস্ত শরীর আবৃত রাখা ফরজ।",
            rulingAr = "يشترط في لباس المصلي الطهارة والإباحة، وألا يكون من أجزاء الميتة أو غير مأكول اللحم، ويحرم على الرجال لبس الحرير الخالص والذهب.",
            rulingEn = "Prayer garments must be Tahir, lawfully acquired (not usurped), and not made from impure or non-halal animal parts. Pure silk and gold jewelry are forbidden for men. Hijab requires covering the body and hair before non-Mahram men except the face and hands up to the wrists.",
            sourceReference = "Sayyid al-Sistani, Tawdih al-Masa'il, Rulings 796–840, 2433",
            contentType = "FIQH_RULING"
        ),
        // Daily Rulings
        AhkamEntity(
            id = "ahkam_daily_wahid",
            sectionId = "daily_rulings",
            marjaId = "wahid",
            titleBn = "দৈনন্দিন নামাজ একত্রে পড়া (জোহর-আসর ও মাগরিব-ইশা)",
            titleAr = "الجمع بين الصلاتين",
            titleEn = "Combining Dhuhr-Asr and Maghrib-Isha Prayers",
            rulingBn = "পাঁচ ওয়াক্ত নামাজ পাঁচ পৃথক সময়ে (ফদিলাতের সময়ে) আদায় করা মুস্তাহাব ও সর্বোত্তম। তবে শরীয়তসম্মতভাবে জোহর হওয়ার পর আসর এবং মাগরিব হওয়ার পর ইশা একত্রে বা পরপর আদায় করা সর্বাবস্থায় জায়েজ (মুসলিম ও অন্যান্য সহিহ সূত্রে মহানবী সা. কোনো সফর বা ভয় ছাড়াই একত্রে আদায় করেছেন)।",
            rulingAr = "يجوز الجمع بين الظهر والعصر، وبين المغرب والعشاء في الحضر والسفر، وإن كان التفريق في أوقات الفضيلة أفضل.",
            rulingEn = "Praying each of the five daily prayers in its distinct prime time (Fadilah) is recommended and superior. However, combining Dhuhr with Asr and Maghrib with Isha sequentially is permissible at all times, based on Prophetic precedent.",
            sourceReference = "Ayatollah Wahid Khorasani, Tawdih al-Masa'il; Sahih Muslim, Book of Travelers' Prayer",
            contentType = "FIQH_RULING"
        ),
        // Q&A
        AhkamEntity(
            id = "ahkam_qa_fayadh",
            sectionId = "qa",
            marjaId = "fayadh",
            titleBn = "প্রশ্ন: দুই বা ততোধিক মারজার মধ্যে কার তাকলিদ করবো? (ও ট্যাটু সংক্রান্ত প্রশ্ন)",
            titleAr = "الاستفتاء: تقليد الأعلم وحكم الوشم",
            titleEn = "Q&A: Following the Most Learned Marja & Ruling on Tattoos",
            rulingBn = "উত্তর (আয়াতুল্লাহ আল-ফায়াদ ও প্রসিদ্ধ মারজাগণ): ১) শরয়ী হুকুমে 'আ'লাম' (সর্বাধিক জ্ঞানী ও মুত্তাকী) মুজতাহিদের তাকলিদ করা আবশ্যক। ২) ত্বকের নিচে কালি দিয়ে ট্যাটু করলে তা ওজু ও গোসলে পানি পৌঁছাতে বাধা দেয় না কারণ এটি চামড়ার ভেতরে থাকে; তবে শরীরে অনুপযুক্ত চিহ্ন এড়ানো উচিত এবং যদি তা ইসলামী শালীনতাবিরোধী হয় বা ক্ষতি করে তবে তা বর্জনীয়।",
            rulingAr = "يجب تقليد الأعلم. والوشم تحت الجلد لا يمنع من وصول الماء في الوضوء والغسل، وإن كان تركه أولى.",
            rulingEn = "Answer: (1) One must follow the most learned (A'lam) living Mujtahid. (2) Ink situated beneath the outer skin layer does not block water during Wudu or Ghusl, though avoiding harmful or inappropriate markings is advised.",
            sourceReference = "Ayatollah al-Fayadh / Sayyid al-Sistani, Contemporary Q&A (Istifta'at)",
            contentType = "SCHOLARLY_OPINION"
        )
    )
}
