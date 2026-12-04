package com.example.ui.components

import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.content.Intent
import android.widget.Toast
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.RepeatOne
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.TextDecrease
import androidx.compose.material.icons.filled.TextIncrease
import androidx.compose.material3.AssistChip
import androidx.compose.material3.AssistChipDefaults
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.model.ContentType
import com.example.model.HadithGrading
import com.example.tools.AudioPlaybackState
import com.example.ui.theme.BadgeAuthentic
import com.example.ui.theme.BadgeDisputed
import com.example.ui.theme.BadgeReliable
import com.example.ui.theme.BadgeUnattributed
import com.example.ui.theme.BadgeWeak

fun copyToClipboard(context: Context, label: String, text: String) {
    val cm = context.getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
    cm.setPrimaryClip(ClipData.newPlainText(label, text))
    Toast.makeText(context, "Copied to clipboard", Toast.LENGTH_SHORT).show()
}

fun shareTextContent(context: Context, title: String, text: String) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        action = Intent.ACTION_SEND
        putExtra(Intent.EXTRA_SUBJECT, title)
        putExtra(Intent.EXTRA_TEXT, "$title\n\n$text\n\n— Shia Islamic Library")
        type = "text/plain"
    }
    context.startActivity(Intent.createChooser(sendIntent, title))
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SacredTopBar(
    title: String,
    onBack: (() -> Unit)? = null,
    fontSizeSp: Float? = null,
    onChangeFontSize: ((Float) -> Unit)? = null,
    actions: @Composable () -> Unit = {}
) {
    CenterAlignedTopAppBar(
        title = {
            Text(
                text = title,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
        },
        navigationIcon = {
            if (onBack != null) {
                IconButton(
                    onClick = onBack,
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("top_bar_back")
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                        contentDescription = "Back"
                    )
                }
            }
        },
        actions = {
            if (fontSizeSp != null && onChangeFontSize != null) {
                IconButton(
                    onClick = { onChangeFontSize((fontSizeSp - 2f).coerceAtLeast(14f)) },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("font_decrease_btn")
                ) {
                    Icon(Icons.Default.TextDecrease, contentDescription = "Decrease text size")
                }
                IconButton(
                    onClick = { onChangeFontSize((fontSizeSp + 2f).coerceAtMost(30f)) },
                    modifier = Modifier
                        .minimumInteractiveComponentSize()
                        .testTag("font_increase_btn")
                ) {
                    Icon(Icons.Default.TextIncrease, contentDescription = "Increase text size")
                }
            }
            actions()
        },
        colors = TopAppBarDefaults.centerAlignedTopAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            titleContentColor = MaterialTheme.colorScheme.onBackground
        )
    )
}

@Composable
fun ContentTypeBadge(
    contentType: ContentType,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val bgColor = when (contentType) {
        ContentType.QURAN -> MaterialTheme.colorScheme.primaryContainer
        ContentType.HADITH -> MaterialTheme.colorScheme.tertiaryContainer
        ContentType.DUA -> MaterialTheme.colorScheme.secondaryContainer
        ContentType.ZIYARAT -> MaterialTheme.colorScheme.secondaryContainer
        ContentType.FIQH_RULING -> MaterialTheme.colorScheme.primaryContainer
        ContentType.SCHOLARLY_OPINION -> MaterialTheme.colorScheme.surfaceVariant
    }
    val fgColor = when (contentType) {
        ContentType.QURAN, ContentType.FIQH_RULING -> MaterialTheme.colorScheme.onPrimaryContainer
        ContentType.DUA, ContentType.ZIYARAT -> MaterialTheme.colorScheme.onSecondaryContainer
        ContentType.HADITH -> MaterialTheme.colorScheme.onSurface
        ContentType.SCHOLARLY_OPINION -> MaterialTheme.colorScheme.onSurfaceVariant
    }

    Surface(
        color = bgColor,
        shape = RoundedCornerShape(50),
        modifier = modifier
    ) {
        Text(
            text = contentType.label(language),
            color = fgColor,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun HadithGradingBadge(
    grading: HadithGrading,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val color = when (grading) {
        HadithGrading.AUTHENTIC -> BadgeAuthentic
        HadithGrading.RELIABLE -> BadgeReliable
        HadithGrading.DISPUTED -> BadgeDisputed
        HadithGrading.WEAK -> BadgeWeak
        HadithGrading.UNATTRIBUTED -> BadgeUnattributed
    }

    Surface(
        color = color.copy(alpha = 0.14f),
        border = BorderStroke(1.dp, color.copy(alpha = 0.45f)),
        shape = RoundedCornerShape(50),
        modifier = modifier
    ) {
        Text(
            text = grading.label(language),
            color = color,
            style = MaterialTheme.typography.labelSmall,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
        )
    }
}

@Composable
fun SourceReferenceBox(
    source: String,
    language: AppLanguage,
    extraNote: String? = null
) {
    Surface(
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.6f),
        shape = RoundedCornerShape(12.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.5f)),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(
                text = AppStrings.sourceLabel(language),
                style = MaterialTheme.typography.labelSmall,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = source,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurface
            )
            if (!extraNote.isNullOrBlank()) {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = extraNote,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun AudioPlayerBar(
    itemId: String,
    title: String,
    audioState: AudioPlaybackState,
    onPlayPause: () -> Unit,
    onRepeatToggle: () -> Unit,
    onStop: () -> Unit,
    modifier: Modifier = Modifier
) {
    val isThisActive = audioState.activeItemId == itemId
    val isPlayingThis = isThisActive && audioState.isPlaying
    val isBufferingThis = isThisActive && audioState.isBuffering

    Surface(
        color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.25f)),
        modifier = modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.weight(1f)
                ) {
                    IconButton(
                        onClick = onPlayPause,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("audio_play_pause_btn")
                    ) {
                        if (isBufferingThis) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(22.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Icon(
                                imageVector = if (isPlayingThis) Icons.Default.Pause else Icons.Default.PlayArrow,
                                contentDescription = if (isPlayingThis) "Pause recitation" else "Play recitation",
                                tint = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Column {
                        Text(
                            text = title,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Text(
                            text = when {
                                isBufferingThis -> "Loading audio..."
                                isPlayingThis && audioState.usingTtsFallback -> "Reciting (Arabic device audio)"
                                isPlayingThis -> "Playing recitation"
                                isThisActive -> "Paused"
                                else -> "Tap play for recitation"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.75f)
                        )
                    }
                }
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = onRepeatToggle,
                        modifier = Modifier
                            .minimumInteractiveComponentSize()
                            .testTag("audio_repeat_btn")
                    ) {
                        Icon(
                            imageVector = if (audioState.isRepeatEnabled) Icons.Default.RepeatOne else Icons.Default.Repeat,
                            contentDescription = "Toggle repeat",
                            tint = if (audioState.isRepeatEnabled) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                    AnimatedVisibility(visible = isThisActive) {
                        IconButton(
                            onClick = onStop,
                            modifier = Modifier
                                .minimumInteractiveComponentSize()
                                .testTag("audio_stop_btn")
                        ) {
                            Icon(
                                imageVector = Icons.Default.Stop,
                                contentDescription = "Stop recitation",
                                tint = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            }
            if (isThisActive && !audioState.statusMessage.isNullOrBlank()) {
                Text(
                    text = audioState.statusMessage,
                    style = MaterialTheme.typography.labelSmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(start = 12.dp, bottom = 4.dp)
                )
            }
        }
    }
}

@Composable
fun TextActionToolbar(
    isFavorite: Boolean,
    isBookmarked: Boolean,
    onToggleFavorite: () -> Unit,
    onToggleBookmark: () -> Unit,
    onCopy: () -> Unit,
    onShare: () -> Unit,
    language: AppLanguage
) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            IconButton(
                onClick = onToggleFavorite,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("favorite_toggle_btn")
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = "Favorite",
                    tint = if (isFavorite) Color(0xFFC62828) else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
            IconButton(
                onClick = onToggleBookmark,
                modifier = Modifier
                    .minimumInteractiveComponentSize()
                    .testTag("bookmark_toggle_btn")
            ) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                    contentDescription = "Bookmark",
                    tint = if (isBookmarked) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
        Row(
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            AssistChip(
                onClick = onCopy,
                label = { Text(AppStrings.copy(language)) },
                leadingIcon = { Icon(Icons.Default.ContentCopy, contentDescription = null, modifier = Modifier.size(16.dp)) },
                colors = AssistChipDefaults.assistChipColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                modifier = Modifier.testTag("copy_text_btn")
            )
            AssistChip(
                onClick = onShare,
                label = { Text(AppStrings.share(language)) },
                leadingIcon = { Icon(Icons.Default.Share, contentDescription = null, modifier = Modifier.size(16.dp)) },
                colors = AssistChipDefaults.assistChipColors(containerColor = MaterialTheme.colorScheme.surfaceVariant),
                modifier = Modifier.testTag("share_text_btn")
            )
        }
    }
}

@Composable
fun LanguageSelectorPills(
    current: AppLanguage,
    onSelect: (AppLanguage) -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(6.dp)
    ) {
        AppLanguage.entries.forEach { lang ->
            val selected = lang == current
            Surface(
                onClick = { onSelect(lang) },
                shape = RoundedCornerShape(50),
                color = if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.surface.copy(alpha = 0.85f),
                border = BorderStroke(
                    1.dp,
                    if (selected) MaterialTheme.colorScheme.secondary else MaterialTheme.colorScheme.outline
                ),
                modifier = Modifier.testTag("lang_pill_${lang.code}")
            ) {
                Box(
                    contentAlignment = Alignment.Center,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp)
                ) {
                    Text(
                        text = lang.nativeLabel,
                        style = MaterialTheme.typography.labelLarge,
                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                        color = if (selected) Color.White else MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        }
    }
}
