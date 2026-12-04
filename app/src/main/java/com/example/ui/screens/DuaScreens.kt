package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.data.local.CategoryEntity
import com.example.data.local.DuaEntity
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.ContentType
import com.example.tools.AudioPlaybackState
import com.example.ui.components.AudioPlayerBar
import com.example.ui.components.ContentTypeBadge
import com.example.ui.components.SacredTopBar
import com.example.ui.components.SourceReferenceBox
import com.example.ui.components.TextActionToolbar
import com.example.ui.components.copyToClipboard
import com.example.ui.components.shareTextContent
import com.example.ui.theme.arabicScriptTextStyle
import com.example.ui.theme.banglaReadingTextStyle
import com.example.ui.theme.englishReadingTextStyle

@Composable
fun DuaListScreen(
    language: AppLanguage,
    categories: List<CategoryEntity>,
    duas: List<DuaEntity>,
    onBack: () -> Unit,
    onOpenDua: (String) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("ALL") }
    var filterText by remember { mutableStateOf("") }

    val duaCategories = remember(categories) { categories.filter { it.domain == "DUA" } }
    val filteredDuas = remember(duas, selectedCategory, filterText) {
        duas.filter { dua ->
            val catOk = selectedCategory == "ALL" || dua.categoryId == selectedCategory
            val q = filterText.trim()
            val queryOk = q.isEmpty() ||
                dua.titleBn.contains(q, true) ||
                dua.titleAr.contains(q, true) ||
                dua.titleEn.contains(q, true) ||
                dua.translationBn.contains(q, true) ||
                dua.translationEn.contains(q, true)
            catOk && queryOk
        }
    }

    Scaffold(
        topBar = {
            SacredTopBar(title = AppStrings.dua(language), onBack = onBack)
        }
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
                    value = filterText,
                    onValueChange = { filterText = it },
                    placeholder = { Text(AppStrings.search(language)) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("dua_search_input")
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    contentPadding = PaddingValues(vertical = 4.dp)
                ) {
                    item {
                        FilterChip(
                            selected = selectedCategory == "ALL",
                            onClick = { selectedCategory = "ALL" },
                            label = {
                                Text(
                                    when (language) {
                                        AppLanguage.BANGLA -> "সকল দোয়া (${duas.size})"
                                        AppLanguage.ARABIC -> "جميع الأدعية (${duas.size})"
                                        AppLanguage.ENGLISH -> "All (${duas.size})"
                                    }
                                )
                            }
                        )
                    }
                    items(duaCategories, key = { it.id }) { cat ->
                        FilterChip(
                            selected = selectedCategory == cat.id,
                            onClick = { selectedCategory = cat.id },
                            label = {
                                Text(
                                    when (language) {
                                        AppLanguage.BANGLA -> cat.titleBn
                                        AppLanguage.ARABIC -> cat.titleAr
                                        AppLanguage.ENGLISH -> cat.titleEn
                                    }
                                )
                            }
                        )
                    }
                }
            }

            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filteredDuas, key = { it.id }) { dua ->
                    Card(
                        onClick = { onOpenDua(dua.id) },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("dua_card_${dua.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                ContentTypeBadge(ContentType.DUA, language)
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    if (dua.isDownloadedOffline) {
                                        Icon(
                                            Icons.Default.CloudDone,
                                            contentDescription = "Offline available",
                                            tint = MaterialTheme.colorScheme.primary,
                                            modifier = Modifier.padding(end = 6.dp)
                                        )
                                    }
                                    if (dua.isFavorite) {
                                        Icon(
                                            Icons.Default.Favorite,
                                            contentDescription = "Favorite",
                                            tint = Color(0xFFC62828)
                                        )
                                    }
                                }
                            }
                            Text(
                                text = when (language) {
                                    AppLanguage.BANGLA -> dua.titleBn
                                    AppLanguage.ARABIC -> dua.titleAr
                                    AppLanguage.ENGLISH -> dua.titleEn
                                },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = dua.arabicText.take(140) + if (dua.arabicText.length > 140) "..." else "",
                                style = arabicScriptTextStyle(14f),
                                textAlign = TextAlign.End,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                text = dua.sourceReference,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun DuaDetailScreen(
    dua: DuaEntity?,
    language: AppLanguage,
    fontSizeSp: Float,
    audioState: AudioPlaybackState,
    onChangeFontSize: (Float) -> Unit,
    onBack: () -> Unit,
    onPlayAudio: (DuaEntity) -> Unit,
    onPauseAudio: () -> Unit,
    onRepeatToggle: () -> Unit,
    onStopAudio: () -> Unit,
    onToggleFavorite: (String, Boolean) -> Unit,
    onToggleBookmark: (String, Boolean) -> Unit,
    onToggleOffline: (String, Boolean) -> Unit,
    onRecordHistory: (DuaEntity) -> Unit
) {
    val context = LocalContext.current

    LaunchedEffect(dua?.id) {
        if (dua != null) onRecordHistory(dua)
    }

    val title = when {
        dua == null -> AppStrings.dua(language)
        language == AppLanguage.BANGLA -> dua.titleBn
        language == AppLanguage.ARABIC -> dua.titleAr
        else -> dua.titleEn
    }

    Scaffold(
        topBar = {
            SacredTopBar(
                title = title,
                onBack = onBack,
                fontSizeSp = fontSizeSp,
                onChangeFontSize = onChangeFontSize,
                actions = {
                    if (dua != null) {
                        IconButton(
                            onClick = { onToggleOffline(dua.id, !dua.isDownloadedOffline) },
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Icon(
                                imageVector = if (dua.isDownloadedOffline) Icons.Default.CloudDone else Icons.Default.CloudDownload,
                                contentDescription = "Toggle offline save",
                                tint = if (dua.isDownloadedOffline) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }
            )
        }
    ) { padding ->
        if (dua == null) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding),
                verticalArrangement = Arrangement.Center,
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text("Dua not found.")
            }
            return@Scaffold
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(16.dp)
        ) {
            item {
                Column(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ContentTypeBadge(ContentType.DUA, language)
                        if (dua.isDownloadedOffline) {
                            Text(
                                text = AppStrings.offlineReady(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }

                    AudioPlayerBar(
                        itemId = dua.id,
                        title = title,
                        audioState = audioState,
                        onPlayPause = {
                            if (audioState.activeItemId == dua.id && audioState.isPlaying) {
                                onPauseAudio()
                            } else {
                                onPlayAudio(dua)
                            }
                        },
                        onRepeatToggle = onRepeatToggle,
                        onStop = onStopAudio
                    )

                    TextActionToolbar(
                        isFavorite = dua.isFavorite,
                        isBookmarked = dua.isBookmarked,
                        onToggleFavorite = { onToggleFavorite(dua.id, !dua.isFavorite) },
                        onToggleBookmark = { onToggleBookmark(dua.id, !dua.isBookmarked) },
                        onCopy = {
                            val formatted = buildString {
                                appendLine(title)
                                appendLine()
                                appendLine(dua.arabicText)
                                appendLine()
                                appendLine(dua.banglaPronunciation)
                                appendLine()
                                appendLine(dua.translationBn)
                                appendLine()
                                appendLine(dua.translationEn)
                                appendLine()
                                append("Source: ${dua.sourceReference}")
                            }
                            copyToClipboard(context, title, formatted)
                        },
                        onShare = {
                            val formatted = "${dua.arabicText}\n\n${dua.translationBn}\n\n${dua.translationEn}\n\nSource: ${dua.sourceReference}"
                            shareTextContent(context, title, formatted)
                        },
                        language = language
                    )

                    // Arabic Original Card
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = "العربية",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = dua.arabicText,
                                style = arabicScriptTextStyle(fontSizeSp),
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    // Bangla Pronunciation
                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = AppStrings.banglaPronunciation(language),
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = dua.banglaPronunciation,
                                style = banglaReadingTextStyle(fontSizeSp)
                            )
                        }
                    }

                    // Bangla Translation
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = AppStrings.banglaMeaning(language),
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = dua.translationBn,
                                style = banglaReadingTextStyle(fontSizeSp)
                            )
                        }
                    }

                    // English Translation
                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(
                                text = AppStrings.englishMeaning(language),
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.secondary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = dua.translationEn,
                                style = englishReadingTextStyle(fontSizeSp)
                            )
                        }
                    }

                    SourceReferenceBox(
                        source = dua.sourceReference,
                        language = language
                    )
                }
            }
        }
    }
}
