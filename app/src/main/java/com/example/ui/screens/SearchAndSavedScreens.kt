package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DeleteSweep
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.AhkamEntity
import com.example.data.local.BookChapterEntity
import com.example.data.local.DuaEntity
import com.example.data.local.HadithEntity
import com.example.data.local.HistoryEntryEntity
import com.example.data.local.QuranAyahEntity
import com.example.data.local.UserPreferences
import com.example.data.local.ZiyaratEntity
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.ContentType
import com.example.model.RecognizedMarjas
import com.example.model.ThemeMode
import com.example.ui.components.ContentTypeBadge
import com.example.ui.components.LanguageSelectorPills
import com.example.ui.components.SacredTopBar
import com.example.ui.viewmodel.GlobalSearchResults

@Composable
fun GlobalSearchScreen(
    language: AppLanguage,
    query: String,
    results: GlobalSearchResults,
    onQueryChange: (String) -> Unit,
    onBack: () -> Unit,
    onNavigate: (String) -> Unit
) {
    var domainFilter by remember { mutableStateOf("ALL") }
    val domains = listOf("ALL", "DUA", "ZIYARAT", "HADITH", "QURAN", "BOOKS", "AHKAM")

    Scaffold(
        topBar = { SacredTopBar(title = AppStrings.search(language), onBack = onBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                OutlinedTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    placeholder = { Text(AppStrings.searchPlaceholder(language)) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("global_search_input")
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(domains) { dom ->
                        FilterChip(
                            selected = domainFilter == dom,
                            onClick = { domainFilter = dom },
                            label = { Text(dom) }
                        )
                    }
                }
            }

            if (query.isBlank()) {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Icon(Icons.Default.Search, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text(
                            text = when (language) {
                                AppLanguage.BANGLA -> "বাংলা, আরবি বা ইংরেজিতে যেকোনো শব্দ লিখুন (যেমন: কুমাইল, আশুরা, সাক্বালাইন, ওজু)"
                                AppLanguage.ARABIC -> "اكتب كلمة للبحث في الأدعية والزيارات والأحاديث والقرآن والكتب والأحكام"
                                AppLanguage.ENGLISH -> "Type any keyword in Bangla, Arabic, or English (e.g., Kumayl, Ashura, Thaqalayn, Wudu)"
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    item {
                        Text(
                            text = "${results.totalCount} matches found",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }

                    if (domainFilter == "ALL" || domainFilter == "DUA") {
                        items(results.duas, key = { "d_${it.id}" }) { dua ->
                            SearchResultCard(
                                contentType = ContentType.DUA,
                                language = language,
                                title = when (language) {
                                    AppLanguage.BANGLA -> dua.titleBn
                                    AppLanguage.ARABIC -> dua.titleAr
                                    AppLanguage.ENGLISH -> dua.titleEn
                                },
                                preview = dua.translationBn,
                                source = dua.sourceReference,
                                onClick = { onNavigate("dua_detail/${dua.id}") }
                            )
                        }
                    }

                    if (domainFilter == "ALL" || domainFilter == "ZIYARAT") {
                        items(results.ziyarats, key = { "z_${it.id}" }) { z ->
                            SearchResultCard(
                                contentType = ContentType.ZIYARAT,
                                language = language,
                                title = when (language) {
                                    AppLanguage.BANGLA -> z.titleBn
                                    AppLanguage.ARABIC -> z.titleAr
                                    AppLanguage.ENGLISH -> z.titleEn
                                },
                                preview = z.translationBn,
                                source = z.sourceReference,
                                onClick = { onNavigate("ziyarat_detail/${z.id}") }
                            )
                        }
                    }

                    if (domainFilter == "ALL" || domainFilter == "HADITH") {
                        items(results.hadiths, key = { "h_${it.id}" }) { h ->
                            SearchResultCard(
                                contentType = ContentType.HADITH,
                                language = language,
                                title = when (language) {
                                    AppLanguage.BANGLA -> h.narratorBn
                                    AppLanguage.ARABIC -> h.narratorAr
                                    AppLanguage.ENGLISH -> h.narratorEn
                                },
                                preview = h.translationBn,
                                source = "${h.sourceBook} • ${h.hadithNumber}",
                                onClick = { onNavigate("hadith_list/${h.imamId}") }
                            )
                        }
                    }

                    if (domainFilter == "ALL" || domainFilter == "QURAN") {
                        items(results.ayahs, key = { "q_${it.id}" }) { a ->
                            SearchResultCard(
                                contentType = ContentType.QURAN,
                                language = language,
                                title = "Surah ${a.surahNumber}:${a.ayahNumber}",
                                preview = "${a.arabicText}\n${a.translationBn}",
                                source = "Al-Qur'an • Juz ${a.juzNumber}",
                                onClick = { onNavigate("quran_reader/${a.surahNumber}") }
                            )
                        }
                    }

                    if (domainFilter == "ALL" || domainFilter == "BOOKS") {
                        items(results.bookChapters, key = { "b_${it.id}" }) { ch ->
                            SearchResultCard(
                                contentType = ContentType.SCHOLARLY_OPINION,
                                language = language,
                                title = when (language) {
                                    AppLanguage.BANGLA -> ch.titleBn
                                    AppLanguage.ARABIC -> ch.titleAr
                                    AppLanguage.ENGLISH -> ch.titleEn
                                },
                                preview = ch.contentBn,
                                source = ch.sourceNote,
                                onClick = { onNavigate("book_reader/${ch.bookId}") }
                            )
                        }
                    }

                    if (domainFilter == "ALL" || domainFilter == "AHKAM") {
                        items(results.ahkam, key = { "a_${it.id}" }) { r ->
                            SearchResultCard(
                                contentType = ContentType.FIQH_RULING,
                                language = language,
                                title = when (language) {
                                    AppLanguage.BANGLA -> r.titleBn
                                    AppLanguage.ARABIC -> r.titleAr
                                    AppLanguage.ENGLISH -> r.titleEn
                                },
                                preview = r.rulingBn,
                                source = r.sourceReference,
                                onClick = { onNavigate("ahkam") }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun SearchResultCard(
    contentType: ContentType,
    language: AppLanguage,
    title: String,
    preview: String,
    source: String,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        shape = RoundedCornerShape(14.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            ContentTypeBadge(contentType, language)
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Text(preview, style = MaterialTheme.typography.bodyMedium, maxLines = 2, overflow = TextOverflow.Ellipsis)
            Text(source, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
    }
}

@Composable
fun SavedAndHistoryScreen(
    language: AppLanguage,
    savedDuas: List<DuaEntity>,
    savedZiyarats: List<ZiyaratEntity>,
    savedHadiths: List<HadithEntity>,
    savedAhkam: List<AhkamEntity>,
    savedChapters: List<BookChapterEntity>,
    savedAyahs: List<QuranAyahEntity>,
    history: List<HistoryEntryEntity>,
    onClearHistory: () -> Unit,
    onBack: () -> Unit,
    onNavigate: (String) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }

    Scaffold(
        topBar = {
            SacredTopBar(
                title = AppStrings.saved(language),
                onBack = onBack,
                actions = {
                    if (selectedTab == 2 && history.isNotEmpty()) {
                        IconButton(
                            onClick = onClearHistory,
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Icon(Icons.Default.DeleteSweep, contentDescription = "Clear history")
                        }
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            TabRow(
                selectedTabIndex = selectedTab,
                modifier = Modifier.widthIn(max = 720.dp)
            ) {
                Tab(
                    selected = selectedTab == 0,
                    onClick = { selectedTab = 0 },
                    icon = { Icon(Icons.Default.Favorite, contentDescription = null) },
                    text = { Text("Favorites") }
                )
                Tab(
                    selected = selectedTab == 1,
                    onClick = { selectedTab = 1 },
                    icon = { Icon(Icons.Default.Bookmark, contentDescription = null) },
                    text = { Text("Bookmarks") }
                )
                Tab(
                    selected = selectedTab == 2,
                    onClick = { selectedTab = 2 },
                    icon = { Icon(Icons.Default.History, contentDescription = null) },
                    text = { Text("History") }
                )
            }

            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (selectedTab == 0 || selectedTab == 1) {
                    val isFavTab = selectedTab == 0
                    val fDuas = savedDuas.filter { if (isFavTab) it.isFavorite else it.isBookmarked }
                    val fZiyarat = savedZiyarats.filter { if (isFavTab) it.isFavorite else it.isBookmarked }
                    val fHadith = savedHadiths.filter { if (isFavTab) it.isFavorite else it.isBookmarked }
                    val fAhkam = savedAhkam.filter { if (isFavTab) it.isFavorite else it.isBookmarked }
                    val fChaps = savedChapters.filter { if (isFavTab) it.isFavorite else it.isBookmarked }
                    val fAyahs = savedAyahs.filter { if (isFavTab) it.isFavorite else it.isBookmarked }

                    val empty = fDuas.isEmpty() && fZiyarat.isEmpty() && fHadith.isEmpty() &&
                        fAhkam.isEmpty() && fChaps.isEmpty() && fAyahs.isEmpty()
                    if (empty) {
                        item {
                            Text(
                                text = "Nothing saved here yet. Tap the heart or bookmark icon on any Dua, Ziyarat, Hadith, Ayah, Book, or Ruling.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        items(fDuas, key = { "sd_${it.id}" }) { d ->
                            SearchResultCard(ContentType.DUA, language, d.titleBn, d.translationEn, d.sourceReference) {
                                onNavigate("dua_detail/${d.id}")
                            }
                        }
                        items(fZiyarat, key = { "sz_${it.id}" }) { z ->
                            SearchResultCard(ContentType.ZIYARAT, language, z.titleBn, z.translationEn, z.sourceReference) {
                                onNavigate("ziyarat_detail/${z.id}")
                            }
                        }
                        items(fHadith, key = { "sh_${it.id}" }) { h ->
                            SearchResultCard(ContentType.HADITH, language, h.narratorBn, h.translationBn, h.sourceBook) {
                                onNavigate("hadith_list/${h.imamId}")
                            }
                        }
                        items(fAhkam, key = { "sa_${it.id}" }) { r ->
                            SearchResultCard(ContentType.FIQH_RULING, language, r.titleBn, r.rulingBn, r.sourceReference) {
                                onNavigate("ahkam")
                            }
                        }
                        items(fChaps, key = { "sc_${it.id}" }) { ch ->
                            SearchResultCard(ContentType.SCHOLARLY_OPINION, language, ch.titleBn, ch.contentBn, ch.sourceNote) {
                                onNavigate("book_reader/${ch.bookId}")
                            }
                        }
                        items(fAyahs, key = { "sq_${it.id}" }) { a ->
                            SearchResultCard(ContentType.QURAN, language, "Surah ${a.surahNumber}:${a.ayahNumber}", a.translationBn, "Al-Qur'an") {
                                onNavigate("quran_reader/${a.surahNumber}")
                            }
                        }
                    }
                } else {
                    if (history.isEmpty()) {
                        item {
                            Text(
                                text = "Recently viewed Duas, Ziyarat, Hadith, and Books will appear here.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    } else {
                        items(history, key = { it.id }) { entry ->
                            Card(
                                onClick = {
                                    when (entry.itemType) {
                                        "DUA" -> onNavigate("dua_detail/${entry.itemId}")
                                        "ZIYARAT" -> onNavigate("ziyarat_detail/${entry.itemId}")
                                        "HADITH" -> onNavigate("hadith_list/${entry.itemId}")
                                        "BOOK" -> onNavigate("book_reader/${entry.itemId}")
                                    }
                                },
                                shape = RoundedCornerShape(14.dp),
                                colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(entry.itemType, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.primary)
                                    Text(
                                        text = when (language) {
                                            AppLanguage.BANGLA -> entry.titleBn
                                            AppLanguage.ARABIC -> entry.titleAr
                                            AppLanguage.ENGLISH -> entry.titleEn
                                        },
                                        style = MaterialTheme.typography.titleMedium,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(entry.subtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun SettingsScreen(
    prefs: UserPreferences,
    statusMessage: String?,
    onSelectLanguage: (AppLanguage) -> Unit,
    onSelectThemeMode: (ThemeMode) -> Unit,
    onChangeFontSize: (Float) -> Unit,
    onOpenAhkamMarja: () -> Unit,
    onOpenAdmin: () -> Unit,
    onSyncRemotePack: (String) -> Unit,
    onBack: () -> Unit
) {
    var remoteUrl by remember(prefs.remoteUpdateUrl) { mutableStateOf(prefs.remoteUpdateUrl) }
    val marja = RecognizedMarjas.findById(prefs.selectedMarjaId)

    Scaffold(
        topBar = { SacredTopBar(title = AppStrings.settings(prefs.language), onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            item {
                Column(
                    modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("Language / ভাষা / اللغة", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            LanguageSelectorPills(current = prefs.language, onSelect = onSelectLanguage)
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            Text("Appearance / Theme", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                ThemeMode.entries.forEach { mode ->
                                    FilterChip(
                                        selected = prefs.themeMode == mode,
                                        onClick = { onSelectThemeMode(mode) },
                                        label = { Text(mode.name) }
                                    )
                                }
                            }
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                            Text("Reading Font Size: ${prefs.fontSizeSp.toInt()} sp", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Slider(
                                value = prefs.fontSizeSp,
                                onValueChange = onChangeFontSize,
                                valueRange = 14f..30f
                            )
                        }
                    }

                    Surface(
                        onClick = onOpenAhkamMarja,
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(AppStrings.selectMarja(prefs.language), style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(marja.name(prefs.language), style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                        }
                    }

                    Surface(
                        shape = RoundedCornerShape(16.dp),
                        color = MaterialTheme.colorScheme.surface,
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            Text("OTA Content Updates (Without Reinstall)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            Text(
                                "Fetch updated Duas, Ziyarat, Hadith, Books, or Ahkam JSON pack from an official URL.",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                            OutlinedTextField(
                                value = remoteUrl,
                                onValueChange = { remoteUrl = it },
                                placeholder = { Text("https://.../shia_library_pack.json") },
                                singleLine = true,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Button(
                                onClick = { if (remoteUrl.isNotBlank()) onSyncRemotePack(remoteUrl.trim()) },
                                enabled = remoteUrl.isNotBlank()
                            ) {
                                Text("Check & Apply Content Update")
                            }
                            if (!statusMessage.isNullOrBlank()) {
                                Text(
                                    text = statusMessage,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }

                    Button(
                        onClick = onOpenAdmin,
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("settings_open_admin_btn")
                    ) {
                        Text(AppStrings.adminPanel(prefs.language))
                    }
                }
            }
        }
    }
}
