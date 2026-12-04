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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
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
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.CategoryEntity
import com.example.data.local.ZiyaratEntity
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
fun ZiyaratListScreen(
    language: AppLanguage,
    categories: List<CategoryEntity>,
    ziyarats: List<ZiyaratEntity>,
    onBack: () -> Unit,
    onOpenZiyarat: (String) -> Unit
) {
    var selectedCategory by remember { mutableStateOf("ALL") }
    val zCategories = remember(categories) { categories.filter { it.domain == "ZIYARAT" } }
    val filtered = remember(ziyarats, selectedCategory) {
        if (selectedCategory == "ALL") ziyarats else ziyarats.filter { it.categoryId == selectedCategory }
    }

    Scaffold(
        topBar = { SacredTopBar(title = AppStrings.ziyarat(language), onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Column(modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth()) {
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(140.dp)
                            .clip(RoundedCornerShape(18.dp))
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.img_karbala_ziyarat),
                            contentDescription = "Shrines of Ahl al-Bayt",
                            contentScale = ContentScale.Crop,
                            modifier = Modifier.fillMaxSize()
                        )
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(
                                    Brush.verticalGradient(
                                        listOf(Color.Transparent, Color(0xCC061C15))
                                    )
                                )
                        )
                        Text(
                            text = when (language) {
                                AppLanguage.BANGLA -> "আহলে বাইত (আ.)-এর পবিত্র জিয়ারতসমূহ"
                                AppLanguage.ARABIC -> "زيارات أهل البيت عليهم السلام"
                                AppLanguage.ENGLISH -> "Ziyarat of Ahl al-Bayt (a.s.)"
                            },
                            color = Color.White,
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier
                                .align(Alignment.BottomStart)
                                .padding(14.dp)
                        )
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        item {
                            FilterChip(
                                selected = selectedCategory == "ALL",
                                onClick = { selectedCategory = "ALL" },
                                label = { Text("All (${ziyarats.size})") }
                            )
                        }
                        items(zCategories, key = { it.id }) { cat ->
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
            }

            items(filtered, key = { it.id }) { z ->
                Card(
                    onClick = { onOpenZiyarat(z.id) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth()
                        .testTag("ziyarat_card_${z.id}")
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
                            ContentTypeBadge(ContentType.ZIYARAT, language)
                            Row {
                                if (z.isFavorite) {
                                    Icon(Icons.Default.Favorite, contentDescription = "Favorite", tint = Color(0xFFC62828))
                                }
                                if (z.isBookmarked) {
                                    Icon(Icons.Default.Bookmark, contentDescription = "Bookmarked", tint = MaterialTheme.colorScheme.secondary)
                                }
                            }
                        }
                        Text(
                            text = when (language) {
                                AppLanguage.BANGLA -> z.titleBn
                                AppLanguage.ARABIC -> z.titleAr
                                AppLanguage.ENGLISH -> z.titleEn
                            },
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = when (language) {
                                AppLanguage.BANGLA -> z.personalityBn
                                AppLanguage.ARABIC -> z.personalityAr
                                AppLanguage.ENGLISH -> z.personalityEn
                            },
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = z.arabicText.take(120) + "...",
                            style = arabicScriptTextStyle(14f),
                            textAlign = TextAlign.End,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ZiyaratDetailScreen(
    ziyarat: ZiyaratEntity?,
    language: AppLanguage,
    fontSizeSp: Float,
    audioState: AudioPlaybackState,
    onChangeFontSize: (Float) -> Unit,
    onBack: () -> Unit,
    onPlayAudio: (ZiyaratEntity) -> Unit,
    onPauseAudio: () -> Unit,
    onRepeatToggle: () -> Unit,
    onStopAudio: () -> Unit,
    onToggleFavorite: (String, Boolean) -> Unit,
    onToggleBookmark: (String, Boolean) -> Unit,
    onRecordHistory: (ZiyaratEntity) -> Unit
) {
    val context = LocalContext.current
    LaunchedEffect(ziyarat?.id) {
        if (ziyarat != null) onRecordHistory(ziyarat)
    }

    val title = when {
        ziyarat == null -> AppStrings.ziyarat(language)
        language == AppLanguage.BANGLA -> ziyarat.titleBn
        language == AppLanguage.ARABIC -> ziyarat.titleAr
        else -> ziyarat.titleEn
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
        if (ziyarat == null) {
            Box(Modifier.fillMaxSize().padding(padding), contentAlignment = Alignment.Center) {
                Text("Ziyarat not found.")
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
                    modifier = Modifier.widthIn(max = 720.dp).fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        ContentTypeBadge(ContentType.ZIYARAT, language)
                        Text(
                            text = when (language) {
                                AppLanguage.BANGLA -> ziyarat.personalityBn
                                AppLanguage.ARABIC -> ziyarat.personalityAr
                                AppLanguage.ENGLISH -> ziyarat.personalityEn
                            },
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }

                    AudioPlayerBar(
                        itemId = ziyarat.id,
                        title = title,
                        audioState = audioState,
                        onPlayPause = {
                            if (audioState.activeItemId == ziyarat.id && audioState.isPlaying) {
                                onPauseAudio()
                            } else {
                                onPlayAudio(ziyarat)
                            }
                        },
                        onRepeatToggle = onRepeatToggle,
                        onStop = onStopAudio
                    )

                    TextActionToolbar(
                        isFavorite = ziyarat.isFavorite,
                        isBookmarked = ziyarat.isBookmarked,
                        onToggleFavorite = { onToggleFavorite(ziyarat.id, !ziyarat.isFavorite) },
                        onToggleBookmark = { onToggleBookmark(ziyarat.id, !ziyarat.isBookmarked) },
                        onCopy = {
                            copyToClipboard(
                                context,
                                title,
                                "$title\n\n${ziyarat.arabicText}\n\n${ziyarat.banglaPronunciation}\n\n${ziyarat.translationBn}\n\n${ziyarat.translationEn}\n\nSource: ${ziyarat.sourceReference}"
                            )
                        },
                        onShare = {
                            shareTextContent(
                                context,
                                title,
                                "${ziyarat.arabicText}\n\n${ziyarat.translationBn}\n\n${ziyarat.translationEn}\n\nSource: ${ziyarat.sourceReference}"
                            )
                        },
                        language = language
                    )

                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(18.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text("العربية", style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = ziyarat.arabicText,
                                style = arabicScriptTextStyle(fontSizeSp),
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                        shape = RoundedCornerShape(16.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(AppStrings.banglaPronunciation(language), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(ziyarat.banglaPronunciation, style = banglaReadingTextStyle(fontSizeSp))
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(AppStrings.banglaMeaning(language), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(ziyarat.translationBn, style = banglaReadingTextStyle(fontSizeSp))
                        }
                    }

                    Surface(
                        color = MaterialTheme.colorScheme.surface,
                        shape = RoundedCornerShape(16.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Text(AppStrings.englishMeaning(language), style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.secondary, fontWeight = FontWeight.Bold)
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(ziyarat.translationEn, style = englishReadingTextStyle(fontSizeSp))
                        }
                    }

                    SourceReferenceBox(source = ziyarat.sourceReference, language = language)
                }
            }
        }
    }
}
