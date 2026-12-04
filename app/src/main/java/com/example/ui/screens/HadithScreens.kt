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
import androidx.compose.material.icons.filled.ChevronRight
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.local.HadithEntity
import com.example.data.seed.HadithSeedData
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.ContentType
import com.example.model.HadithGrading
import com.example.ui.components.ContentTypeBadge
import com.example.ui.components.HadithGradingBadge
import com.example.ui.components.SacredTopBar
import com.example.ui.components.SourceReferenceBox
import com.example.ui.components.TextActionToolbar
import com.example.ui.components.copyToClipboard
import com.example.ui.components.shareTextContent
import com.example.ui.theme.arabicScriptTextStyle
import com.example.ui.theme.banglaReadingTextStyle
import com.example.ui.theme.englishReadingTextStyle

@Composable
fun HadithHubScreen(
    language: AppLanguage,
    hadiths: List<HadithEntity>,
    onBack: () -> Unit,
    onOpenImam: (Int) -> Unit
) {
    Scaffold(
        topBar = { SacredTopBar(title = AppStrings.hadith(language), onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth()
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.BANGLA -> "প্রতিটি হাদিসের সাথে মূল উৎস গ্রন্থ, অধ্যায়/হাদিস নম্বর এবং আলেমদের সনদ-যাচাই (সহিহ, হাসান, মতভেদপূর্ণ, দুর্বল বা সনদবিহীন) স্পষ্টভাবে উল্লেখ করা হয়েছে।"
                            AppLanguage.ARABIC -> "كل حديث مرفق بمصدره ورقمه ودرجة اعتباره (صحيح، موثق، مختلف فيه، ضعيف، مرسل)."
                            AppLanguage.ENGLISH -> "Every narration shows its source book, chapter/hadith number, and scholarly grading (Authentic, Reliable, Disputed, Weak, or Unattributed)."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        modifier = Modifier.padding(14.dp)
                    )
                }
            }

            item {
                Card(
                    onClick = { onOpenImam(0) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.secondaryContainer),
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth()
                        .testTag("hadith_all_card")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = when (language) {
                                    AppLanguage.BANGLA -> "সকল হাদিস একত্রে দেখুন"
                                    AppLanguage.ARABIC -> "عرض جميع الأحاديث"
                                    AppLanguage.ENGLISH -> "View All Narrations"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${hadiths.size} verified narrations across 14 Infallibles",
                                style = MaterialTheme.typography.labelSmall
                            )
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null)
                    }
                }
            }

            items(HadithSeedData.imamCategories, key = { it.id }) { imam ->
                val count = hadiths.count { it.imamId == imam.id }
                Card(
                    onClick = { onOpenImam(imam.id) },
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth()
                        .testTag("hadith_imam_${imam.id}")
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = when (language) {
                                    AppLanguage.BANGLA -> imam.nameBn
                                    AppLanguage.ARABIC -> imam.nameAr
                                    AppLanguage.ENGLISH -> imam.nameEn
                                },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${imam.subtitleEn} • $count",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                        Icon(Icons.Default.ChevronRight, contentDescription = null)
                    }
                }
            }
        }
    }
}

@Composable
fun HadithListScreen(
    imamId: Int,
    language: AppLanguage,
    fontSizeSp: Float,
    hadiths: List<HadithEntity>,
    onChangeFontSize: (Float) -> Unit,
    onBack: () -> Unit,
    onToggleFavorite: (String, Boolean) -> Unit,
    onToggleBookmark: (String, Boolean) -> Unit,
    onRecordHistory: (HadithEntity) -> Unit
) {
    val context = LocalContext.current
    var selectedGrading by remember { mutableStateOf<String>("ALL") }

    val imamMeta = remember(imamId) { HadithSeedData.imamCategories.firstOrNull { it.id == imamId } }
    val headerTitle = when {
        imamMeta == null -> AppStrings.hadith(language)
        language == AppLanguage.BANGLA -> imamMeta.nameBn
        language == AppLanguage.ARABIC -> imamMeta.nameAr
        else -> imamMeta.nameEn
    }

    val filtered = remember(hadiths, imamId, selectedGrading) {
        hadiths.filter { h ->
            val imamOk = imamId == 0 || h.imamId == imamId
            val gradeOk = selectedGrading == "ALL" || h.grading == selectedGrading
            imamOk && gradeOk
        }
    }

    Scaffold(
        topBar = {
            SacredTopBar(
                title = headerTitle,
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
            LazyRow(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FilterChip(
                        selected = selectedGrading == "ALL",
                        onClick = { selectedGrading = "ALL" },
                        label = { Text("All") }
                    )
                }
                items(HadithGrading.entries) { grade ->
                    FilterChip(
                        selected = selectedGrading == grade.key,
                        onClick = { selectedGrading = grade.key },
                        label = { Text(grade.label(language)) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(filtered, key = { it.id }) { hadith ->
                    val grading = HadithGrading.fromKey(hadith.grading)
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("hadith_item_${hadith.id}")
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                ContentTypeBadge(ContentType.HADITH, language)
                                HadithGradingBadge(grading, language)
                            }

                            Text(
                                text = when (language) {
                                    AppLanguage.BANGLA -> hadith.narratorBn
                                    AppLanguage.ARABIC -> hadith.narratorAr
                                    AppLanguage.ENGLISH -> hadith.narratorEn
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = hadith.arabicText,
                                style = arabicScriptTextStyle(fontSizeSp),
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth()
                            )

                            Text(
                                text = hadith.translationBn,
                                style = banglaReadingTextStyle(fontSizeSp)
                            )

                            Text(
                                text = hadith.translationEn,
                                style = englishReadingTextStyle(fontSizeSp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            val refSummary = buildString {
                                append(hadith.sourceBook)
                                if (hadith.chapterRef.isNotBlank()) append(" • ${hadith.chapterRef}")
                                if (hadith.hadithNumber.isNotBlank()) append(" • #${hadith.hadithNumber}")
                            }
                            val gradingNote = when (language) {
                                AppLanguage.BANGLA -> hadith.gradingNoteBn
                                AppLanguage.ARABIC -> hadith.gradingNoteAr
                                AppLanguage.ENGLISH -> hadith.gradingNoteEn
                            }

                            SourceReferenceBox(
                                source = refSummary,
                                language = language,
                                extraNote = gradingNote
                            )

                            TextActionToolbar(
                                isFavorite = hadith.isFavorite,
                                isBookmarked = hadith.isBookmarked,
                                onToggleFavorite = {
                                    onRecordHistory(hadith)
                                    onToggleFavorite(hadith.id, !hadith.isFavorite)
                                },
                                onToggleBookmark = {
                                    onRecordHistory(hadith)
                                    onToggleBookmark(hadith.id, !hadith.isBookmarked)
                                },
                                onCopy = {
                                    onRecordHistory(hadith)
                                    copyToClipboard(
                                        context,
                                        hadith.narratorEn,
                                        "${hadith.narratorEn}\n${hadith.arabicText}\n\n${hadith.translationBn}\n\n${hadith.translationEn}\n\nSource: $refSummary\nGrading: ${grading.label(language)}"
                                    )
                                },
                                onShare = {
                                    onRecordHistory(hadith)
                                    shareTextContent(
                                        context,
                                        hadith.narratorEn,
                                        "${hadith.arabicText}\n\n${hadith.translationBn}\n\n${hadith.translationEn}\n\nSource: $refSummary"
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
