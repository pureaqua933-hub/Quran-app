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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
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
import com.example.data.AcademyAndPlansData
import com.example.data.SubscriptionPlan
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.GoldScreenTopBar
import com.example.ui.theme.CardDarkGrey
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.GoldBorder
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldDark
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.PureBlack
import com.example.ui.theme.TextIvory
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextWhite

@Composable
fun SubscriptionPlansScreen(
    onSubscribe: (SubscriptionPlan) -> Unit,
    onBack: () -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
    ) {
        GoldScreenTopBar(
            title = "Subscription Plans",
            subtitle = "Support Quran Pak & unlock full access",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "Choose Your Plan",
                        style = MaterialTheme.typography.headlineLarge.copy(
                            color = GoldLight,
                            fontFamily = DisplayFontFamily
                        )
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "Simple, transparent pricing with JazzCash, Easypaisa, Pakistan Bank Transfer & International payments.",
                        style = MaterialTheme.typography.bodyMedium.copy(color = TextMuted),
                        textAlign = TextAlign.Center
                    )
                }
            }

            items(AcademyAndPlansData.plans, key = { it.id }) { plan ->
                val isFeatured = plan.id == "teacher"
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(22.dp))
                        .background(
                            if (isFeatured) {
                                Brush.verticalGradient(listOf(GoldContainer, CardDarkGrey))
                            } else {
                                Brush.verticalGradient(listOf(CardDarkGrey, CardDarkGrey))
                            }
                        )
                        .border(
                            width = if (isFeatured) 1.5.dp else 1.dp,
                            brush = if (isFeatured) {
                                Brush.linearGradient(listOf(GoldLight, GoldPrimary, GoldDark))
                            } else {
                                Brush.linearGradient(listOf(GoldBorder, GoldBorder))
                            },
                            shape = RoundedCornerShape(22.dp)
                        )
                        .padding(20.dp)
                        .testTag("plan_card_${plan.id}")
                ) {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Star,
                                    contentDescription = null,
                                    tint = GoldPrimary,
                                    modifier = Modifier.size(22.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = plan.name,
                                    style = MaterialTheme.typography.headlineMedium.copy(
                                        color = GoldLight,
                                        fontFamily = DisplayFontFamily
                                    )
                                )
                            }

                            if (!plan.badge.isNullOrBlank()) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = GoldPrimary
                                ) {
                                    Text(
                                        text = plan.badge,
                                        style = MaterialTheme.typography.labelSmall.copy(
                                            color = PureBlack,
                                            fontWeight = FontWeight.Bold
                                        ),
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }

                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = plan.price,
                                style = MaterialTheme.typography.displayLarge.copy(
                                    color = TextWhite,
                                    fontSize = 42.sp
                                )
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = plan.billingCycle,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    color = GoldPrimary
                                ),
                                modifier = Modifier.padding(bottom = 8.dp)
                            )
                        }

                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            plan.features.forEach { feature ->
                                Row(verticalAlignment = Alignment.Top) {
                                    Icon(
                                        imageVector = Icons.Default.CheckCircle,
                                        contentDescription = null,
                                        tint = GoldPrimary,
                                        modifier = Modifier
                                            .size(18.dp)
                                            .padding(top = 2.dp)
                                    )
                                    Spacer(modifier = Modifier.width(10.dp))
                                    Text(
                                        text = feature,
                                        style = MaterialTheme.typography.bodyMedium.copy(color = TextIvory)
                                    )
                                }
                            }
                        }

                        Spacer(modifier = Modifier.height(4.dp))

                        GoldPrimaryButton(
                            text = "Subscribe",
                            onClick = { onSubscribe(plan) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("subscribe_button_${plan.id}")
                        )
                    }
                }
            }

            item {
                Text(
                    text = "After clicking Subscribe, you will choose JazzCash / Easypaisa, Bank Transfer (UBL), or International Payment and confirm via WhatsApp.",
                    style = MaterialTheme.typography.bodySmall.copy(color = TextMuted),
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
    }
}
