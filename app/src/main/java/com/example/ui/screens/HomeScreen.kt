package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AdminPanelSettings
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.local.AnnouncementEntity
import com.example.data.local.DuaEntity
import com.example.data.local.HadithEntity
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.ContentType
import com.example.model.HadithGrading
import com.example.tools.HijriDate
import com.example.tools.ShiaPrayerTimes
import com.example.ui.components.ContentTypeBadge
import com.example.ui.components.HadithGradingBadge
import com.example.ui.components.LanguageSelectorPills
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.SacredEmerald
import com.example.ui.theme.TurquoiseAccent
import com.example.ui.theme.arabicScriptTextStyle
import java.util.Calendar

data class HomeTileSpec(
    val route: String,
    val title: String,
    val subtitle: String,
    val icon: ImageVector,
    val accentColor: Color,
    val testTag: String
)

@Composable
fun HomeScreen(
    language: AppLanguage,
    hijriDate: HijriDate,
    prayerTimes: ShiaPrayerTimes,
    duas: List<DuaEntity>,
    hadiths: List<HadithEntity>,
    announcements: List<AnnouncementEntity>,
    lastQuranSurah: Int,
    lastQuranAyah: Int,
    onSelectLanguage: (AppLanguage) -> Unit,
    onNavigate: (String) -> Unit
) {
    val dayIndex = Calendar.getInstance().get(Calendar.DAY_OF_YEAR)
    val dailyDua = if (duas.isNotEmpty()) duas[dayIndex % duas.size] else null
    val dailyHadith = if (hadiths.isNotEmpty()) hadiths[dayIndex % hadiths.size] else null

    val tiles = listOf(
        HomeTileSpec("dua_list", AppStrings.dua(language), "Kumayl, Tawassul, Nudba...", Icons.Default.VolunteerActivism, SacredEmerald, "home_tile_dua"),
        HomeTileSpec("ziyarat_list", AppStrings.ziyarat(language), "Ashura, Warith, Aal-e-Yasin...", Icons.Default.Mosque, AntiqueGold, "home_tile_ziyarat"),
        HomeTileSpec("hadith_hub", AppStrings.hadith(language), "14 Ma'sumin & Grading", Icons.Default.FormatQuote, TurquoiseAccent, "home_tile_hadith"),
        HomeTileSpec("ahkam", AppStrings.ahkam(language), "18 Fiqh Sections + Marja", Icons.Default.Gavel, SacredEmerald, "home_tile_ahkam"),
        HomeTileSpec("quran_hub", AppStrings.quran(language), "114 Surahs • 30 Juz • Audio", Icons.Default.MenuBook, AntiqueGold, "home_tile_quran"),
        HomeTileSpec("books_list", AppStrings.books(language), "Nahj, Sahifa, Al-Kafi...", Icons.Default.AutoStories, TurquoiseAccent, "home_tile_books"),
        HomeTileSpec("prayer_times", AppStrings.prayerTimes(language), "Fajr ${prayerTimes.fajr}", Icons.Default.Schedule, SacredEmerald, "home_tile_prayer"),
        HomeTileSpec("qibla", AppStrings.qibla(language), "${prayerTimes.qiblaBearingDegrees.toInt()}° Compass", Icons.Default.Explore, TurquoiseAccent, "home_tile_qibla"),
        HomeTileSpec("tasbih", AppStrings.tasbih(language), "Tasbih-e-Fatima (s.a.)", Icons.Default.RadioButtonChecked, AntiqueGold, "home_tile_tasbih"),
        HomeTileSpec("calendar", AppStrings.calendar(language), "${hijriDate.day} ${hijriDate.monthNameEn}", Icons.Default.CalendarMonth, SacredEmerald, "home_tile_calendar")
    )

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentPadding = PaddingValues(bottom = 24.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Hero Banner Header
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(255.dp)
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_shrine),
                    contentDescription = "Shia Islamic Library Banner",
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .background(
                            Brush.verticalGradient(
                                colors = listOf(
                                    Color(0xBB07251D),
                                    Color(0x99092C22),
                                    Color(0xEE061C15)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(horizontal = 18.dp, vertical = 16.dp),
                    verticalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = AppStrings.subtitleBasmala(language),
                                style = MaterialTheme.typography.labelLarge,
                                color = Color(0xFFEBD089)
                            )
                            Text(
                                text = AppStrings.appTitle(language),
                                style = MaterialTheme.typography.headlineMedium,
                                color = Color.White,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Row {
                            IconButton(
                                onClick = { onNavigate("search") },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("home_search_btn")
                            ) {
                                Icon(Icons.Default.Search, contentDescription = "Global Search", tint = Color.White)
                            }
                            IconButton(
                                onClick = { onNavigate("saved") },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("home_saved_btn")
                            ) {
                                Icon(Icons.Default.Bookmark, contentDescription = "Saved", tint = Color.White)
                            }
                            IconButton(
                                onClick = { onNavigate("admin") },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("home_admin_btn")
                            ) {
                                Icon(Icons.Default.AdminPanelSettings, contentDescription = "Admin Panel", tint = Color(0xFFEBD089))
                            }
                        }
                    }

                    // Hijri & Jafari Prayer strip
                    Surface(
                        color = Color(0x66000000),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, Color(0x44E3BE64)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 14.dp, vertical = 10.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                val hijriLabel = when (language) {
                                    AppLanguage.BANGLA -> "${hijriDate.day} ${hijriDate.monthNameBn}, ${hijriDate.year} হি."
                                    AppLanguage.ARABIC -> "${hijriDate.day} ${hijriDate.monthNameAr} ${hijriDate.year} هـ"
                                    AppLanguage.ENGLISH -> "${hijriDate.day} ${hijriDate.monthNameEn} ${hijriDate.year} AH"
                                }
                                Text(
                                    text = hijriLabel,
                                    color = Color(0xFFF6E7C1),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${prayerTimes.locationLabel} • Maghrib ${prayerTimes.maghrib}",
                                    color = Color.White.copy(alpha = 0.85f),
                                    style = MaterialTheme.typography.labelSmall,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                            IconButton(
                                onClick = { onNavigate("settings") },
                                modifier = Modifier
                                    .minimumInteractiveComponentSize()
                                    .testTag("home_settings_btn")
                            ) {
                                Icon(Icons.Default.Settings, contentDescription = "Settings", tint = Color.White)
                            }
                        }
                    }

                    LanguageSelectorPills(
                        current = language,
                        onSelect = onSelectLanguage
                    )
                }
            }
        }

        // Main content container (adaptive max width for tablets)
        item {
            Column(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 14.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                // Global Search Bar Shortcut
                Surface(
                    onClick = { onNavigate("search") },
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    tonalElevation = 2.dp,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_search_bar")
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            Icons.Default.Search,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.primary
                        )
                        Spacer(modifier = Modifier.width(12.dp))
                        Text(
                            text = AppStrings.searchPlaceholder(language),
                            color = MaterialTheme.colorScheme.onSurfaceVariant,
                            style = MaterialTheme.typography.bodyMedium,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }

                // Pinned Announcement
                val pinned = announcements.firstOrNull()
                if (pinned != null) {
                    Surface(
                        color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.65f),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.secondary.copy(alpha = 0.35f)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Row(
                            modifier = Modifier.padding(12.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                Icons.Default.Campaign,
                                contentDescription = "Announcement",
                                tint = MaterialTheme.colorScheme.secondary,
                                modifier = Modifier.padding(top = 2.dp)
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = when (language) {
                                        AppLanguage.BANGLA -> pinned.titleBn
                                        AppLanguage.ARABIC -> pinned.titleAr
                                        AppLanguage.ENGLISH -> pinned.titleEn
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = when (language) {
                                        AppLanguage.BANGLA -> pinned.bodyBn
                                        AppLanguage.ARABIC -> pinned.bodyAr
                                        AppLanguage.ENGLISH -> pinned.bodyEn
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }

                // Continue Reading Quran Quick Card
                Surface(
                    onClick = { onNavigate("quran_reader/$lastQuranSurah") },
                    shape = RoundedCornerShape(16.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("home_continue_quran")
                ) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically, modifier = Modifier.weight(1f)) {
                            Box(
                                modifier = Modifier
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(Icons.Default.MenuBook, contentDescription = null, tint = MaterialTheme.colorScheme.onPrimary)
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(
                                    text = AppStrings.continueReading(language),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = "${AppStrings.quran(language)} • Surah $lastQuranSurah, Ayah $lastQuranAyah",
                                    style = MaterialTheme.typography.bodyMedium
                                )
                            }
                        }
                        Icon(Icons.Default.AccountBalance, contentDescription = null, tint = MaterialTheme.colorScheme.primary.copy(alpha = 0.5f))
                    }
                }

                // Responsive 10-Tile Main Sections Grid
                BoxWithConstraints(modifier = Modifier.fillMaxWidth()) {
                    val columns = if (maxWidth >= 560.dp) 3 else 2
                    val rows = tiles.chunked(columns)
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        rows.forEach { rowItems ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                rowItems.forEach { tile ->
                                    Card(
                                        onClick = { onNavigate(tile.route) },
                                        shape = RoundedCornerShape(18.dp),
                                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.7f)),
                                        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
                                        modifier = Modifier
                                            .weight(1f)
                                            .testTag(tile.testTag)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(14.dp),
                                            verticalArrangement = Arrangement.spacedBy(8.dp)
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(42.dp)
                                                    .clip(RoundedCornerShape(12.dp))
                                                    .background(tile.accentColor.copy(alpha = 0.14f)),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Icon(
                                                    imageVector = tile.icon,
                                                    contentDescription = tile.title,
                                                    tint = tile.accentColor,
                                                    modifier = Modifier.size(22.dp)
                                                )
                                            }
                                            Text(
                                                text = tile.title,
                                                style = MaterialTheme.typography.titleMedium,
                                                fontWeight = FontWeight.Bold,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Text(
                                                text = tile.subtitle,
                                                style = MaterialTheme.typography.labelSmall,
                                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                                maxLines = 1,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                                if (rowItems.size < columns) {
                                    repeat(columns - rowItems.size) {
                                        Spacer(modifier = Modifier.weight(1f))
                                    }
                                }
                            }
                        }
                    }
                }

                // Daily Hadith Card
                if (dailyHadith != null) {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigate("hadith_list/${dailyHadith.imamId}") }
                            .testTag("home_daily_hadith")
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = AppStrings.dailyHadith(language),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.primary
                                )
                                ContentTypeBadge(ContentType.HADITH, language)
                            }
                            HadithGradingBadge(HadithGrading.fromKey(dailyHadith.grading), language)
                            Text(
                                text = dailyHadith.arabicText,
                                style = arabicScriptTextStyle(16f),
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                text = when (language) {
                                    AppLanguage.BANGLA -> dailyHadith.translationBn
                                    AppLanguage.ARABIC -> dailyHadith.narratorAr
                                    AppLanguage.ENGLISH -> dailyHadith.translationEn
                                },
                                style = MaterialTheme.typography.bodyMedium
                            )
                            Text(
                                text = "${dailyHadith.sourceBook} • ${dailyHadith.hadithNumber}",
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                }

                // Daily Dua Card
                if (dailyDua != null) {
                    Card(
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable { onNavigate("dua_detail/${dailyDua.id}") }
                            .testTag("home_daily_dua")
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = AppStrings.dailyDua(language),
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold,
                                    color = MaterialTheme.colorScheme.secondary
                                )
                                ContentTypeBadge(ContentType.DUA, language)
                            }
                            Text(
                                text = when (language) {
                                    AppLanguage.BANGLA -> dailyDua.titleBn
                                    AppLanguage.ARABIC -> dailyDua.titleAr
                                    AppLanguage.ENGLISH -> dailyDua.titleEn
                                },
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.SemiBold
                            )
                            Text(
                                text = dailyDua.arabicText.take(220) + if (dailyDua.arabicText.length > 220) "..." else "",
                                style = arabicScriptTextStyle(15f),
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth()
                            )
                            Text(
                                text = when (language) {
                                    AppLanguage.BANGLA -> dailyDua.translationBn
                                    AppLanguage.ARABIC -> dailyDua.sourceReference
                                    AppLanguage.ENGLISH -> dailyDua.translationEn
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                maxLines = 3,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }
        }
    }
}
