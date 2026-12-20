package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AyahItem
import com.example.data.SurahMetadata
import com.example.ui.SurahDetailUiState
import com.example.ui.components.GoldCard
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.GoldScreenTopBar
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.CardDarkGrey
import com.example.ui.theme.CardElevated
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.GoldBorder
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldDark
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.PureBlack
import com.example.ui.theme.TextIvory
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextWhite
import com.example.ui.theme.UrduFontFamily
import com.example.util.AudioPlaybackState
import java.util.Locale

@Composable
fun SurahDetailScreen(
    surahNumber: Int,
    uiState: SurahDetailUiState,
    audioState: AudioPlaybackState,
    onBack: () -> Unit,
    onRetry: () -> Unit,
    onToggleAudio: () -> Unit,
    onSeekAudio: (Int) -> Unit
) {
    val surah = SurahMetadata.findByNumber(surahNumber)
    val isThisSurahActive = audioState.activeUrl == surah.audioUrl

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
    ) {
        GoldScreenTopBar(
            title = surah.englishName,
            subtitle = "Surah ${surah.number} • ${surah.revelationType} • ${surah.totalAyahs} Ayahs",
            onBack = onBack,
            trailingAction = {
                Text(
                    text = surah.arabicName,
                    style = MaterialTheme.typography.titleLarge.copy(
                        fontFamily = ArabicFontFamily,
                        color = GoldLight,
                        fontSize = 22.sp
                    ),
                    modifier = Modifier.padding(end = 12.dp)
                )
            }
        )

        // Full Surah Audio Player Bar
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 10.dp),
            shape = RoundedCornerShape(18.dp),
            color = GoldContainer,
            border = BorderStroke(1.dp, GoldPrimary.copy(alpha = 0.65f))
        ) {
            Column(modifier = Modifier.padding(14.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(CircleShape)
                            .background(GoldPrimary.copy(alpha = 0.2f)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.VolumeUp,
                            contentDescription = "Recitation",
                            tint = GoldPrimary
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Full Surah Audio Recitation",
                            style = MaterialTheme.typography.titleSmall.copy(
                                color = GoldLight,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            text = "Qari Mishary Rashid Alafasy",
                            style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                        )
                    }

                    GoldPrimaryButton(
                        text = when {
                            isThisSurahActive && audioState.isPreparing -> "Loading"
                            isThisSurahActive && audioState.isPlaying -> "Pause"
                            else -> "Play Audio"
                        },
                        onClick = onToggleAudio,
                        modifier = Modifier.testTag("surah_play_audio_button"),
                        leadingIcon = {
                            if (isThisSurahActive && audioState.isPreparing) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(16.dp),
                                    color = PureBlack,
                                    strokeWidth = 2.dp
                                )
                            } else {
                                Icon(
                                    imageVector = if (isThisSurahActive && audioState.isPlaying) {
                                        Icons.Default.Pause
                                    } else {
                                        Icons.Default.PlayArrow
                                    },
                                    contentDescription = null,
                                    modifier = Modifier.size(18.dp)
                                )
                            }
                        }
                    )
                }

                if (isThisSurahActive && audioState.durationMs > 0) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Slider(
                        value = audioState.positionMs.toFloat().coerceIn(0f, audioState.durationMs.toFloat()),
                        onValueChange = { onSeekAudio(it.toInt()) },
                        valueRange = 0f..audioState.durationMs.toFloat(),
                        colors = SliderDefaults.colors(
                            thumbColor = GoldLight,
                            activeTrackColor = GoldPrimary,
                            inactiveTrackColor = CardElevated
                        )
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = formatDurationMs(audioState.positionMs),
                            style = MaterialTheme.typography.labelSmall.copy(color = GoldLight)
                        )
                        Text(
                            text = formatDurationMs(audioState.durationMs),
                            style = MaterialTheme.typography.labelSmall.copy(color = TextMuted)
                        )
                    }
                }

                if (isThisSurahActive && !audioState.errorMessage.isNullOrBlank()) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = audioState.errorMessage,
                        style = MaterialTheme.typography.bodySmall.copy(color = ErrorRed)
                    )
                }
            }
        }

        // Body Content: Loading / Error / Full Arabic + Urdu Ayahs
        when (uiState) {
            is SurahDetailUiState.Idle, is SurahDetailUiState.Loading -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(32.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        CircularProgressIndicator(color = GoldPrimary)
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = "Loading Surah ${surah.englishName}...",
                            style = MaterialTheme.typography.titleMedium.copy(color = GoldLight)
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Fetching full Arabic text & Urdu translation",
                            style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                        )
                    }
                }
            }

            is SurahDetailUiState.Error -> {
                Box(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(24.dp),
                    contentAlignment = Alignment.Center
                ) {
                    GoldCard(
                        modifier = Modifier.fillMaxWidth(),
                        borderColor = GoldBorder
                    ) {
                        Column(
                            modifier = Modifier.padding(24.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "Could Not Load Surah",
                                style = MaterialTheme.typography.headlineMedium.copy(color = GoldPrimary)
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = "Please connect to the internet once to download Surah ${surah.englishName}. It will be cached offline afterward.",
                                style = MaterialTheme.typography.bodyMedium.copy(color = TextIvory),
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            GoldPrimaryButton(
                                text = "Retry",
                                onClick = onRetry,
                                leadingIcon = {
                                    Icon(Icons.Default.Refresh, contentDescription = null)
                                },
                                modifier = Modifier.testTag("surah_retry_button")
                            )
                        }
                    }
                }
            }

            is SurahDetailUiState.Success -> {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .navigationBarsPadding(),
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    // Bismillah Header (except Surah 9 At-Tawbah and Surah 1 already has Bismillah as Ayah 1)
                    if (surah.number != 9 && surah.number != 1) {
                        item {
                            Box(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(18.dp))
                                    .background(
                                        Brush.horizontalGradient(
                                            listOf(PureBlack, GoldContainer, PureBlack)
                                        )
                                    )
                                    .border(1.dp, GoldBorderSubtle, RoundedCornerShape(18.dp))
                                    .padding(vertical = 18.dp, horizontal = 14.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        fontFamily = ArabicFontFamily,
                                        color = GoldLight,
                                        fontSize = 26.sp,
                                        lineHeight = 42.sp
                                    ),
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }

                    // Offline badge if loaded from cache/bundle
                    if (uiState.data.isFromOfflineCache) {
                        item {
                            Text(
                                text = "Saved offline • Arabic Uthmani & Urdu Translation (Jalandhry)",
                                style = MaterialTheme.typography.labelSmall.copy(color = GoldPrimary),
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 4.dp),
                                textAlign = TextAlign.Center
                            )
                        }
                    }

                    items(uiState.data.ayahs, key = { it.numberInSurah }) { ayah ->
                        AyahCard(ayah = ayah, surahNumber = surah.number)
                    }

                    item {
                        Column(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 20.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "صَدَقَ اللَّهُ الْعَظِيمُ",
                                style = MaterialTheme.typography.titleLarge.copy(
                                    fontFamily = ArabicFontFamily,
                                    color = GoldPrimary,
                                    fontSize = 22.sp
                                )
                            )
                            Text(
                                text = "End of Surah ${surah.englishName}",
                                style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                            )
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AyahCard(
    ayah: AyahItem,
    surahNumber: Int
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("ayah_card_${surahNumber}_${ayah.numberInSurah}"),
        shape = RoundedCornerShape(18.dp),
        color = CardDarkGrey,
        border = BorderStroke(0.8.dp, GoldBorderSubtle)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(34.dp)
                        .clip(CircleShape)
                        .background(GoldContainer)
                        .border(1.dp, GoldDark, CircleShape),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = ayah.numberInSurah.toString(),
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = GoldLight,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }

                Text(
                    text = "Ayah $surahNumber:${ayah.numberInSurah}",
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = TextMuted,
                        fontFamily = DisplayFontFamily
                    )
                )
            }

            Spacer(modifier = Modifier.height(14.dp))

            // Full Arabic Text
            Text(
                text = ayah.arabicText,
                style = MaterialTheme.typography.headlineMedium.copy(
                    fontFamily = ArabicFontFamily,
                    color = TextWhite,
                    fontSize = 26.sp,
                    lineHeight = 46.sp
                ),
                textAlign = TextAlign.Right,
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))
            HorizontalDivider(color = GoldBorderSubtle, thickness = 0.6.dp)
            Spacer(modifier = Modifier.height(10.dp))

            // Urdu Translation directly below each Ayah
            Text(
                text = ayah.urduTranslation,
                style = MaterialTheme.typography.bodyLarge.copy(
                    fontFamily = UrduFontFamily,
                    color = GoldLight,
                    fontSize = 18.sp,
                    lineHeight = 32.sp
                ),
                textAlign = TextAlign.Right,
                modifier = Modifier.fillMaxWidth()
            )
        }
    }
}

private fun formatDurationMs(ms: Int): String {
    val totalSec = (ms / 1000).coerceAtLeast(0)
    val min = totalSec / 60
    val sec = totalSec % 60
    return String.format(Locale.ENGLISH, "%d:%02d", min, sec)
}
