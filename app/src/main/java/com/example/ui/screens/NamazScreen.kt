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
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.WbTwilight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CityInfo
import com.example.data.HijriDateInfo
import com.example.data.PrayerTimeItem
import com.example.ui.components.GoldCard
import com.example.ui.components.GoldOutlinedButton
import com.example.ui.components.GoldScreenTopBar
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
import com.example.ui.theme.UrduFontFamily

@Composable
fun NamazScreen(
    city: CityInfo,
    gregorianDate: String,
    hijriDate: HijriDateInfo,
    prayers: List<PrayerTimeItem>,
    nextPrayer: Pair<PrayerTimeItem, String>,
    hanafiAsr: Boolean,
    onToggleHanafi: (Boolean) -> Unit,
    onChangeCity: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
    ) {
        GoldScreenTopBar(
            title = "Namaz Timings",
            subtitle = city.displayFull
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Next Prayer Countdown Hero Card
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(
                            Brush.linearGradient(listOf(GoldContainer, CardDarkGrey, PureBlack))
                        )
                        .border(
                            1.2.dp,
                            Brush.linearGradient(listOf(GoldLight, GoldPrimary, GoldDark)),
                            RoundedCornerShape(22.dp)
                        )
                        .padding(20.dp)
                ) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally, modifier = Modifier.fillMaxWidth()) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.NotificationsActive,
                                contentDescription = null,
                                tint = GoldPrimary,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "NEXT PRAYER COUNTDOWN",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = GoldPrimary,
                                    letterSpacing = 1.6.sp,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${nextPrayer.first.name} • ${nextPrayer.first.formattedTime}",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                color = TextWhite,
                                fontFamily = DisplayFontFamily
                            )
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = nextPrayer.second,
                            style = MaterialTheme.typography.displayLarge.copy(
                                color = GoldLight,
                                letterSpacing = 2.sp,
                                fontSize = 40.sp
                            ),
                            modifier = Modifier.testTag("namaz_countdown_text")
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "${hijriDate.formatted}  •  $gregorianDate",
                            style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        GoldOutlinedButton(
                            text = "Change City (${city.name})",
                            onClick = onChangeCity,
                            leadingIcon = {
                                Icon(
                                    Icons.Default.LocationOn,
                                    contentDescription = null,
                                    modifier = Modifier.size(16.dp)
                                )
                            },
                            modifier = Modifier.testTag("namaz_change_city_button")
                        )
                    }
                }
            }

            // All 6 Prayer Times (Fajr, Sunrise, Dhuhr, Asr, Maghrib, Isha)
            items(prayers, key = { it.name }) { prayer ->
                PrayerTimeRow(prayer = prayer)
            }

            // Calculation Method Card (Karachi + Hanafi toggle)
            item {
                GoldCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = GoldBorderSubtle
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = "Hanafi Asr Calculation",
                                style = MaterialTheme.typography.titleMedium.copy(color = TextWhite)
                            )
                            Text(
                                text = "University of Islamic Sciences, Karachi (Pakistan standard)",
                                style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                            )
                        }
                        Switch(
                            checked = hanafiAsr,
                            onCheckedChange = onToggleHanafi,
                            colors = SwitchDefaults.colors(
                                checkedThumbColor = PureBlack,
                                checkedTrackColor = GoldPrimary,
                                uncheckedThumbColor = GoldLight,
                                uncheckedTrackColor = CardElevated
                            ),
                            modifier = Modifier.testTag("namaz_hanafi_switch")
                        )
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(12.dp)) }
        }
    }
}

@Composable
private fun PrayerTimeRow(prayer: PrayerTimeItem) {
    val icon: ImageVector = when (prayer.name) {
        "Fajr" -> Icons.Default.WbTwilight
        "Sunrise" -> Icons.Default.WbSunny
        "Dhuhr" -> Icons.Default.WbSunny
        "Asr" -> Icons.Default.WbSunny
        "Maghrib" -> Icons.Default.WbTwilight
        else -> Icons.Default.NightsStay
    }

    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .testTag("prayer_row_${prayer.name.lowercase()}"),
        shape = RoundedCornerShape(18.dp),
        color = if (prayer.isNext) GoldContainer else CardDarkGrey,
        border = BorderStroke(if (prayer.isNext) 1.5.dp else 1.dp, if (prayer.isNext) GoldPrimary else GoldBorderSubtle)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .clip(CircleShape)
                    .background(if (prayer.isNext) GoldPrimary else CardElevated)
                    .border(1.dp, if (prayer.isNext) GoldLight else GoldBorder, CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = prayer.name,
                    tint = if (prayer.isNext) PureBlack else GoldPrimary,
                    modifier = Modifier.size(22.dp)
                )
            }

            Spacer(modifier = Modifier.width(14.dp))

            Column(modifier = Modifier.weight(1f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Text(
                        text = prayer.name,
                        style = MaterialTheme.typography.titleMedium.copy(
                            color = if (prayer.isNext) GoldLight else TextWhite,
                            fontWeight = FontWeight.Bold
                        )
                    )
                    if (prayer.isNext) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            shape = RoundedCornerShape(6.dp),
                            color = GoldPrimary
                        ) {
                            Text(
                                text = "NEXT",
                                style = MaterialTheme.typography.labelSmall.copy(
                                    color = PureBlack,
                                    fontWeight = FontWeight.Bold
                                ),
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = prayer.arabicName,
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontFamily = ArabicFontFamily,
                            color = TextMuted,
                            fontSize = 14.sp
                        )
                    )
                    Text(
                        text = "•  ${prayer.urduName}",
                        style = MaterialTheme.typography.bodySmall.copy(
                            fontFamily = UrduFontFamily,
                            color = TextMuted,
                            fontSize = 13.sp
                        )
                    )
                }
            }

            Text(
                text = prayer.formattedTime,
                style = MaterialTheme.typography.titleLarge.copy(
                    color = if (prayer.isNext) GoldPrimary else TextIvory,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}
