package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.PhoneAndroid
import androidx.compose.material.icons.filled.Public
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.TabRowDefaults
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.AppPaymentConfig
import com.example.data.SubscriptionPlan
import com.example.ui.components.GoldCard
import com.example.ui.components.GoldOutlinedButton
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.GoldScreenTopBar
import com.example.ui.theme.CardDarkGrey
import com.example.ui.theme.CardElevated
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.GoldBorder
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.PureBlack
import com.example.ui.theme.TextIvory
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextWhite
import com.example.ui.theme.UrduFontFamily
import com.example.util.DeviceActions

@Composable
fun PaymentScreen(
    plan: SubscriptionPlan,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var selectedTab by remember { mutableIntStateOf(0) }
    val tabs = listOf("JazzCash / Easy", "Bank Pakistan", "International")

    val proofMessage = remember(plan, selectedTab) {
        val method = when (selectedTab) {
            0 -> "JazzCash / Easypaisa Pakistan"
            1 -> "Bank Transfer Pakistan (UBL)"
            else -> "International Payment (Wise / Remitly / Bank)"
        }
        "Assalam-o-Alaikum! I have paid for the Quran Pak ${plan.name} (${plan.price} ${plan.billingCycle}) via $method. Please verify my payment screenshot."
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
    ) {
        GoldScreenTopBar(
            title = "Payment Details",
            subtitle = "${plan.name} • ${plan.price} ${plan.billingCycle}",
            onBack = onBack
        )

        // 3 Payment Tabs
        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = CardDarkGrey,
            contentColor = GoldPrimary,
            indicator = { tabPositions ->
                TabRowDefaults.SecondaryIndicator(
                    modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTab]),
                    height = 3.dp,
                    color = GoldPrimary
                )
            }
        ) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = {
                        Text(
                            text = title,
                            style = MaterialTheme.typography.labelMedium.copy(
                                fontWeight = if (selectedTab == index) FontWeight.Bold else FontWeight.Medium,
                                color = if (selectedTab == index) GoldLight else TextMuted
                            ),
                            maxLines = 1
                        )
                    },
                    modifier = Modifier.testTag("payment_tab_$index")
                )
            }
        }

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Selected Plan Summary Banner
            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(18.dp),
                color = GoldContainer,
                border = BorderStroke(1.dp, GoldPrimary)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(16.dp),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = "SELECTED PLAN",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = GoldPrimary,
                                letterSpacing = 1.2.sp
                            )
                        )
                        Text(
                            text = plan.name,
                            style = MaterialTheme.typography.titleLarge.copy(
                                color = TextWhite,
                                fontFamily = DisplayFontFamily
                            )
                        )
                    }
                    Text(
                        text = "${plan.price} ${plan.billingCycle}",
                        style = MaterialTheme.typography.titleLarge.copy(
                            color = GoldLight,
                            fontWeight = FontWeight.Bold
                        )
                    )
                }
            }

            when (selectedTab) {
                // Tab 1: JazzCash / Easypaisa Pakistan
                0 -> {
                    GoldCard(
                        modifier = Modifier.fillMaxWidth(),
                        borderColor = GoldBorder
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(14.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.PhoneAndroid,
                                    contentDescription = null,
                                    tint = GoldPrimary,
                                    modifier = Modifier.size(26.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "JazzCash / Easypaisa",
                                    style = MaterialTheme.typography.titleLarge.copy(color = GoldLight)
                                )
                            }

                            CopyableDetailRow(
                                label = "Account Title",
                                value = AppPaymentConfig.WALLET_ACCOUNT_TITLE,
                                onCopy = {
                                    DeviceActions.copyToClipboard(
                                        context,
                                        "Account Title",
                                        AppPaymentConfig.WALLET_ACCOUNT_TITLE
                                    )
                                },
                                copyTestTag = "copy_wallet_title_button"
                            )

                            CopyableDetailRow(
                                label = "JazzCash Number",
                                value = AppPaymentConfig.JAZZCASH_NUMBER,
                                onCopy = {
                                    DeviceActions.copyToClipboard(
                                        context,
                                        "JazzCash Number",
                                        AppPaymentConfig.JAZZCASH_NUMBER
                                    )
                                },
                                copyTestTag = "copy_jazzcash_button"
                            )

                            CopyableDetailRow(
                                label = "Easypaisa Number",
                                value = AppPaymentConfig.EASYPAISA_NUMBER,
                                onCopy = {
                                    DeviceActions.copyToClipboard(
                                        context,
                                        "Easypaisa Number",
                                        AppPaymentConfig.EASYPAISA_NUMBER
                                    )
                                },
                                copyTestTag = "copy_easypaisa_button"
                            )

                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = CardElevated,
                                border = BorderStroke(1.dp, GoldBorderSubtle),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Column(modifier = Modifier.padding(14.dp)) {
                                    Text(
                                        text = stringResource(R.string.whatsapp_proof_instruction),
                                        style = MaterialTheme.typography.titleSmall.copy(
                                            color = GoldLight,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = "WhatsApp: ${AppPaymentConfig.WHATSAPP_DISPLAY_NUMBER}",
                                        style = MaterialTheme.typography.bodySmall.copy(
                                            color = TextIvory,
                                            fontFamily = UrduFontFamily
                                        ),
                                        textAlign = TextAlign.Center,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                            }

                            GoldPrimaryButton(
                                text = "Open WhatsApp (${AppPaymentConfig.WHATSAPP_DISPLAY_NUMBER})",
                                onClick = { DeviceActions.openWhatsApp(context, proofMessage) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("jazzcash_whatsapp_button"),
                                leadingIcon = {
                                    Icon(Icons.Default.Chat, contentDescription = null, modifier = Modifier.size(20.dp))
                                }
                            )
                        }
                    }
                }

                // Tab 2: Bank Transfer Pakistan
                1 -> {
                    GoldCard(
                        modifier = Modifier.fillMaxWidth(),
                        borderColor = GoldBorder
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.AccountBalance,
                                    contentDescription = null,
                                    tint = GoldPrimary,
                                    modifier = Modifier.size(26.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "Bank Transfer",
                                    style = MaterialTheme.typography.titleLarge.copy(color = GoldLight)
                                )
                            }

                            DetailRowStatic(label = "Bank Name", value = AppPaymentConfig.BANK_NAME)

                            CopyableDetailRow(
                                label = "Account Title",
                                value = AppPaymentConfig.ACCOUNT_TITLE,
                                onCopy = {
                                    DeviceActions.copyToClipboard(
                                        context,
                                        "Account Title",
                                        AppPaymentConfig.ACCOUNT_TITLE
                                    )
                                }
                            )

                            CopyableDetailRow(
                                label = "Account Number",
                                value = AppPaymentConfig.ACCOUNT_NUMBER,
                                onCopy = {
                                    DeviceActions.copyToClipboard(
                                        context,
                                        "Account Number",
                                        AppPaymentConfig.ACCOUNT_NUMBER
                                    )
                                },
                                copyTestTag = "copy_account_number_button"
                            )

                            CopyableDetailRow(
                                label = "IBAN",
                                value = AppPaymentConfig.IBAN,
                                onCopy = {
                                    DeviceActions.copyToClipboard(
                                        context,
                                        "IBAN",
                                        AppPaymentConfig.IBAN
                                    )
                                },
                                copyTestTag = "copy_iban_button"
                            )

                            Text(
                                text = stringResource(R.string.whatsapp_proof_instruction),
                                style = MaterialTheme.typography.bodySmall.copy(color = GoldLight),
                                textAlign = TextAlign.Center,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(top = 4.dp)
                            )

                            GoldPrimaryButton(
                                text = stringResource(R.string.i_have_paid_cta),
                                onClick = { DeviceActions.openWhatsApp(context, proofMessage) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("bank_whatsapp_proof_button"),
                                leadingIcon = {
                                    Icon(Icons.Default.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                                }
                            )
                        }
                    }
                }

                // Tab 3: International Payment
                else -> {
                    GoldCard(
                        modifier = Modifier.fillMaxWidth(),
                        borderColor = GoldBorder
                    ) {
                        Column(
                            modifier = Modifier.padding(18.dp),
                            verticalArrangement = Arrangement.spacedBy(12.dp)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    Icons.Default.Public,
                                    contentDescription = null,
                                    tint = GoldPrimary,
                                    modifier = Modifier.size(26.dp)
                                )
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = "International Payment",
                                    style = MaterialTheme.typography.titleLarge.copy(color = GoldLight)
                                )
                            }

                            Surface(
                                shape = RoundedCornerShape(12.dp),
                                color = CardElevated,
                                border = BorderStroke(1.dp, GoldBorderSubtle),
                                modifier = Modifier.fillMaxWidth()
                            ) {
                                Text(
                                    text = stringResource(R.string.international_payment_note),
                                    style = MaterialTheme.typography.titleSmall.copy(
                                        color = GoldLight,
                                        fontWeight = FontWeight.SemiBold
                                    ),
                                    modifier = Modifier.padding(12.dp),
                                    textAlign = TextAlign.Center
                                )
                            }

                            DetailRowStatic(label = "Bank Name", value = AppPaymentConfig.BANK_NAME)

                            CopyableDetailRow(
                                label = "Account Title",
                                value = AppPaymentConfig.ACCOUNT_TITLE,
                                onCopy = {
                                    DeviceActions.copyToClipboard(
                                        context,
                                        "Account Title",
                                        AppPaymentConfig.ACCOUNT_TITLE
                                    )
                                }
                            )

                            CopyableDetailRow(
                                label = "Account Number",
                                value = AppPaymentConfig.ACCOUNT_NUMBER,
                                onCopy = {
                                    DeviceActions.copyToClipboard(
                                        context,
                                        "Account Number",
                                        AppPaymentConfig.ACCOUNT_NUMBER
                                    )
                                }
                            )

                            CopyableDetailRow(
                                label = "SWIFT Code",
                                value = AppPaymentConfig.SWIFT_NOTE,
                                copyLabel = "WhatsApp",
                                onCopy = {
                                    DeviceActions.openWhatsApp(
                                        context,
                                        "Assalam-o-Alaikum! Please send your UBL SWIFT Code and IBAN for international payment (${plan.name})."
                                    )
                                },
                                copyTestTag = "request_swift_button"
                            )

                            CopyableDetailRow(
                                label = "IBAN",
                                value = AppPaymentConfig.IBAN,
                                onCopy = {
                                    DeviceActions.copyToClipboard(
                                        context,
                                        "IBAN",
                                        AppPaymentConfig.IBAN
                                    )
                                },
                                copyTestTag = "copy_intl_iban_button"
                            )

                            Spacer(modifier = Modifier.height(2.dp))

                            GoldPrimaryButton(
                                text = stringResource(R.string.i_have_paid_cta),
                                onClick = { DeviceActions.openWhatsApp(context, proofMessage) },
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("intl_whatsapp_proof_button"),
                                leadingIcon = {
                                    Icon(Icons.Default.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                                }
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(8.dp))
        }
    }
}

@Composable
private fun DetailRowStatic(
    label: String,
    value: String
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = CardElevated,
        border = BorderStroke(1.dp, GoldBorderSubtle)
    ) {
        Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)) {
            Text(
                text = label.uppercase(),
                style = MaterialTheme.typography.labelSmall.copy(
                    color = GoldPrimary,
                    letterSpacing = 0.8.sp
                )
            )
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = value,
                style = MaterialTheme.typography.titleMedium.copy(
                    color = TextWhite,
                    fontWeight = FontWeight.Bold
                )
            )
        }
    }
}

@Composable
private fun CopyableDetailRow(
    label: String,
    value: String,
    onCopy: () -> Unit,
    copyLabel: String = "COPY",
    copyTestTag: String? = null
) {
    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = CardElevated,
        border = BorderStroke(1.dp, GoldBorderSubtle)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 14.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label.uppercase(),
                    style = MaterialTheme.typography.labelSmall.copy(
                        color = GoldPrimary,
                        letterSpacing = 0.8.sp
                    )
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = value,
                    style = MaterialTheme.typography.titleMedium.copy(
                        color = TextWhite,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
            Spacer(modifier = Modifier.width(8.dp))
            GoldOutlinedButton(
                text = copyLabel,
                onClick = onCopy,
                leadingIcon = {
                    Icon(
                        imageVector = if (copyLabel == "COPY") Icons.Default.ContentCopy else Icons.Default.Chat,
                        contentDescription = copyLabel,
                        modifier = Modifier.size(15.dp)
                    )
                },
                modifier = if (copyTestTag != null) Modifier.testTag(copyTestTag) else Modifier
            )
        }
    }
}
