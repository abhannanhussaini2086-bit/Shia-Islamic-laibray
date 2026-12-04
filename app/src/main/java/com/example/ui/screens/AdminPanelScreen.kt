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
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.example.data.local.AdminUserRecordEntity
import com.example.data.local.AnnouncementEntity
import com.example.data.local.BookChapterEntity
import com.example.data.local.BookEntity
import com.example.data.local.CategoryEntity
import com.example.data.local.DuaEntity
import com.example.data.local.HadithEntity
import com.example.data.local.ZiyaratEntity
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.HadithGrading
import com.example.ui.components.SacredTopBar
import com.example.ui.components.copyToClipboard
import com.example.ui.components.shareTextContent
import java.util.UUID

@Composable
fun AdminPanelScreen(
    language: AppLanguage,
    isAuthenticated: Boolean,
    statusMessage: String?,
    exportedBackupJson: String?,
    duas: List<DuaEntity>,
    ziyarats: List<ZiyaratEntity>,
    hadiths: List<HadithEntity>,
    books: List<BookEntity>,
    categories: List<CategoryEntity>,
    announcements: List<AnnouncementEntity>,
    adminUsers: List<AdminUserRecordEntity>,
    onVerifyPasscode: (String) -> Boolean,
    onLockAdmin: () -> Unit,
    onChangePasscode: (String) -> Unit,
    onUpsertDua: (DuaEntity) -> Unit,
    onDeleteDua: (String) -> Unit,
    onUpsertZiyarat: (ZiyaratEntity) -> Unit,
    onDeleteZiyarat: (String) -> Unit,
    onUpsertHadith: (HadithEntity) -> Unit,
    onDeleteHadith: (String) -> Unit,
    onUpsertBook: (BookEntity, BookChapterEntity?) -> Unit,
    onDeleteBook: (String) -> Unit,
    onUpsertCategory: (CategoryEntity) -> Unit,
    onDeleteCategory: (String) -> Unit,
    onUpsertAnnouncement: (AnnouncementEntity) -> Unit,
    onDeleteAnnouncement: (String) -> Unit,
    onUpsertAdminUser: (AdminUserRecordEntity) -> Unit,
    onDeleteAdminUser: (String) -> Unit,
    onExportBackup: () -> Unit,
    onImportBackup: (String) -> Unit,
    onSyncRemotePack: (String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var pinInput by remember { mutableStateOf("") }
    var selectedTab by remember { mutableIntStateOf(0) }
    var editingDua by remember { mutableStateOf<DuaEntity?>(null) }
    var editingZiyarat by remember { mutableStateOf<ZiyaratEntity?>(null) }
    var editingHadith by remember { mutableStateOf<HadithEntity?>(null) }
    val tabs = listOf("Dua", "Ziyarat", "Hadith", "Books", "Categories & News", "Users & Backup")

    Scaffold(
        topBar = {
            SacredTopBar(
                title = AppStrings.adminPanel(language),
                onBack = onBack,
                actions = {
                    if (isAuthenticated) {
                        IconButton(
                            onClick = onLockAdmin,
                            modifier = Modifier.minimumInteractiveComponentSize()
                        ) {
                            Icon(Icons.Default.Lock, contentDescription = "Lock Admin")
                        }
                    }
                }
            )
        }
    ) { padding ->
        if (!isAuthenticated) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ) {
                Surface(
                    shape = RoundedCornerShape(20.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.widthIn(max = 420.dp).fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Icon(Icons.Default.Lock, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                        Text("Administrator Authentication", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                        Text(
                            "Enter the local administrator passcode (default: 1414 — changeable inside Settings/Backup tab).",
                            style = MaterialTheme.typography.bodyMedium,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                        OutlinedTextField(
                            value = pinInput,
                            onValueChange = { pinInput = it },
                            label = { Text("Passcode") },
                            visualTransformation = PasswordVisualTransformation(),
                            singleLine = true,
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("admin_pin_input")
                        )
                        if (!statusMessage.isNullOrBlank()) {
                            Text(statusMessage, color = MaterialTheme.colorScheme.error, style = MaterialTheme.typography.labelSmall)
                        }
                        Button(
                            onClick = { onVerifyPasscode(pinInput) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("admin_unlock_btn")
                        ) {
                            Text("Unlock Admin Dashboard")
                        }
                    }
                }
            }
            return@Scaffold
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            if (!statusMessage.isNullOrBlank()) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 4.dp),
                    shape = RoundedCornerShape(10.dp)
                ) {
                    Text(statusMessage, modifier = Modifier.padding(10.dp), style = MaterialTheme.typography.labelLarge)
                }
            }

            LazyRow(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(tabs.indices.toList()) { idx ->
                    FilterChip(
                        selected = selectedTab == idx,
                        onClick = { selectedTab = idx },
                        label = { Text(tabs[idx]) }
                    )
                }
            }

            LazyColumn(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                when (selectedTab) {
                    0 -> {
                        item {
                            AdminDuaForm(
                                editing = editingDua,
                                onClearEdit = { editingDua = null },
                                onSave = {
                                    onUpsertDua(it)
                                    editingDua = null
                                }
                            )
                        }
                        items(duas, key = { it.id }) { dua ->
                            AdminListRow(
                                title = dua.titleEn,
                                subtitle = "${dua.categoryId} • ${dua.sourceReference}",
                                onEdit = { editingDua = dua },
                                onDelete = { onDeleteDua(dua.id) }
                            )
                        }
                    }

                    1 -> {
                        item {
                            AdminZiyaratForm(
                                editing = editingZiyarat,
                                onClearEdit = { editingZiyarat = null },
                                onSave = {
                                    onUpsertZiyarat(it)
                                    editingZiyarat = null
                                }
                            )
                        }
                        items(ziyarats, key = { it.id }) { z ->
                            AdminListRow(
                                title = z.titleEn,
                                subtitle = "${z.personalityEn} • ${z.sourceReference}",
                                onEdit = { editingZiyarat = z },
                                onDelete = { onDeleteZiyarat(z.id) }
                            )
                        }
                    }

                    2 -> {
                        item {
                            AdminHadithForm(
                                editing = editingHadith,
                                onClearEdit = { editingHadith = null },
                                onSave = {
                                    onUpsertHadith(it)
                                    editingHadith = null
                                }
                            )
                        }
                        items(hadiths, key = { it.id }) { h ->
                            AdminListRow(
                                title = "${h.narratorEn} (${h.grading})",
                                subtitle = "${h.sourceBook} • ${h.hadithNumber}",
                                onEdit = { editingHadith = h },
                                onDelete = { onDeleteHadith(h.id) }
                            )
                        }
                    }

                    3 -> {
                        item {
                            AdminBookForm(onSave = onUpsertBook)
                        }
                        items(books, key = { it.id }) { b ->
                            AdminListRow(
                                title = b.titleEn,
                                subtitle = b.licenseInfo,
                                onDelete = { onDeleteBook(b.id) }
                            )
                        }
                    }

                    4 -> {
                        item {
                            AdminCategoryAndAnnouncementForm(
                                onSaveCategory = onUpsertCategory,
                                onSaveAnnouncement = onUpsertAnnouncement
                            )
                        }
                        items(announcements, key = { it.id }) { ann ->
                            AdminListRow(
                                title = "Announcement: ${ann.titleEn}",
                                subtitle = ann.bodyEn,
                                onDelete = { onDeleteAnnouncement(ann.id) }
                            )
                        }
                        items(categories, key = { it.id }) { cat ->
                            AdminListRow(
                                title = "[${cat.domain}] ${cat.titleEn}",
                                subtitle = cat.titleBn,
                                onDelete = { onDeleteCategory(cat.id) }
                            )
                        }
                    }

                    5 -> {
                        item {
                            AdminUsersAndBackupSection(
                                exportedJson = exportedBackupJson,
                                onChangePasscode = onChangePasscode,
                                onAddUser = onUpsertAdminUser,
                                onExportBackup = onExportBackup,
                                onImportBackup = onImportBackup,
                                onSyncRemotePack = onSyncRemotePack,
                                onCopyJson = { copyToClipboard(context, "Shia Library Backup JSON", it) },
                                onShareJson = { shareTextContent(context, "Shia Library Database Backup", it) }
                            )
                        }
                        items(adminUsers, key = { it.id }) { user ->
                            AdminListRow(
                                title = "${user.displayName} (${user.role})",
                                subtitle = user.handle,
                                onDelete = { onDeleteAdminUser(user.id) }
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AdminListRow(
    title: String,
    subtitle: String,
    onEdit: (() -> Unit)? = null,
    onDelete: () -> Unit
) {
    Card(
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Text(subtitle, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
            }
            Row(verticalAlignment = Alignment.CenterVertically) {
                if (onEdit != null) {
                    IconButton(
                        onClick = onEdit,
                        modifier = Modifier.minimumInteractiveComponentSize()
                    ) {
                        Icon(Icons.Default.Edit, contentDescription = "Edit", tint = MaterialTheme.colorScheme.primary)
                    }
                }
                IconButton(
                    onClick = onDelete,
                    modifier = Modifier.minimumInteractiveComponentSize()
                ) {
                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = MaterialTheme.colorScheme.error)
                }
            }
        }
    }
}

@Composable
private fun AdminDuaForm(
    editing: DuaEntity?,
    onClearEdit: () -> Unit,
    onSave: (DuaEntity) -> Unit
) {
    var titleBn by remember(editing?.id) { mutableStateOf(editing?.titleBn ?: "") }
    var titleAr by remember(editing?.id) { mutableStateOf(editing?.titleAr ?: "") }
    var titleEn by remember(editing?.id) { mutableStateOf(editing?.titleEn ?: "") }
    var arabic by remember(editing?.id) { mutableStateOf(editing?.arabicText ?: "") }
    var pronunciation by remember(editing?.id) { mutableStateOf(editing?.banglaPronunciation ?: "") }
    var transBn by remember(editing?.id) { mutableStateOf(editing?.translationBn ?: "") }
    var transEn by remember(editing?.id) { mutableStateOf(editing?.translationEn ?: "") }
    var source by remember(editing?.id) { mutableStateOf(editing?.sourceReference ?: "") }
    var audioUrl by remember(editing?.id) { mutableStateOf(editing?.audioUrl ?: "") }

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = if (editing == null) "Add / Update Dua (with Audio & Reference)" else "Editing Dua: ${editing.titleEn}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            OutlinedTextField(titleBn, { titleBn = it }, label = { Text("Title (Bangla)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(titleAr, { titleAr = it }, label = { Text("Title (Arabic)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(titleEn, { titleEn = it }, label = { Text("Title (English)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(arabic, { arabic = it }, label = { Text("Arabic Text") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(pronunciation, { pronunciation = it }, label = { Text("Bangla Pronunciation") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(transBn, { transBn = it }, label = { Text("Bangla Translation") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(transEn, { transEn = it }, label = { Text("English Translation") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(source, { source = it }, label = { Text("Authentic Source / Book Reference") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(audioUrl, { audioUrl = it }, label = { Text("Audio Recitation URL (Optional MP3)") }, modifier = Modifier.fillMaxWidth())
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        if (titleEn.isNotBlank() && arabic.isNotBlank() && source.isNotBlank()) {
                            onSave(
                                DuaEntity(
                                    id = editing?.id ?: ("dua_" + UUID.randomUUID().toString().take(8)),
                                    categoryId = editing?.categoryId ?: "dua_other",
                                    titleBn = titleBn.ifBlank { titleEn },
                                    titleAr = titleAr.ifBlank { titleEn },
                                    titleEn = titleEn,
                                    arabicText = arabic,
                                    banglaPronunciation = pronunciation,
                                    translationBn = transBn,
                                    translationEn = transEn,
                                    sourceReference = source,
                                    audioUrl = audioUrl,
                                    isFavorite = editing?.isFavorite ?: false,
                                    isBookmarked = editing?.isBookmarked ?: false,
                                    isDownloadedOffline = editing?.isDownloadedOffline ?: true
                                )
                            )
                            titleBn = ""; titleAr = ""; titleEn = ""; arabic = ""; pronunciation = ""; transBn = ""; transEn = ""; source = ""; audioUrl = ""
                        }
                    },
                    enabled = titleEn.isNotBlank() && arabic.isNotBlank() && source.isNotBlank()
                ) {
                    Text(if (editing == null) "Save Dua" else "Update Dua")
                }
                if (editing != null) {
                    OutlinedButton(onClick = onClearEdit) { Text("Cancel") }
                }
            }
        }
    }
}

@Composable
private fun AdminZiyaratForm(
    editing: ZiyaratEntity?,
    onClearEdit: () -> Unit,
    onSave: (ZiyaratEntity) -> Unit
) {
    var titleEn by remember(editing?.id) { mutableStateOf(editing?.titleEn ?: "") }
    var titleBn by remember(editing?.id) { mutableStateOf(editing?.titleBn ?: "") }
    var personality by remember(editing?.id) { mutableStateOf(editing?.personalityEn ?: "") }
    var arabic by remember(editing?.id) { mutableStateOf(editing?.arabicText ?: "") }
    var pronunciation by remember(editing?.id) { mutableStateOf(editing?.banglaPronunciation ?: "") }
    var transBn by remember(editing?.id) { mutableStateOf(editing?.translationBn ?: "") }
    var transEn by remember(editing?.id) { mutableStateOf(editing?.translationEn ?: "") }
    var source by remember(editing?.id) { mutableStateOf(editing?.sourceReference ?: "") }
    var audioUrl by remember(editing?.id) { mutableStateOf(editing?.audioUrl ?: "") }

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = if (editing == null) "Add Ziyarat" else "Editing Ziyarat: ${editing.titleEn}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            OutlinedTextField(titleBn, { titleBn = it }, label = { Text("Title (Bangla)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(titleEn, { titleEn = it }, label = { Text("Title (English)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(personality, { personality = it }, label = { Text("Personality (e.g., Imam Hussain a.s.)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(arabic, { arabic = it }, label = { Text("Arabic Text") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(pronunciation, { pronunciation = it }, label = { Text("Bangla Pronunciation") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(transBn, { transBn = it }, label = { Text("Bangla Meaning") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(transEn, { transEn = it }, label = { Text("English Translation") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(source, { source = it }, label = { Text("Source Reference") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(audioUrl, { audioUrl = it }, label = { Text("Audio URL (Optional)") }, modifier = Modifier.fillMaxWidth())
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        if (titleEn.isNotBlank() && arabic.isNotBlank() && source.isNotBlank()) {
                            onSave(
                                ZiyaratEntity(
                                    id = editing?.id ?: ("ziyarat_" + UUID.randomUUID().toString().take(8)),
                                    categoryId = editing?.categoryId ?: "ziyarat_ahlulbayt",
                                    personalityBn = editing?.personalityBn ?: personality.ifBlank { titleEn },
                                    personalityAr = editing?.personalityAr ?: personality.ifBlank { titleEn },
                                    personalityEn = personality.ifBlank { titleEn },
                                    titleBn = titleBn.ifBlank { titleEn },
                                    titleAr = editing?.titleAr ?: titleEn,
                                    titleEn = titleEn,
                                    arabicText = arabic,
                                    banglaPronunciation = pronunciation,
                                    translationBn = transBn,
                                    translationEn = transEn,
                                    sourceReference = source,
                                    audioUrl = audioUrl,
                                    isFavorite = editing?.isFavorite ?: false,
                                    isBookmarked = editing?.isBookmarked ?: false,
                                    isDownloadedOffline = editing?.isDownloadedOffline ?: true
                                )
                            )
                            titleEn = ""; titleBn = ""; personality = ""; arabic = ""; pronunciation = ""; transBn = ""; transEn = ""; source = ""; audioUrl = ""
                        }
                    },
                    enabled = titleEn.isNotBlank() && arabic.isNotBlank() && source.isNotBlank()
                ) {
                    Text(if (editing == null) "Save Ziyarat" else "Update Ziyarat")
                }
                if (editing != null) {
                    OutlinedButton(onClick = onClearEdit) { Text("Cancel") }
                }
            }
        }
    }
}

@Composable
private fun AdminHadithForm(
    editing: HadithEntity?,
    onClearEdit: () -> Unit,
    onSave: (HadithEntity) -> Unit
) {
    var narrator by remember(editing?.id) { mutableStateOf(editing?.narratorEn ?: "Imam Ja'far al-Sadiq (a.s.)") }
    var arabic by remember(editing?.id) { mutableStateOf(editing?.arabicText ?: "") }
    var transBn by remember(editing?.id) { mutableStateOf(editing?.translationBn ?: "") }
    var transEn by remember(editing?.id) { mutableStateOf(editing?.translationEn ?: "") }
    var book by remember(editing?.id) { mutableStateOf(editing?.sourceBook ?: "") }
    var chapter by remember(editing?.id) { mutableStateOf(editing?.chapterRef ?: "") }
    var num by remember(editing?.id) { mutableStateOf(editing?.hadithNumber ?: "") }
    var grading by remember(editing?.id) {
        mutableStateOf(
            HadithGrading.entries.firstOrNull { it.key == editing?.grading } ?: HadithGrading.AUTHENTIC
        )
    }

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text(
                text = if (editing == null) "Add Verified Hadith" else "Editing Hadith: ${editing.sourceBook}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            OutlinedTextField(narrator, { narrator = it }, label = { Text("Narrator / Imam") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(arabic, { arabic = it }, label = { Text("Arabic Original") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(transBn, { transBn = it }, label = { Text("Bangla Translation") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(transEn, { transEn = it }, label = { Text("English Translation") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(book, { book = it }, label = { Text("Source Book (Required)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(chapter, { chapter = it }, label = { Text("Chapter / Reference") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(num, { num = it }, label = { Text("Hadith Number") }, modifier = Modifier.fillMaxWidth())
            LazyRow(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                items(HadithGrading.entries) { g ->
                    FilterChip(selected = grading == g, onClick = { grading = g }, label = { Text(g.name) })
                }
            }
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(
                    onClick = {
                        if (arabic.isNotBlank() && book.isNotBlank()) {
                            onSave(
                                HadithEntity(
                                    id = editing?.id ?: ("hadith_" + UUID.randomUUID().toString().take(8)),
                                    imamId = editing?.imamId ?: 7,
                                    narratorBn = editing?.narratorBn ?: narrator,
                                    narratorAr = editing?.narratorAr ?: narrator,
                                    narratorEn = narrator,
                                    arabicText = arabic,
                                    translationBn = transBn,
                                    translationEn = transEn,
                                    sourceBook = book,
                                    chapterRef = chapter,
                                    hadithNumber = num,
                                    grading = grading.key,
                                    gradingNoteBn = grading.labelBn,
                                    gradingNoteAr = grading.labelAr,
                                    gradingNoteEn = grading.labelEn,
                                    isFavorite = editing?.isFavorite ?: false,
                                    isBookmarked = editing?.isBookmarked ?: false
                                )
                            )
                            arabic = ""; transBn = ""; transEn = ""; book = ""; chapter = ""; num = ""
                        }
                    },
                    enabled = arabic.isNotBlank() && book.isNotBlank()
                ) {
                    Text(if (editing == null) "Save Hadith" else "Update Hadith")
                }
                if (editing != null) {
                    OutlinedButton(onClick = onClearEdit) { Text("Cancel") }
                }
            }
        }
    }
}

@Composable
private fun AdminBookForm(onSave: (BookEntity, BookChapterEntity?) -> Unit) {
    var titleEn by remember { mutableStateOf("") }
    var titleBn by remember { mutableStateOf("") }
    var authorEn by remember { mutableStateOf("") }
    var license by remember { mutableStateOf("Public Domain Classical Text") }
    var chTitle by remember { mutableStateOf("") }
    var chBodyEn by remember { mutableStateOf("") }

    Surface(
        shape = RoundedCornerShape(16.dp),
        color = MaterialTheme.colorScheme.surface,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Add Public-Domain / Authorized Book", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            OutlinedTextField(titleBn, { titleBn = it }, label = { Text("Book Title (Bangla)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(titleEn, { titleEn = it }, label = { Text("Book Title (English)") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(authorEn, { authorEn = it }, label = { Text("Author") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(license, { license = it }, label = { Text("Public-Domain / License Proof") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(chTitle, { chTitle = it }, label = { Text("Initial Chapter Title") }, modifier = Modifier.fillMaxWidth())
            OutlinedTextField(chBodyEn, { chBodyEn = it }, label = { Text("Initial Chapter Content") }, modifier = Modifier.fillMaxWidth())
            Button(
                onClick = {
                    val bookId = "book_" + UUID.randomUUID().toString().take(8)
                    val book = BookEntity(
                        id = bookId,
                        categoryKey = "other_books",
                        titleBn = titleBn.ifBlank { titleEn },
                        titleAr = titleEn,
                        titleEn = titleEn,
                        authorBn = authorEn,
                        authorAr = authorEn,
                        authorEn = authorEn,
                        licenseInfo = license,
                        sourceReference = license,
                        descriptionBn = chBodyEn.take(120),
                        descriptionAr = "",
                        descriptionEn = chBodyEn.take(120)
                    )
                    val chap = if (chTitle.isNotBlank()) {
                        BookChapterEntity(
                            id = "ch_" + UUID.randomUUID().toString().take(8),
                            bookId = bookId,
                            chapterOrder = 1,
                            titleBn = chTitle,
                            titleAr = chTitle,
                            titleEn = chTitle,
                            contentAr = "",
                            contentBn = chBodyEn,
                            contentEn = chBodyEn,
                            sourceNote = license
                        )
                    } else null
                    onSave(book, chap)
                    titleEn = ""; titleBn = ""; authorEn = ""; chTitle = ""; chBodyEn = ""
                },
                enabled = titleEn.isNotBlank() && license.isNotBlank()
            ) {
                Text("Add Book")
            }
        }
    }
}

@Composable
private fun AdminCategoryAndAnnouncementForm(
    onSaveCategory: (CategoryEntity) -> Unit,
    onSaveAnnouncement: (AnnouncementEntity) -> Unit
) {
    var catNameEn by remember { mutableStateOf("") }
    var catNameBn by remember { mutableStateOf("") }
    var annTitle by remember { mutableStateOf("") }
    var annBody by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Publish Announcement", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                OutlinedTextField(annTitle, { annTitle = it }, label = { Text("Announcement Title") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(annBody, { annBody = it }, label = { Text("Message") }, modifier = Modifier.fillMaxWidth())
                Button(
                    onClick = {
                        onSaveAnnouncement(
                            AnnouncementEntity(
                                id = "ann_" + UUID.randomUUID().toString().take(8),
                                titleBn = annTitle,
                                titleAr = annTitle,
                                titleEn = annTitle,
                                bodyBn = annBody,
                                bodyAr = annBody,
                                bodyEn = annBody,
                                createdAtMillis = System.currentTimeMillis(),
                                isPinned = true
                            )
                        )
                        annTitle = ""; annBody = ""
                    },
                    enabled = annTitle.isNotBlank() && annBody.isNotBlank()
                ) {
                    Text("Publish Announcement")
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Add Category", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                OutlinedTextField(catNameBn, { catNameBn = it }, label = { Text("Category Name (Bangla)") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(catNameEn, { catNameEn = it }, label = { Text("Category Name (English)") }, modifier = Modifier.fillMaxWidth())
                Button(
                    onClick = {
                        onSaveCategory(
                            CategoryEntity(
                                id = "cat_" + UUID.randomUUID().toString().take(8),
                                domain = "DUA",
                                titleBn = catNameBn.ifBlank { catNameEn },
                                titleAr = catNameEn,
                                titleEn = catNameEn,
                                sortOrder = 99
                            )
                        )
                        catNameEn = ""; catNameBn = ""
                    },
                    enabled = catNameEn.isNotBlank()
                ) {
                    Text("Save Category")
                }
            }
        }
    }
}

@Composable
private fun AdminUsersAndBackupSection(
    exportedJson: String?,
    onChangePasscode: (String) -> Unit,
    onAddUser: (AdminUserRecordEntity) -> Unit,
    onExportBackup: () -> Unit,
    onImportBackup: (String) -> Unit,
    onSyncRemotePack: (String) -> Unit,
    onCopyJson: (String) -> Unit,
    onShareJson: (String) -> Unit
) {
    var userName by remember { mutableStateOf("") }
    var userHandle by remember { mutableStateOf("") }
    var newPin by remember { mutableStateOf("") }
    var restoreJson by remember { mutableStateOf("") }
    var remoteUrl by remember { mutableStateOf("") }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Database Backup & OTA Content Pack", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                Button(onClick = onExportBackup, modifier = Modifier.fillMaxWidth()) {
                    Text("Generate Full JSON Database Backup")
                }
                if (!exportedJson.isNullOrBlank()) {
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(onClick = { onCopyJson(exportedJson) }, modifier = Modifier.weight(1f)) {
                            Text("Copy JSON")
                        }
                        OutlinedButton(onClick = { onShareJson(exportedJson) }, modifier = Modifier.weight(1f)) {
                            Text("Share Backup")
                        }
                    }
                    Text(
                        text = exportedJson.take(300) + "...",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = restoreJson,
                    onValueChange = { restoreJson = it },
                    label = { Text("Paste Backup JSON to Restore / Merge") },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = { onImportBackup(restoreJson) },
                    enabled = restoreJson.isNotBlank()
                ) {
                    Text("Restore from JSON")
                }
                Spacer(modifier = Modifier.height(6.dp))
                OutlinedTextField(
                    value = remoteUrl,
                    onValueChange = { remoteUrl = it },
                    label = { Text("Remote Update Pack URL") },
                    modifier = Modifier.fillMaxWidth()
                )
                Button(
                    onClick = { onSyncRemotePack(remoteUrl.trim()) },
                    enabled = remoteUrl.isNotBlank()
                ) {
                    Text("Fetch OTA Update Pack")
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Change Admin Passcode", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                OutlinedTextField(newPin, { newPin = it }, label = { Text("New Passcode (min 4 chars)") }, modifier = Modifier.fillMaxWidth())
                Button(onClick = { onChangePasscode(newPin); newPin = "" }, enabled = newPin.length >= 4) {
                    Text("Update Passcode")
                }
            }
        }

        Surface(
            shape = RoundedCornerShape(16.dp),
            color = MaterialTheme.colorScheme.surface,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier.fillMaxWidth()
        ) {
            Column(modifier = Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                Text("Manage Users / Editors", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
                OutlinedTextField(userName, { userName = it }, label = { Text("Display Name") }, modifier = Modifier.fillMaxWidth())
                OutlinedTextField(userHandle, { userHandle = it }, label = { Text("Email / Handle") }, modifier = Modifier.fillMaxWidth())
                Button(
                    onClick = {
                        onAddUser(
                            AdminUserRecordEntity(
                                id = "usr_" + UUID.randomUUID().toString().take(8),
                                displayName = userName,
                                handle = userHandle,
                                role = "EDITOR",
                                active = true,
                                createdAtMillis = System.currentTimeMillis()
                            )
                        )
                        userName = ""; userHandle = ""
                    },
                    enabled = userName.isNotBlank() && userHandle.isNotBlank()
                ) {
                    Text("Add Editor / User")
                }
            }
        }
    }
}
