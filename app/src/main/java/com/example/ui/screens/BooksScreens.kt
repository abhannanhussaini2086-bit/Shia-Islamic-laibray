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
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.data.local.BookChapterEntity
import com.example.data.local.BookEntity
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.ThemeMode
import com.example.ui.components.SacredTopBar
import com.example.ui.components.SourceReferenceBox
import com.example.ui.components.TextActionToolbar
import com.example.ui.components.copyToClipboard
import com.example.ui.components.shareTextContent
import com.example.ui.theme.arabicScriptTextStyle
import com.example.ui.theme.banglaReadingTextStyle
import com.example.ui.theme.englishReadingTextStyle

@Composable
fun BooksListScreen(
    language: AppLanguage,
    books: List<BookEntity>,
    onBack: () -> Unit,
    onOpenBook: (String) -> Unit,
    onToggleOffline: (String, Boolean) -> Unit
) {
    var search by remember { mutableStateOf("") }
    val filtered = remember(books, search) {
        val q = search.trim()
        if (q.isEmpty()) books else books.filter {
            it.titleBn.contains(q, true) || it.titleAr.contains(q, true) || it.titleEn.contains(q, true) ||
                it.authorEn.contains(q, true) || it.authorBn.contains(q, true)
        }
    }

    Scaffold(
        topBar = { SacredTopBar(title = AppStrings.books(language), onBack = onBack) }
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
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.6f),
                    shape = RoundedCornerShape(12.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = when (language) {
                            AppLanguage.BANGLA -> "এই ডিজিটাল লাইব্রেরিতে শুধুমাত্র পাবলিক-ডোমেইন ও অনুমোদিত ধ্রুপদী শিয়া ইসলামিক গ্রন্থসমূহ সংরক্ষিত রয়েছে।"
                            AppLanguage.ARABIC -> "تحتوي هذه المكتبة الرقمية على الكتب الشيعية الكلاسيكية المتاحة في النطاق العام أو المرخصة رسمياً فقط."
                            AppLanguage.ENGLISH -> "This digital library hosts public-domain classical Shia works and properly authorized editions only."
                        },
                        style = MaterialTheme.typography.labelSmall,
                        modifier = Modifier.padding(10.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                OutlinedTextField(
                    value = search,
                    onValueChange = { search = it },
                    placeholder = { Text(AppStrings.search(language)) },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
            }

            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(filtered, key = { it.id }) { book ->
                    val title = when (language) {
                        AppLanguage.BANGLA -> book.titleBn
                        AppLanguage.ARABIC -> book.titleAr
                        AppLanguage.ENGLISH -> book.titleEn
                    }
                    val author = when (language) {
                        AppLanguage.BANGLA -> book.authorBn
                        AppLanguage.ARABIC -> book.authorAr
                        AppLanguage.ENGLISH -> book.authorEn
                    }
                    val desc = when (language) {
                        AppLanguage.BANGLA -> book.descriptionBn
                        AppLanguage.ARABIC -> book.descriptionAr
                        AppLanguage.ENGLISH -> book.descriptionEn
                    }

                    Card(
                        onClick = { onOpenBook(book.id) },
                        shape = RoundedCornerShape(18.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
                        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("book_card_${book.id}")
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
                                Surface(
                                    color = MaterialTheme.colorScheme.primaryContainer,
                                    shape = RoundedCornerShape(50)
                                ) {
                                    Text(
                                        text = book.licenseInfo,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                IconButton(
                                    onClick = { onToggleOffline(book.id, !book.isDownloadedOffline) },
                                    modifier = Modifier.minimumInteractiveComponentSize()
                                ) {
                                    Icon(
                                        imageVector = if (book.isDownloadedOffline) Icons.Default.CloudDone else Icons.Default.CloudDownload,
                                        contentDescription = "Offline status",
                                        tint = if (book.isDownloadedOffline) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.AutoStories, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                                Spacer(modifier = Modifier.padding(4.dp))
                                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                            }
                            Text(author, style = MaterialTheme.typography.labelLarge, color = MaterialTheme.colorScheme.primary)
                            Text(desc, style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)

                            if (book.lastReadChapterOrder > 0) {
                                Button(onClick = { onOpenBook(book.id) }) {
                                    Text("${AppStrings.continueReading(language)} (Ch. ${book.lastReadChapterOrder})")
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
fun BookReaderScreen(
    book: BookEntity?,
    chapters: List<BookChapterEntity>,
    language: AppLanguage,
    fontSizeSp: Float,
    themeMode: ThemeMode,
    onChangeFontSize: (Float) -> Unit,
    onToggleDarkMode: (ThemeMode) -> Unit,
    onBack: () -> Unit,
    onUpdateLastRead: (String, Int) -> Unit,
    onToggleChapterBookmark: (String, Boolean) -> Unit,
    onToggleChapterFavorite: (String, Boolean) -> Unit,
    onRecordHistory: (BookEntity) -> Unit
) {
    val context = LocalContext.current
    var searchInBook by remember { mutableStateOf("") }
    var selectedChapterOrder by remember(book?.id) {
        mutableStateOf(book?.lastReadChapterOrder?.takeIf { it > 0 } ?: 1)
    }

    LaunchedEffect(book?.id) {
        if (book != null) onRecordHistory(book)
    }

    val filteredChapters = remember(chapters, searchInBook) {
        val q = searchInBook.trim()
        if (q.isEmpty()) chapters else chapters.filter {
            it.titleBn.contains(q, true) || it.titleAr.contains(q, true) || it.titleEn.contains(q, true) ||
                it.contentAr.contains(q, true) || it.contentBn.contains(q, true) || it.contentEn.contains(q, true)
        }
    }

    val activeChapter = filteredChapters.firstOrNull { it.chapterOrder == selectedChapterOrder }
        ?: filteredChapters.firstOrNull()

    LaunchedEffect(activeChapter?.id) {
        if (book != null && activeChapter != null) {
            onUpdateLastRead(book.id, activeChapter.chapterOrder)
        }
    }

    val title = when {
        book == null -> AppStrings.books(language)
        language == AppLanguage.BANGLA -> book.titleBn
        language == AppLanguage.ARABIC -> book.titleAr
        else -> book.titleEn
    }

    Scaffold(
        topBar = {
            SacredTopBar(
                title = title,
                onBack = onBack,
                fontSizeSp = fontSizeSp,
                onChangeFontSize = onChangeFontSize,
                actions = {
                    val nextMode = if (themeMode == ThemeMode.DARK) ThemeMode.LIGHT else ThemeMode.DARK
                    IconButton(
                        onClick = { onToggleDarkMode(nextMode) },
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Icon(
                            imageVector = if (themeMode == ThemeMode.DARK) Icons.Default.LightMode else Icons.Default.DarkMode,
                            contentDescription = "Toggle reader dark mode"
                        )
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
            Column(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                OutlinedTextField(
                    value = searchInBook,
                    onValueChange = { searchInBook = it },
                    placeholder = { Text("Search inside book...") },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                    singleLine = true,
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    items(filteredChapters, key = { it.id }) { ch ->
                        FilterChip(
                            selected = activeChapter?.id == ch.id,
                            onClick = { selectedChapterOrder = ch.chapterOrder },
                            label = {
                                Text(
                                    when (language) {
                                        AppLanguage.BANGLA -> ch.titleBn
                                        AppLanguage.ARABIC -> ch.titleAr
                                        AppLanguage.ENGLISH -> ch.titleEn
                                    }
                                )
                            }
                        )
                    }
                }
            }

            if (activeChapter == null) {
                Column(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.Center,
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text("No matching chapters found.")
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        val chTitle = when (language) {
                            AppLanguage.BANGLA -> activeChapter.titleBn
                            AppLanguage.ARABIC -> activeChapter.titleAr
                            AppLanguage.ENGLISH -> activeChapter.titleEn
                        }
                        Text(
                            text = chTitle,
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        TextActionToolbar(
                            isFavorite = activeChapter.isFavorite,
                            isBookmarked = activeChapter.isBookmarked,
                            onToggleFavorite = { onToggleChapterFavorite(activeChapter.id, !activeChapter.isFavorite) },
                            onToggleBookmark = { onToggleChapterBookmark(activeChapter.id, !activeChapter.isBookmarked) },
                            onCopy = {
                                copyToClipboard(
                                    context,
                                    chTitle,
                                    "$title — $chTitle\n\n${activeChapter.contentAr}\n\n${activeChapter.contentBn}\n\n${activeChapter.contentEn}\n\nSource: ${activeChapter.sourceNote}"
                                )
                            },
                            onShare = {
                                shareTextContent(
                                    context,
                                    "$title — $chTitle",
                                    "${activeChapter.contentAr}\n\n${activeChapter.contentBn}\n\n${activeChapter.contentEn}\n\nSource: ${activeChapter.sourceNote}"
                                )
                            },
                            language = language
                        )

                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = activeChapter.contentAr,
                                style = arabicScriptTextStyle(fontSizeSp),
                                textAlign = TextAlign.End,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(16.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = activeChapter.contentBn,
                                style = banglaReadingTextStyle(fontSizeSp),
                                modifier = Modifier.padding(16.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.surface,
                            shape = RoundedCornerShape(16.dp),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Text(
                                text = activeChapter.contentEn,
                                style = englishReadingTextStyle(fontSizeSp),
                                modifier = Modifier.padding(16.dp)
                            )
                        }

                        Spacer(modifier = Modifier.height(10.dp))
                        SourceReferenceBox(
                            source = activeChapter.sourceNote,
                            language = language,
                            extraNote = book?.licenseInfo
                        )
                    }
                }
            }
        }
    }
}
