package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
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
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.InstallMobile
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.School
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AcademyAndPlansData
import com.example.data.AppPaymentConfig
import com.example.data.CityInfo
import com.example.ui.AppDestination
import com.example.ui.components.GoldScreenTopBar
import com.example.ui.theme.CardDarkGrey
import com.example.ui.theme.GoldBorder
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.PureBlack
import com.example.ui.theme.TextIvory
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextWhite
import com.example.util.DeviceActions

@Composable
fun MoreScreen(
    city: CityInfo,
    onChangeCity: () -> Unit,
    onNavigate: (AppDestination) -> Unit
) {
    val context = LocalContext.current
    var showInstallGuide by remember { mutableStateOf(false) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
    ) {
        GoldScreenTopBar(
            title = "More",
            subtitle = "Duain, Tasbeeh, Basri Academy & Settings"
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                MoreSectionTitle("ISLAMIC ESSENTIALS")
            }
            item {
                MoreMenuRow(
                    title = "Daily Duain (24+)",
                    subtitle = "Masnoon Duain with Arabic, Urdu & Audio",
                    icon = Icons.Default.VolunteerActivism,
                    onClick = { onNavigate(AppDestination.Duain) },
                    testTag = "more_duain"
                )
            }
            item {
                MoreMenuRow(
                    title = "Tasbeeh Counter",
                    subtitle = "Digital golden counter with targets 100 / 500 / 1000",
                    icon = Icons.Default.RadioButtonChecked,
                    onClick = { onNavigate(AppDestination.Tasbeeh) },
                    testTag = "more_tasbeeh"
                )
            }

            item {
                Spacer(modifier = Modifier.height(6.dp))
                MoreSectionTitle("ACADEMY & SUBSCRIPTIONS")
            }
            item {
                MoreMenuRow(
                    title = "Basri Academy",
                    subtitle = "Courses, Teachers & Student Admission Form",
                    icon = Icons.Default.School,
                    onClick = { onNavigate(AppDestination.BasriAcademy) },
                    testTag = "more_academy"
                )
            }
            item {
                MoreMenuRow(
                    title = "Subscription Plans",
                    subtitle = "Student $1/Month • Teacher $5/Lifetime",
                    icon = Icons.Default.AutoAwesome,
                    onClick = { onNavigate(AppDestination.SubscriptionPlans) },
                    testTag = "more_plans"
                )
            }
            item {
                MoreMenuRow(
                    title = "Payment Details",
                    subtitle = "JazzCash, UBL Bank Transfer & International",
                    icon = Icons.Default.Payment,
                    onClick = { onNavigate(AppDestination.Payment(AcademyAndPlansData.plans.first())) },
                    testTag = "more_payment"
                )
            }

            item {
                Spacer(modifier = Modifier.height(6.dp))
                MoreSectionTitle("SETTINGS & SUPPORT")
            }
            item {
                MoreMenuRow(
                    title = "Change City",
                    subtitle = "Current: ${city.displayFull}",
                    icon = Icons.Default.LocationOn,
                    onClick = onChangeCity,
                    testTag = "more_change_city"
                )
            }
            item {
                MoreMenuRow(
                    title = "WhatsApp Support",
                    subtitle = "Contact Basri Academy (${AppPaymentConfig.WHATSAPP_DISPLAY_NUMBER})",
                    icon = Icons.Default.Chat,
                    onClick = {
                        DeviceActions.openWhatsApp(
                            context,
                            "Assalam-o-Alaikum! I am contacting you from the Quran Pak app."
                        )
                    },
                    testTag = "more_whatsapp_support"
                )
            }
            item {
                MoreMenuRow(
                    title = "Add to Home Screen Guide",
                    subtitle = "Keep Quran Pak pinned on Android & iPhone",
                    icon = Icons.Default.InstallMobile,
                    onClick = { showInstallGuide = true },
                    testTag = "more_install_guide"
                )
            }
            item {
                MoreMenuRow(
                    title = "Share Quran Pak",
                    subtitle = "Invite family & friends to read and learn",
                    icon = Icons.Default.Share,
                    onClick = {
                        DeviceActions.shareAppText(
                            context,
                            "Assalam-o-Alaikum! Check out Quran Pak — 114 Surahs with Urdu translation & audio, Namaz timings, Qibla compass, daily Duain, Tasbeeh counter, and Basri Academy."
                        )
                    },
                    testTag = "more_share"
                )
            }

            item {
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = "Quran Pak v1.0 • Default Location: Jhelum, Punjab, Pakistan",
                    style = MaterialTheme.typography.bodySmall.copy(color = TextMuted),
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
                Spacer(modifier = Modifier.height(14.dp))
            }
        }
    }

    if (showInstallGuide) {
        AlertDialog(
            onDismissRequest = { showInstallGuide = false },
            containerColor = CardDarkGrey,
            titleContentColor = GoldPrimary,
            textContentColor = TextIvory,
            title = { Text("Add to Home Screen") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = "Android: Quran Pak is already installed as a native app. Long-press the app icon to pin shortcuts to Quran or Namaz.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                    Text(
                        text = "iPhone / Safari (Web link): Open in Safari → Tap Share icon → Select \"Add to Home Screen\" → Tap \"Add\" for the full-screen Golden icon.",
                        style = MaterialTheme.typography.bodyMedium
                    )
                }
            },
            confirmButton = {
                TextButton(onClick = { showInstallGuide = false }) {
                    Text("Got It", color = GoldPrimary, fontWeight = FontWeight.Bold)
                }
            }
        )
    }
}

@Composable
private fun MoreSectionTitle(title: String) {
    Text(
        text = title,
        style = MaterialTheme.typography.labelMedium.copy(
            color = GoldPrimary,
            letterSpacing = 1.5.sp,
            fontWeight = FontWeight.Bold
        ),
        modifier = Modifier.padding(start = 4.dp, bottom = 2.dp)
    )
}

@Composable
private fun MoreMenuRow(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    testTag: String
) {
    Surface(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick)
            .testTag(testTag),
        shape = RoundedCornerShape(16.dp),
        color = CardDarkGrey,
        border = BorderStroke(1.dp, GoldBorderSubtle)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 14.dp),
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
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = GoldPrimary,
                    modifier = Modifier.size(22.dp)
                )
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = TextWhite,
                        fontWeight = FontWeight.Bold
                    )
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                )
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = GoldLight
            )
        }
    }
}
