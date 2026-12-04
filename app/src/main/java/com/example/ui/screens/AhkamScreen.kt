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
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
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
import com.example.data.local.AhkamEntity
import com.example.data.local.CategoryEntity
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.ContentType
import com.example.model.RecognizedMarjas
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
fun AhkamScreen(
    language: AppLanguage,
    fontSizeSp: Float,
    selectedMarjaId: String,
    categories: List<CategoryEntity>,
    rulings: List<AhkamEntity>,
    onSelectMarja: (String) -> Unit,
    onChangeFontSize: (Float) -> Unit,
    onBack: () -> Unit,
    onToggleFavorite: (String, Boolean) -> Unit,
    onToggleBookmark: (String, Boolean) -> Unit
) {
    val context = LocalContext.current
    var selectedSection by remember { mutableStateOf("ALL") }
    var marjaMenuExpanded by remember { mutableStateOf(false) }

    val ahkamSections = remember(categories) { categories.filter { it.domain == "AHKAM" } }
    val selectedMarja = RecognizedMarjas.findById(selectedMarjaId)

    val filteredRulings = remember(rulings, selectedSection, selectedMarjaId) {
        val bySection = if (selectedSection == "ALL") rulings else rulings.filter { it.sectionId == selectedSection }
        val marjaSpecific = bySection.filter { it.marjaId == selectedMarjaId }
        // Show selected Marja rulings first, followed by other Marja rulings clearly attributed to their respective Marja
        val others = bySection.filter { it.marjaId != selectedMarjaId }
        marjaSpecific + others
    }

    Scaffold(
        topBar = {
            SacredTopBar(
                title = AppStrings.ahkam(language),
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
            Column(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                // Mujtahid / Marja Selector Card
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.65f),
                    shape = RoundedCornerShape(16.dp),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AccountBalance, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.padding(4.dp))
                            Text(
                                text = AppStrings.selectMarja(language),
                                style = MaterialTheme.typography.labelLarge,
                                color = MaterialTheme.colorScheme.primary,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        OutlinedButton(
                            onClick = { marjaMenuExpanded = true },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("marja_selector_btn")
                        ) {
                            Text(
                                text = selectedMarja.name(language),
                                maxLines = 1,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                        DropdownMenu(
                            expanded = marjaMenuExpanded,
                            onDismissRequest = { marjaMenuExpanded = false }
                        ) {
                            RecognizedMarjas.all.forEach { marja ->
                                DropdownMenuItem(
                                    text = {
                                        Column {
                                            Text(marja.name(language), fontWeight = FontWeight.Bold)
                                            Text(
                                                "${marja.title(language)} • ${marja.primaryBook}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant
                                            )
                                        }
                                    },
                                    onClick = {
                                        onSelectMarja(marja.id)
                                        marjaMenuExpanded = false
                                    }
                                )
                            }
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "${selectedMarja.title(language)} • ${selectedMarja.primaryBook}",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // 18 Ahkam Section Filter Chips
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        FilterChip(
                            selected = selectedSection == "ALL",
                            onClick = { selectedSection = "ALL" },
                            label = { Text("All (${rulings.size})") }
                        )
                    }
                    items(ahkamSections, key = { it.id }) { sec ->
                        FilterChip(
                            selected = selectedSection == sec.id,
                            onClick = { selectedSection = sec.id },
                            label = {
                                Text(
                                    when (language) {
                                        AppLanguage.BANGLA -> sec.titleBn
                                        AppLanguage.ARABIC -> sec.titleAr
                                        AppLanguage.ENGLISH -> sec.titleEn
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
                items(filteredRulings, key = { it.id }) { ruling ->
                    val rulingMarja = RecognizedMarjas.findById(ruling.marjaId)
                    val cType = if (ruling.contentType == "SCHOLARLY_OPINION") {
                        ContentType.SCHOLARLY_OPINION
                    } else {
                        ContentType.FIQH_RULING
                    }
                    val title = when (language) {
                        AppLanguage.BANGLA -> ruling.titleBn
                        AppLanguage.ARABIC -> ruling.titleAr
                        AppLanguage.ENGLISH -> ruling.titleEn
                    }

                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(
                            1.dp,
                            if (ruling.marjaId == selectedMarjaId) MaterialTheme.colorScheme.primary.copy(alpha = 0.45f)
                            else MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("ahkam_card_${ruling.id}")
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
                                ContentTypeBadge(cType, language)
                                Surface(
                                    color = MaterialTheme.colorScheme.secondaryContainer,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = rulingMarja.name(language),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                            }

                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )

                            Text(
                                text = ruling.rulingBn,
                                style = banglaReadingTextStyle(fontSizeSp)
                            )

                            Text(
                                text = ruling.rulingAr,
                                style = arabicScriptTextStyle(fontSizeSp - 2f),
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth()
                            )

                            Text(
                                text = ruling.rulingEn,
                                style = englishReadingTextStyle(fontSizeSp),
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )

                            SourceReferenceBox(
                                source = ruling.sourceReference,
                                language = language,
                                extraNote = "${rulingMarja.name(language)} (${rulingMarja.primaryBook})"
                            )

                            TextActionToolbar(
                                isFavorite = ruling.isFavorite,
                                isBookmarked = ruling.isBookmarked,
                                onToggleFavorite = { onToggleFavorite(ruling.id, !ruling.isFavorite) },
                                onToggleBookmark = { onToggleBookmark(ruling.id, !ruling.isBookmarked) },
                                onCopy = {
                                    copyToClipboard(
                                        context,
                                        title,
                                        "$title\nMarja: ${rulingMarja.name(language)}\n\n${ruling.rulingBn}\n\n${ruling.rulingEn}\n\nSource: ${ruling.sourceReference}"
                                    )
                                },
                                onShare = {
                                    shareTextContent(
                                        context,
                                        title,
                                        "$title (${rulingMarja.name(language)})\n\n${ruling.rulingBn}\n\n${ruling.rulingEn}\n\nSource: ${ruling.sourceReference}"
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
