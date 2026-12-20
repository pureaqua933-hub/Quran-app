package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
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
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.CityInfo
import com.example.data.HijriDateInfo
import com.example.data.PrayerTimeItem
import com.example.data.SurahMetadata
import com.example.ui.AppDestination
import com.example.ui.MainTab
import com.example.ui.components.GoldCard
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.CardDarkGrey
import com.example.ui.theme.CardElevated
import com.example.ui.theme.DisplayFontFamily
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

@Composable
fun HomeScreen(
    city: CityInfo,
    gregorianDate: String,
    hijriDate: HijriDateInfo,
    nextPrayer: Pair<PrayerTimeItem, String>,
    lastReadSurahNumber: Int,
    onChangeCity: () -> Unit,
    onNavigateTab: (MainTab) -> Unit,
    onNavigate: (AppDestination) -> Unit
) {
    val lastReadSurah = SurahMetadata.findByNumber(lastReadSurahNumber)

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
            .statusBarsPadding(),
        contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // Top Header with Golden Quran Pak Logo & Change City pill
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(50.dp)
                        .clip(CircleShape)
                        .background(PureBlack)
                        .border(1.5.dp, GoldPrimary, CircleShape)
                        .padding(5.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_quran_pak_logo),
                        contentDescription = stringResource(R.string.logo_content_description),
                        contentScale = ContentScale.Fit,
                        modifier = Modifier.fillMaxSize()
                    )
                }
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "QURAN PAK",
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontFamily = DisplayFontFamily,
                            color = GoldPrimary,
                            letterSpacing = 1.8.sp,
                            fontSize = 21.sp
                        ),
                        maxLines = 1
                    )
                    Text(
                        text = "القرآن الکریم",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontFamily = ArabicFontFamily,
                            color = GoldLight,
                            fontSize = 14.sp
                        )
                    )
                }

                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(24.dp))
                        .clickable { onChangeCity() }
                        .testTag("home_change_city_button"),
                    shape = RoundedCornerShape(24.dp),
                    color = GoldContainer,
                    border = BorderStroke(1.dp, GoldBorder)
                ) {
                    Row(
                        modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Icon(
                            imageVector = Icons.Default.LocationOn,
                            contentDescription = "Change city",
                            tint = GoldPrimary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = city.name,
                            style = MaterialTheme.typography.labelMedium.copy(
                                color = GoldLight,
                                fontWeight = FontWeight.SemiBold
                            ),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                }
            }
        }

        // Hero Banner: English Date + Hijri Date + Live Next Namaz Countdown
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(22.dp))
                    .border(
                        1.dp,
                        Brush.linearGradient(listOf(GoldLight, GoldPrimary, GoldDark)),
                        RoundedCornerShape(22.dp)
                    )
                    .clickable { onNavigateTab(MainTab.NAMAZ) }
                    .testTag("home_hero_prayer_card")
            ) {
                Image(
                    painter = painterResource(id = R.drawable.img_hero_mosque_gold),
                    contentDescription = null,
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .matchParentSize()
                        .alpha(0.55f)
                )
                Box(
                    modifier = Modifier
                        .matchParentSize()
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    PureBlack.copy(alpha = 0.86f),
                                    PureBlack.copy(alpha = 0.62f),
                                    PureBlack.copy(alpha = 0.82f)
                                )
                            )
                        )
                )
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(18.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = hijriDate.formatted,
                                style = MaterialTheme.typography.titleLarge.copy(
                                    color = GoldLight,
                                    fontFamily = DisplayFontFamily,
                                    fontSize = 18.sp
                                )
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = gregorianDate,
                                style = MaterialTheme.typography.bodySmall.copy(color = TextIvory)
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = "${city.displayFull} • Tap to change",
                                style = MaterialTheme.typography.labelSmall.copy(color = TextMuted),
                                modifier = Modifier.clickable { onChangeCity() }
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(PureBlack.copy(alpha = 0.65f))
                            .border(1.dp, GoldBorderSubtle, RoundedCornerShape(14.dp))
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = "NEXT NAMAZ",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = GoldPrimary,
                                    letterSpacing = 1.2.sp
                                )
                            )
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Text(
                                    text = nextPrayer.first.name,
                                    style = MaterialTheme.typography.titleLarge.copy(color = TextWhite)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = nextPrayer.first.formattedTime,
                                    style = MaterialTheme.typography.bodyMedium.copy(color = GoldLight)
                                )
                            }
                        }

                        Column(horizontalAlignment = Alignment.End) {
                            Text(
                                text = "IN",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = TextMuted,
                                    letterSpacing = 1.sp
                                )
                            )
                            Text(
                                text = nextPrayer.second,
                                style = MaterialTheme.typography.titleLarge.copy(
                                    color = GoldPrimary,
                                    fontWeight = FontWeight.Bold,
                                    letterSpacing = 1.sp
                                )
                            )
                        }
                    }
                }
            }
        }

        // Quick Continue Reading Strip
        item {
            GoldCard(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("home_continue_reading_card"),
                borderColor = GoldBorder,
                backgroundColor = CardDarkGrey,
                onClick = { onNavigate(AppDestination.SurahDetail(lastReadSurah.number)) }
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(GoldContainer)
                            .border(1.dp, GoldBorder, RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = "${lastReadSurah.number}",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = GoldPrimary,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "CONTINUE READING",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = GoldPrimary,
                                letterSpacing = 1.sp
                            )
                        )
                        Text(
                            text = "Surah ${lastReadSurah.englishName} • ${lastReadSurah.totalAyahs} Ayahs",
                            style = MaterialTheme.typography.titleMedium.copy(color = TextWhite),
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Text(
                        text = lastReadSurah.arabicName,
                        style = MaterialTheme.typography.titleLarge.copy(
                            fontFamily = ArabicFontFamily,
                            color = GoldLight
                        )
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = GoldPrimary,
                        modifier = Modifier.size(18.dp)
                    )
                }
            }
        }

        // Section Label
        item {
            Text(
                text = "ESSENTIALS",
                style = MaterialTheme.typography.labelMedium.copy(
                    color = GoldPrimary,
                    letterSpacing = 1.8.sp,
                    fontWeight = FontWeight.Bold
                ),
                modifier = Modifier.padding(top = 4.dp, start = 2.dp)
            )
        }

        // 6 Big Golden Cards (2 columns × 3 rows)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    HomeGoldenFeatureCard(
                        title = "Namaz Timings",
                        subtitle = "${nextPrayer.first.name} at ${nextPrayer.first.formattedTime}",
                        arabicLabel = "أوقات الصلاة",
                        icon = Icons.Default.AccessTime,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_card_namaz"),
                        onClick = { onNavigateTab(MainTab.NAMAZ) }
                    )
                    HomeGoldenFeatureCard(
                        title = "Quran",
                        subtitle = "114 Surahs • Urdu & Audio",
                        arabicLabel = "القرآن",
                        icon = Icons.AutoMirrored.Filled.MenuBook,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_card_quran"),
                        onClick = { onNavigateTab(MainTab.QURAN) }
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    HomeGoldenFeatureCard(
                        title = "Duain",
                        subtitle = "24+ Daily Masnoon Duain",
                        arabicLabel = "الأدعية",
                        icon = Icons.Default.VolunteerActivism,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_card_duain"),
                        onClick = { onNavigate(AppDestination.Duain) }
                    )
                    HomeGoldenFeatureCard(
                        title = "Qibla Compass",
                        subtitle = "Live Direction for ${city.name}",
                        arabicLabel = "القبلة",
                        icon = Icons.Default.Explore,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_card_qibla"),
                        onClick = { onNavigateTab(MainTab.QIBLA) }
                    )
                }
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    HomeGoldenFeatureCard(
                        title = "Tasbeeh Counter",
                        subtitle = "Targets 100 • 500 • 1000",
                        arabicLabel = "التسبيح",
                        icon = Icons.Default.RadioButtonChecked,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_card_tasbeeh"),
                        onClick = { onNavigate(AppDestination.Tasbeeh) }
                    )
                    HomeGoldenFeatureCard(
                        title = "Basri Academy",
                        subtitle = "Quran • Arabic • Studies",
                        arabicLabel = "أكاديمية بصري",
                        icon = Icons.Default.School,
                        modifier = Modifier
                            .weight(1f)
                            .testTag("home_card_academy"),
                        onClick = { onNavigate(AppDestination.BasriAcademy) }
                    )
                }
            }
        }

        // Subscription Plans Promo Card
        item {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .background(
                        Brush.linearGradient(
                            listOf(GoldContainer, CardElevated, PureBlack)
                        )
                    )
                    .border(1.dp, GoldPrimary.copy(alpha = 0.7f), RoundedCornerShape(20.dp))
                    .clickable { onNavigate(AppDestination.SubscriptionPlans) }
                    .padding(18.dp)
                    .testTag("home_card_plans")
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Box(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .background(GoldPrimary),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoAwesome,
                            contentDescription = null,
                            tint = PureBlack,
                            modifier = Modifier.size(26.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(14.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "Subscription Plans",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = GoldLight,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = "Student $1/Month • Teacher $5/Lifetime",
                            style = MaterialTheme.typography.bodySmall.copy(color = TextIvory)
                        )
                    }
                    Icon(
                        imageVector = Icons.Default.Star,
                        contentDescription = null,
                        tint = GoldPrimary
                    )
                }
            }
        }

        item { Spacer(modifier = Modifier.height(12.dp)) }
    }
}

@Composable
private fun HomeGoldenFeatureCard(
    title: String,
    subtitle: String,
    arabicLabel: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Surface(
        modifier = modifier
            .height(142.dp)
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(20.dp),
        color = CardDarkGrey,
        border = BorderStroke(
            1.dp,
            Brush.verticalGradient(listOf(GoldPrimary.copy(alpha = 0.65f), GoldBorderSubtle))
        )
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        listOf(GoldContainer.copy(alpha = 0.42f), CardDarkGrey)
                    )
                )
                .padding(14.dp)
        ) {
            Column(
                modifier = Modifier.fillMaxSize(),
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.Top
                ) {
                    Box(
                        modifier = Modifier
                            .size(44.dp)
                            .clip(RoundedCornerShape(12.dp))
                            .background(GoldPrimary.copy(alpha = 0.16f))
                            .border(1.dp, GoldPrimary.copy(alpha = 0.4f), RoundedCornerShape(12.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = title,
                            tint = GoldPrimary,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Text(
                        text = arabicLabel,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontFamily = ArabicFontFamily,
                            color = GoldLight.copy(alpha = 0.85f),
                            fontSize = 15.sp
                        ),
                        maxLines = 1
                    )
                }

                Column {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = TextWhite,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp
                        ),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = subtitle,
                        style = MaterialTheme.typography.bodySmall.copy(
                            color = TextMuted,
                            fontSize = 12.sp
                        ),
                        maxLines = 2,
                        overflow = TextOverflow.Ellipsis
                    )
                }
            }
        }
    }
}
