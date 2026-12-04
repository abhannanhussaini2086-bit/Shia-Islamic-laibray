package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.QuranAyahEntity
import com.example.data.local.QuranSurahEntity
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.ContentType
import com.example.tools.AudioPlaybackState
import com.example.ui.components.AudioPlayerBar
import com.example.ui.components.ContentTypeBadge
import com.example.ui.components.SacredTopBar
import com.example.ui.components.TextActionToolbar
import com.example.ui.components.copyToClipboard
import com.example.ui.components.shareTextContent
import com.example.ui.theme.arabicScriptTextStyle
import com.example.ui.theme.banglaReadingTextStyle
import com.example.ui.theme.englishReadingTextStyle

@Composable
fun QuranHubScreen(
    language: AppLanguage,
    surahs: List<QuranSurahEntity>,
    lastSurah: Int,
    lastAyah: Int,
    onBack: () -> Unit,
    onOpenSurah: (Int) -> Unit,
    onOpenJuz: (Int) -> Unit,
    onDownloadSurah: (Int) -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    var search by remember { mutableStateOf("") }

    val filteredSurahs = remember(surahs, search) {
        val q = search.trim()
        if (q.isEmpty()) surahs else surahs.filter {
            it.surahNumber.toString() == q ||
                it.nameBn.contains(q, true) ||
                it.nameAr.contains(q, true) ||
                it.nameEn.contains(q, true) ||
                it.transliteration.contains(q, true)
        }
    }

    Scaffold(
        topBar = { SacredTopBar(title = AppStrings.quran(language), onBack = onBack) }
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
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(125.dp)
                        .clip(RoundedCornerShape(18.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_quran_banner),
                        contentDescription = "Holy Quran Manuscript",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(Brush.horizontalGradient(listOf(Color(0xD907241B), Color(0x6607241B))))
                    )
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(14.dp),
                        verticalArrangement = Arrangement.SpaceBetween
                    ) {
                        ContentTypeBadge(ContentType.QURAN, language)
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = AppStrings.continueReading(language),
                                    color = Color(0xFFF6E7C1),
                                    style = MaterialTheme.typography.labelLarge
                                )
                                Text(
                                    text = "Surah $lastSurah • Ayah $lastAyah",
                                    color = Color.White,
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Button(
                                onClick = { onOpenSurah(lastSurah) },
                                modifier = Modifier.testTag("quran_continue_btn")
                            ) {
                                Text("Open")
                            }
                        }
                    }
                }

                Spacer(modifier = Modifier.height(10.dp))
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    placeholder = { Text("Search 114 Surahs (Bangla / Arabic / English)...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("quran_search_input")
                )
                Spacer(modifier = Modifier.height(6.dp))

                TabRow(selectedTabIndex = selectedTab) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("Surah (114)") }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("Juz (30)") }
                    )
                }
            }

            if (selectedTab == 0) {
                LazyColumn(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(filteredSurahs, key = { it.surahNumber }) { surah ->
                        Card(
                            onClick = { onOpenSurah(surah.surahNumber) },
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("surah_card_${surah.surahNumber}")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                                    Box(
                                        modifier = Modifier
                                            .size(40.dp)
                                            .clip(CircleShape)
                                            .background(MaterialTheme.colorScheme.primaryContainer),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = "${surah.surahNumber}",
                                            style = MaterialTheme.typography.labelLarge,
                                            fontWeight = FontWeight.Bold,
                                            color = MaterialTheme.colorScheme.onPrimaryContainer
                                        )
                                    }
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = when (language) {
                                                AppLanguage.BANGLA -> surah.nameBn
                                                AppLanguage.ARABIC -> surah.nameAr
                                                AppLanguage.ENGLISH -> surah.nameEn
                                            },
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "${surah.transliteration} • ${surah.ayahCount} Ayahs • Juz ${surah.juzStart}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Text(
                                        text = surah.nameAr,
                                        style = arabicScriptTextStyle(14f),
                                        color = MaterialTheme.colorScheme.primary
                                    )
                                    IconButton(
                                        onClick = { onDownloadSurah(surah.surahNumber) },
                                        modifier = Modifier.minimumInteractiveComponentSize()
                                    ) {
                                        Icon(
                                            imageVector = if (surah.isDownloadedOffline) Icons.Default.CloudDone else Icons.Default.CloudDownload,
                                            contentDescription = "Save Surah offline",
                                            tint = if (surah.isDownloadedOffline) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
                                }
                            }
                        }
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
                    items((1..30).toList()) { juz ->
                        val matchingSurahs = surahs.filter { juz in it.juzStart..it.juzEnd }
                        Card(
                            onClick = { onOpenJuz(juz) },
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("juz_card_$juz")
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(14.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column {
                                        Text(
                                            text = when (language) {
                                                AppLanguage.BANGLA -> "পারা / জুয $juz"
                                                AppLanguage.ARABIC -> "الجزء $juz"
                                                AppLanguage.ENGLISH -> "Juz $juz"
                                            },
                                            style = MaterialTheme.typography.titleMedium,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = matchingSurahs.joinToString(", ") { it.nameEn },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = MaterialTheme.colorScheme.onSurfaceVariant
                                        )
                                    }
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
fun QuranReaderScreen(
    surah: QuranSurahEntity?,
    ayahs: List<QuranAyahEntity>,
    loadState: String?,
    language: AppLanguage,
    fontSizeSp: Float,
    audioState: AudioPlaybackState,
    onLoadSurah: (Int, Boolean) -> Unit,
    onChangeFontSize: (Float) -> Unit,
    onBack: () -> Unit,
    onPlayAudio: (QuranAyahEntity) -> Unit,
    onPauseAudio: () -> Unit,
    onRepeatToggle: () -> Unit,
    onStopAudio: () -> Unit,
    onMarkLastRead: (Int, Int) -> Unit,
    onToggleBookmark: (String, Boolean) -> Unit,
    onToggleFavorite: (String, Boolean) -> Unit
) {
    val context = LocalContext.current
    val surahNumber = surah?.surahNumber ?: 1

    LaunchedEffect(surahNumber) {
        onLoadSurah(surahNumber, false)
    }

    val title = when {
        surah == null -> AppStrings.quran(language)
        language == AppLanguage.BANGLA -> "${surah.surahNumber}. ${surah.nameBn}"
        language == AppLanguage.ARABIC -> "${surah.surahNumber}. ${surah.nameAr}"
        else -> "${surah.surahNumber}. ${surah.nameEn}"
    }

    Scaffold(
        topBar = {
            SacredTopBar(
                title = title,
                onBack = onBack,
                fontSizeSp = fontSizeSp,
                onChangeFontSize = onChangeFontSize
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (loadState == "LOADING" && ayahs.isEmpty()) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator()
                        Spacer(modifier = Modifier.height(10.dp))
                        Text("Fetching Surah $surahNumber (Arabic, Bangla, English) & saving offline...")
                    }
                }
                return@Scaffold
            }

            if (ayahs.isEmpty() && loadState != null) {
                Box(Modifier.fillMaxSize().padding(24.dp), contentAlignment = Alignment.Center) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Text(loadState, textAlign = TextAlign.Center)
                        Button(onClick = { onLoadSurah(surahNumber, true) }) {
                            Text("Retry Download for Offline Reading")
                        }
                    }
                }
                return@Scaffold
            }

            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    Surface(
                        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            ContentTypeBadge(ContentType.QURAN, language)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = surah?.nameAr ?: "",
                                style = arabicScriptTextStyle(22f),
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${surah?.revelationType ?: ""} • ${surah?.ayahCount ?: ayahs.size} Ayahs",
                                style = MaterialTheme.typography.labelSmall
                            )
                            if (surahNumber != 1 && surahNumber != 9) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                                    style = arabicScriptTextStyle(18f),
                                    color = MaterialTheme.colorScheme.primary
                                )
                            }
                        }
                    }
                }

                items(ayahs, key = { it.id }) { ayah ->
                    Card(
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ayah_card_${ayah.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(14.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = "${ayah.surahNumber}:${ayah.ayahNumber} • Juz ${ayah.juzNumber}",
                                        style = MaterialTheme.typography.labelSmall,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                OutlinedButton(
                                    onClick = { onMarkLastRead(ayah.surahNumber, ayah.ayahNumber) }
                                ) {
                                    Text("Mark Last Read", style = MaterialTheme.typography.labelSmall)
                                }
                            }

                            Text(
                                text = ayah.arabicText,
                                style = arabicScriptTextStyle(fontSizeSp),
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth()
                            )

                            Text(
                                text = ayah.translationBn,
                                style = banglaReadingTextStyle(fontSizeSp)
                            )

                            Text(
                                text = ayah.translationEn,
                                style = englishReadingTextStyle(fontSizeSp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            AudioPlayerBar(
                                itemId = ayah.id,
                                title = "Surah ${ayah.surahNumber}:${ayah.ayahNumber}",
                                audioState = audioState,
                                onPlayPause = {
                                    if (audioState.activeItemId == ayah.id && audioState.isPlaying) {
                                        onPauseAudio()
                                    } else {
                                        onPlayAudio(ayah)
                                    }
                                },
                                onRepeatToggle = onRepeatToggle,
                                onStop = onStopAudio
                            )

                            TextActionToolbar(
                                isFavorite = ayah.isFavorite,
                                isBookmarked = ayah.isBookmarked,
                                onToggleFavorite = { onToggleFavorite(ayah.id, !ayah.isFavorite) },
                                onToggleBookmark = { onToggleBookmark(ayah.id, !ayah.isBookmarked) },
                                onCopy = {
                                    copyToClipboard(
                                        context,
                                        "Qur'an ${ayah.surahNumber}:${ayah.ayahNumber}",
                                        "${ayah.arabicText}\n\n${ayah.translationBn}\n\n${ayah.translationEn}\n\n(Al-Qur'an ${ayah.surahNumber}:${ayah.ayahNumber})"
                                    )
                                },
                                onShare = {
                                    shareTextContent(
                                        context,
                                        "Qur'an ${ayah.surahNumber}:${ayah.ayahNumber}",
                                        "${ayah.arabicText}\n\n${ayah.translationBn}\n\n${ayah.translationEn}"
                                    )
                                },
                                language = language
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun QuranJuzScreen(
    juzNumber: Int,
    surahs: List<QuranSurahEntity>,
    language: AppLanguage,
    onBack: () -> Unit,
    onOpenSurah: (Int) -> Unit
) {
    val juzSurahs = remember(surahs, juzNumber) {
        surahs.filter { juzNumber in it.juzStart..it.juzEnd }
    }

    Scaffold(
        topBar = { SacredTopBar(title = "Juz $juzNumber", onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(juzSurahs, key = { it.surahNumber }) { surah ->
                Card(
                    onClick = { onOpenSurah(surah.surahNumber) },
                    shape = RoundedCornerShape(14.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "${surah.surahNumber}. " + when (language) {
                                    AppLanguage.BANGLA -> surah.nameBn
                                    AppLanguage.ARABIC -> surah.nameAr
                                    AppLanguage.ENGLISH -> surah.nameEn
                                },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${surah.ayahCount} Ayahs • ${surah.revelationType}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Text(surah.nameAr, style = arabicScriptTextStyle(15f), color = MaterialTheme.colorScheme.primary)
                    }
                }
            }
        }
    }
}
