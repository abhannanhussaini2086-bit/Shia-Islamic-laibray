package com.example.ui.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.MenuBook
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.VolunteerActivism
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.ui.screens.AdminPanelScreen
import com.example.ui.screens.AhkamScreen
import com.example.ui.screens.BookReaderScreen
import com.example.ui.screens.BooksListScreen
import com.example.ui.screens.DuaDetailScreen
import com.example.ui.screens.DuaListScreen
import com.example.ui.screens.GlobalSearchScreen
import com.example.ui.screens.HadithHubScreen
import com.example.ui.screens.HadithListScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.IslamicCalendarScreen
import com.example.ui.screens.PrayerTimesScreen
import com.example.ui.screens.QiblaCompassScreen
import com.example.ui.screens.QuranHubScreen
import com.example.ui.screens.QuranJuzScreen
import com.example.ui.screens.QuranReaderScreen
import com.example.ui.screens.SavedAndHistoryScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.TasbihScreen
import com.example.ui.screens.ZiyaratDetailScreen
import com.example.ui.screens.ZiyaratListScreen
import com.example.ui.viewmodel.MainViewModel

private data class BottomNavDest(
    val route: String,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

@Composable
fun ShiaLibraryAppRoot(viewModel: MainViewModel) {
    val navController = rememberNavController()
    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val categories by viewModel.categories.collectAsStateWithLifecycle()
    val duas by viewModel.duas.collectAsStateWithLifecycle()
    val ziyarats by viewModel.ziyarats.collectAsStateWithLifecycle()
    val hadiths by viewModel.hadiths.collectAsStateWithLifecycle()
    val ahkam by viewModel.ahkam.collectAsStateWithLifecycle()
    val books by viewModel.books.collectAsStateWithLifecycle()
    val surahs by viewModel.surahs.collectAsStateWithLifecycle()
    val announcements by viewModel.announcements.collectAsStateWithLifecycle()
    val history by viewModel.history.collectAsStateWithLifecycle()
    val adminUsers by viewModel.adminUsers.collectAsStateWithLifecycle()
    val prayerTimes by viewModel.prayerTimes.collectAsStateWithLifecycle()
    val audioState by viewModel.audioState.collectAsStateWithLifecycle()
    val searchQuery by viewModel.searchQuery.collectAsStateWithLifecycle()
    val searchResults by viewModel.globalSearchResults.collectAsStateWithLifecycle()
    val quranLoadState by viewModel.quranLoadState.collectAsStateWithLifecycle()
    val adminStatus by viewModel.adminStatusMessage.collectAsStateWithLifecycle()
    val exportedBackup by viewModel.exportedBackupJson.collectAsStateWithLifecycle()

    val savedDuas by viewModel.savedDuas.collectAsStateWithLifecycle()
    val savedZiyarats by viewModel.savedZiyarats.collectAsStateWithLifecycle()
    val savedHadiths by viewModel.savedHadiths.collectAsStateWithLifecycle()
    val savedAhkam by viewModel.savedAhkam.collectAsStateWithLifecycle()
    val savedBookChapters by viewModel.savedBookChapters.collectAsStateWithLifecycle()
    val savedAyahs by viewModel.savedAyahs.collectAsStateWithLifecycle()

    val lang = prefs.language
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route

    val bottomItems = listOf(
        BottomNavDest("home", AppStrings.home(lang), Icons.Filled.Home, Icons.Outlined.Home, "nav_home"),
        BottomNavDest("dua_list", AppStrings.dua(lang), Icons.Filled.VolunteerActivism, Icons.Outlined.VolunteerActivism, "nav_dua"),
        BottomNavDest("quran_hub", AppStrings.quran(lang), Icons.Filled.MenuBook, Icons.Outlined.MenuBook, "nav_quran"),
        BottomNavDest("search", AppStrings.search(lang), Icons.Filled.Search, Icons.Outlined.Search, "nav_search"),
        BottomNavDest("saved", AppStrings.saved(lang), Icons.Filled.Bookmark, Icons.Outlined.BookmarkBorder, "nav_saved")
    )

    val showBottomBar = currentRoute in bottomItems.map { it.route }

    Scaffold(
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (showBottomBar) {
                NavigationBar(
                    windowInsets = WindowInsets.navigationBars,
                    containerColor = MaterialTheme.colorScheme.surface
                ) {
                    bottomItems.forEach { dest ->
                        val selected = currentRoute == dest.route
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(dest.route) {
                                    popUpTo("home") { saveState = true }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = {
                                Icon(
                                    imageVector = if (selected) dest.selectedIcon else dest.unselectedIcon,
                                    contentDescription = dest.label
                                )
                            },
                            label = { Text(dest.label, maxLines = 1) },
                            modifier = Modifier.testTag(dest.testTag)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            NavHost(
                navController = navController,
                startDestination = "home"
            ) {
                composable("home") {
                    HomeScreen(
                        language = lang,
                        hijriDate = viewModel.todayHijri,
                        prayerTimes = prayerTimes,
                        duas = duas,
                        hadiths = hadiths,
                        announcements = announcements,
                        lastQuranSurah = prefs.lastQuranSurah,
                        lastQuranAyah = prefs.lastQuranAyah,
                        onSelectLanguage = viewModel::setLanguage,
                        onNavigate = { route -> navController.navigate(route) }
                    )
                }

                composable("dua_list") {
                    DuaListScreen(
                        language = lang,
                        categories = categories,
                        duas = duas,
                        onBack = { navController.popBackStack() },
                        onOpenDua = { id -> navController.navigate("dua_detail/$id") }
                    )
                }

                composable(
                    route = "dua_detail/{duaId}",
                    arguments = listOf(navArgument("duaId") { type = NavType.StringType })
                ) { entry ->
                    val duaId = entry.arguments?.getString("duaId") ?: ""
                    val dua = duas.firstOrNull { it.id == duaId }
                    DuaDetailScreen(
                        dua = dua,
                        language = lang,
                        fontSizeSp = prefs.fontSizeSp,
                        audioState = audioState,
                        onChangeFontSize = viewModel::setFontSize,
                        onBack = { navController.popBackStack() },
                        onPlayAudio = { d ->
                            val title = when (lang) {
                                AppLanguage.BANGLA -> d.titleBn
                                AppLanguage.ARABIC -> d.titleAr
                                AppLanguage.ENGLISH -> d.titleEn
                            }
                            viewModel.playOrToggleAudio(d.id, title, d.audioUrl, d.arabicText)
                        },
                        onPauseAudio = viewModel::pauseAudio,
                        onRepeatToggle = viewModel::toggleRepeatAudio,
                        onStopAudio = viewModel::stopAudio,
                        onToggleFavorite = viewModel::toggleDuaFavorite,
                        onToggleBookmark = viewModel::toggleDuaBookmark,
                        onToggleOffline = viewModel::toggleDuaOffline,
                        onRecordHistory = { d ->
                            viewModel.recordHistory("DUA", d.id, d.titleBn, d.titleAr, d.titleEn, d.sourceReference)
                        }
                    )
                }

                composable("ziyarat_list") {
                    ZiyaratListScreen(
                        language = lang,
                        categories = categories,
                        ziyarats = ziyarats,
                        onBack = { navController.popBackStack() },
                        onOpenZiyarat = { id -> navController.navigate("ziyarat_detail/$id") }
                    )
                }

                composable(
                    route = "ziyarat_detail/{ziyaratId}",
                    arguments = listOf(navArgument("ziyaratId") { type = NavType.StringType })
                ) { entry ->
                    val id = entry.arguments?.getString("ziyaratId") ?: ""
                    val z = ziyarats.firstOrNull { it.id == id }
                    ZiyaratDetailScreen(
                        ziyarat = z,
                        language = lang,
                        fontSizeSp = prefs.fontSizeSp,
                        audioState = audioState,
                        onChangeFontSize = viewModel::setFontSize,
                        onBack = { navController.popBackStack() },
                        onPlayAudio = { item ->
                            val title = when (lang) {
                                AppLanguage.BANGLA -> item.titleBn
                                AppLanguage.ARABIC -> item.titleAr
                                AppLanguage.ENGLISH -> item.titleEn
                            }
                            viewModel.playOrToggleAudio(item.id, title, item.audioUrl, item.arabicText)
                        },
                        onPauseAudio = viewModel::pauseAudio,
                        onRepeatToggle = viewModel::toggleRepeatAudio,
                        onStopAudio = viewModel::stopAudio,
                        onToggleFavorite = viewModel::toggleZiyaratFavorite,
                        onToggleBookmark = viewModel::toggleZiyaratBookmark,
                        onRecordHistory = { item ->
                            viewModel.recordHistory("ZIYARAT", item.id, item.titleBn, item.titleAr, item.titleEn, item.sourceReference)
                        }
                    )
                }

                composable("hadith_hub") {
                    HadithHubScreen(
                        language = lang,
                        hadiths = hadiths,
                        onBack = { navController.popBackStack() },
                        onOpenImam = { imamId -> navController.navigate("hadith_list/$imamId") }
                    )
                }

                composable(
                    route = "hadith_list/{imamId}",
                    arguments = listOf(navArgument("imamId") { type = NavType.IntType })
                ) { entry ->
                    val imamId = entry.arguments?.getInt("imamId") ?: 0
                    HadithListScreen(
                        imamId = imamId,
                        language = lang,
                        fontSizeSp = prefs.fontSizeSp,
                        hadiths = hadiths,
                        onChangeFontSize = viewModel::setFontSize,
                        onBack = { navController.popBackStack() },
                        onToggleFavorite = viewModel::toggleHadithFavorite,
                        onToggleBookmark = viewModel::toggleHadithBookmark,
                        onRecordHistory = { h ->
                            viewModel.recordHistory("HADITH", h.imamId.toString(), h.narratorBn, h.narratorAr, h.narratorEn, h.sourceBook)
                        }
                    )
                }

                composable("ahkam") {
                    AhkamScreen(
                        language = lang,
                        fontSizeSp = prefs.fontSizeSp,
                        selectedMarjaId = prefs.selectedMarjaId,
                        categories = categories,
                        rulings = ahkam,
                        onSelectMarja = viewModel::setSelectedMarja,
                        onChangeFontSize = viewModel::setFontSize,
                        onBack = { navController.popBackStack() },
                        onToggleFavorite = viewModel::toggleAhkamFavorite,
                        onToggleBookmark = viewModel::toggleAhkamBookmark
                    )
                }

                composable("books_list") {
                    BooksListScreen(
                        language = lang,
                        books = books,
                        onBack = { navController.popBackStack() },
                        onOpenBook = { id -> navController.navigate("book_reader/$id") },
                        onToggleOffline = viewModel::toggleBookOffline
                    )
                }

                composable(
                    route = "book_reader/{bookId}",
                    arguments = listOf(navArgument("bookId") { type = NavType.StringType })
                ) { entry ->
                    val bookId = entry.arguments?.getString("bookId") ?: ""
                    val book = books.firstOrNull { it.id == bookId }
                    val chapters by viewModel.observeBookChapters(bookId).collectAsStateWithLifecycle(initialValue = emptyList())
                    BookReaderScreen(
                        book = book,
                        chapters = chapters,
                        language = lang,
                        fontSizeSp = prefs.fontSizeSp,
                        themeMode = prefs.themeMode,
                        onChangeFontSize = viewModel::setFontSize,
                        onToggleDarkMode = viewModel::setThemeMode,
                        onBack = { navController.popBackStack() },
                        onUpdateLastRead = viewModel::updateBookLastRead,
                        onToggleChapterBookmark = viewModel::toggleChapterBookmark,
                        onToggleChapterFavorite = viewModel::toggleChapterFavorite,
                        onRecordHistory = { b ->
                            viewModel.recordHistory("BOOK", b.id, b.titleBn, b.titleAr, b.titleEn, b.authorEn)
                        }
                    )
                }

                composable("quran_hub") {
                    QuranHubScreen(
                        language = lang,
                        surahs = surahs,
                        lastSurah = prefs.lastQuranSurah,
                        lastAyah = prefs.lastQuranAyah,
                        onBack = { navController.popBackStack() },
                        onOpenSurah = { n -> navController.navigate("quran_reader/$n") },
                        onOpenJuz = { j -> navController.navigate("quran_juz/$j") },
                        onDownloadSurah = { n -> viewModel.loadSurahContent(n, forceRefresh = true) }
                    )
                }

                composable(
                    route = "quran_reader/{surahNumber}",
                    arguments = listOf(navArgument("surahNumber") { type = NavType.IntType })
                ) { entry ->
                    val surahNumber = entry.arguments?.getInt("surahNumber") ?: 1
                    val surah = surahs.firstOrNull { it.surahNumber == surahNumber }
                    val ayahs by viewModel.observeSurahAyahs(surahNumber).collectAsStateWithLifecycle(initialValue = emptyList())
                    QuranReaderScreen(
                        surah = surah,
                        ayahs = ayahs,
                        loadState = quranLoadState,
                        language = lang,
                        fontSizeSp = prefs.fontSizeSp,
                        audioState = audioState,
                        onLoadSurah = viewModel::loadSurahContent,
                        onChangeFontSize = viewModel::setFontSize,
                        onBack = { navController.popBackStack() },
                        onPlayAudio = { a ->
                            viewModel.playOrToggleAudio(a.id, "Surah ${a.surahNumber}:${a.ayahNumber}", a.audioUrl, a.arabicText)
                        },
                        onPauseAudio = viewModel::pauseAudio,
                        onRepeatToggle = viewModel::toggleRepeatAudio,
                        onStopAudio = viewModel::stopAudio,
                        onMarkLastRead = viewModel::setLastQuranPosition,
                        onToggleBookmark = viewModel::toggleAyahBookmark,
                        onToggleFavorite = viewModel::toggleAyahFavorite
                    )
                }

                composable(
                    route = "quran_juz/{juzNumber}",
                    arguments = listOf(navArgument("juzNumber") { type = NavType.IntType })
                ) { entry ->
                    val juz = entry.arguments?.getInt("juzNumber") ?: 1
                    QuranJuzScreen(
                        juzNumber = juz,
                        surahs = surahs,
                        language = lang,
                        onBack = { navController.popBackStack() },
                        onOpenSurah = { n -> navController.navigate("quran_reader/$n") }
                    )
                }

                composable("prayer_times") {
                    PrayerTimesScreen(
                        language = lang,
                        prayerTimes = prayerTimes,
                        selectedCityId = prefs.selectedCityId,
                        onSelectCity = viewModel::setCity,
                        onUseGpsLocation = viewModel::setCustomLocation,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable("qibla") {
                    QiblaCompassScreen(
                        language = lang,
                        prayerTimes = prayerTimes,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable("tasbih") {
                    TasbihScreen(
                        language = lang,
                        savedCount = prefs.tasbihCount,
                        savedTarget = prefs.tasbihTarget,
                        savedPhraseIndex = prefs.tasbihPhraseIndex,
                        onSaveTasbih = viewModel::saveTasbih,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable("calendar") {
                    IslamicCalendarScreen(
                        language = lang,
                        hijriDate = viewModel.todayHijri,
                        selectedCityId = prefs.selectedCityId,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable("search") {
                    GlobalSearchScreen(
                        language = lang,
                        query = searchQuery,
                        results = searchResults,
                        onQueryChange = viewModel::updateSearchQuery,
                        onBack = { navController.popBackStack() },
                        onNavigate = { route -> navController.navigate(route) }
                    )
                }

                composable("saved") {
                    SavedAndHistoryScreen(
                        language = lang,
                        savedDuas = savedDuas,
                        savedZiyarats = savedZiyarats,
                        savedHadiths = savedHadiths,
                        savedAhkam = savedAhkam,
                        savedChapters = savedBookChapters,
                        savedAyahs = savedAyahs,
                        history = history,
                        onClearHistory = viewModel::clearHistory,
                        onBack = { navController.popBackStack() },
                        onNavigate = { route -> navController.navigate(route) }
                    )
                }

                composable("settings") {
                    SettingsScreen(
                        prefs = prefs,
                        statusMessage = adminStatus,
                        onSelectLanguage = viewModel::setLanguage,
                        onSelectThemeMode = viewModel::setThemeMode,
                        onChangeFontSize = viewModel::setFontSize,
                        onOpenAhkamMarja = { navController.navigate("ahkam") },
                        onOpenAdmin = { navController.navigate("admin") },
                        onSyncRemotePack = viewModel::syncRemotePack,
                        onBack = { navController.popBackStack() }
                    )
                }

                composable("admin") {
                    AdminPanelScreen(
                        language = lang,
                        isAuthenticated = prefs.isAdminAuthenticated,
                        statusMessage = adminStatus,
                        exportedBackupJson = exportedBackup,
                        duas = duas,
                        ziyarats = ziyarats,
                        hadiths = hadiths,
                        books = books,
                        categories = categories,
                        announcements = announcements,
                        adminUsers = adminUsers,
                        onVerifyPasscode = viewModel::verifyAdminPasscode,
                        onLockAdmin = viewModel::lockAdmin,
                        onChangePasscode = viewModel::changeAdminPasscode,
                        onUpsertDua = viewModel::upsertDua,
                        onDeleteDua = viewModel::deleteDua,
                        onUpsertZiyarat = viewModel::upsertZiyarat,
                        onDeleteZiyarat = viewModel::deleteZiyarat,
                        onUpsertHadith = viewModel::upsertHadith,
                        onDeleteHadith = viewModel::deleteHadith,
                        onUpsertBook = viewModel::upsertBook,
                        onDeleteBook = viewModel::deleteBook,
                        onUpsertCategory = viewModel::upsertCategory,
                        onDeleteCategory = viewModel::deleteCategory,
                        onUpsertAnnouncement = viewModel::upsertAnnouncement,
                        onDeleteAnnouncement = viewModel::deleteAnnouncement,
                        onUpsertAdminUser = viewModel::upsertAdminUser,
                        onDeleteAdminUser = viewModel::deleteAdminUser,
                        onExportBackup = viewModel::exportBackup,
                        onImportBackup = viewModel::importBackup,
                        onSyncRemotePack = viewModel::syncRemotePack,
                        onBack = { navController.popBackStack() }
                    )
                }
            }
        }
    }
}
