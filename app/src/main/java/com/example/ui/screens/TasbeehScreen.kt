package com.example.ui.screens

import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.AcademyAndPlansData
import com.example.data.TasbeehState
import com.example.ui.components.GoldCard
import com.example.ui.components.GoldOutlinedButton
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.GoldScreenTopBar
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.CardDarkGrey
import com.example.ui.theme.CardElevated
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldDark
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.PureBlack
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextWhite
import com.example.ui.theme.UrduFontFamily
import kotlinx.coroutines.delay

@Composable
fun TasbeehScreen(
    state: TasbeehState,
    onIncrement: () -> Unit,
    onReset: () -> Unit,
    onTargetSelected: (Int) -> Unit,
    onDhikrSelected: (Int) -> Unit,
    onBack: () -> Unit
) {
    val haptic = LocalHapticFeedback.current
    var showResetDialog by remember { mutableStateOf(false) }
    var pulse by remember { mutableStateOf(false) }

    val activeDhikr = AcademyAndPlansData.dhikrOptions[state.selectedDhikrIndex]
    val progress = (state.count.toFloat() / state.target.coerceAtLeast(1)).coerceIn(0f, 1f)
    val animatedProgress by animateFloatAsState(
        targetValue = progress,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "tasbeeh_progress"
    )
    val animatedScale by animateFloatAsState(
        targetValue = if (pulse) 0.94f else 1f,
        animationSpec = spring(dampingRatio = 0.55f, stiffness = Spring.StiffnessMedium),
        label = "tasbeeh_scale"
    )

    LaunchedEffect(pulse) {
        if (pulse) {
            delay(100)
            pulse = false
        }
    }

    val doTap = {
        haptic.performHapticFeedback(HapticFeedbackType.TextHandleMove)
        pulse = true
        onIncrement()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
    ) {
        GoldScreenTopBar(
            title = "Tasbeeh Counter",
            subtitle = "Auto-saved • Lifetime total: ${state.lifetimeCount}",
            onBack = onBack
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .navigationBarsPadding()
                .padding(horizontal = 18.dp, vertical = 14.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Dhikr selector chips
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState()),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                AcademyAndPlansData.dhikrOptions.forEachIndexed { idx, dhikr ->
                    val selected = idx == state.selectedDhikrIndex
                    FilterChip(
                        selected = selected,
                        onClick = { onDhikrSelected(idx) },
                        label = { Text(dhikr.title) },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = GoldPrimary,
                            selectedLabelColor = PureBlack,
                            containerColor = CardDarkGrey,
                            labelColor = TextMuted
                        ),
                        border = FilterChipDefaults.filterChipBorder(
                            enabled = true,
                            selected = selected,
                            borderColor = GoldBorderSubtle,
                            selectedBorderColor = GoldPrimary
                        )
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))

            // Selected Dhikr Display Card
            GoldCard(modifier = Modifier.fillMaxWidth()) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 14.dp, horizontal = 16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = activeDhikr.arabic,
                        style = MaterialTheme.typography.headlineMedium.copy(
                            fontFamily = ArabicFontFamily,
                            color = GoldLight,
                            fontSize = 28.sp
                        ),
                        textAlign = TextAlign.Center
                    )
                    Text(
                        text = activeDhikr.urduMeaning,
                        style = MaterialTheme.typography.bodyMedium.copy(
                            fontFamily = UrduFontFamily,
                            color = TextMuted,
                            fontSize = 16.sp
                        ),
                        textAlign = TextAlign.Center
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            // Targets 100 / 500 / 1000
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                listOf(100, 500, 1000).forEach { target ->
                    val selected = state.target == target
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .clickable { onTargetSelected(target) }
                            .testTag("tasbeeh_target_$target"),
                        shape = RoundedCornerShape(14.dp),
                        color = if (selected) GoldPrimary else CardDarkGrey,
                        border = BorderStroke(1.dp, if (selected) GoldLight else GoldBorderSubtle)
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            Text(
                                text = "Target $target",
                                style = MaterialTheme.typography.labelLarge.copy(
                                    color = if (selected) PureBlack else GoldLight,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(26.dp))

            // Big Golden Circle Counter
            Box(
                modifier = Modifier
                    .size(256.dp)
                    .scale(animatedScale)
                    .clip(CircleShape)
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null,
                        onClick = doTap
                    )
                    .testTag("tasbeeh_big_circle"),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val stroke = 14.dp.toPx()
                    val inset = stroke / 2f + 8.dp.toPx()
                    val arcSize = Size(size.width - inset * 2, size.height - inset * 2)
                    val topLeft = Offset(inset, inset)

                    // Inner radial glow fill
                    drawCircle(
                        brush = Brush.radialGradient(
                            listOf(
                                if (state.count >= state.target) EmeraldAccent.copy(alpha = 0.28f)
                                else GoldContainer,
                                CardDarkGrey,
                                PureBlack
                            )
                        )
                    )

                    // Background track ring
                    drawArc(
                        color = CardElevated,
                        startAngle = 0f,
                        sweepAngle = 360f,
                        useCenter = false,
                        topLeft = topLeft,
                        size = arcSize,
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )

                    // Golden progress arc
                    drawArc(
                        brush = Brush.sweepGradient(
                            listOf(GoldDark, GoldPrimary, GoldLight, GoldPrimary, GoldDark)
                        ),
                        startAngle = -90f,
                        sweepAngle = animatedProgress * 360f,
                        useCenter = false,
                        topLeft = topLeft,
                        size = arcSize,
                        style = Stroke(width = stroke, cap = StrokeCap.Round)
                    )
                }

                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = state.count.toString(),
                        style = MaterialTheme.typography.displayLarge.copy(
                            color = GoldLight,
                            fontSize = 62.sp,
                            fontFamily = DisplayFontFamily
                        ),
                        modifier = Modifier.testTag("tasbeeh_count_text")
                    )
                    Text(
                        text = "/ ${state.target}",
                        style = MaterialTheme.typography.titleMedium.copy(color = TextMuted)
                    )
                    if (state.count >= state.target) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = "Target Complete! MashAllah",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = EmeraldAccent,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    } else {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Tap to count",
                            style = MaterialTheme.typography.labelSmall.copy(color = GoldPrimary)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(28.dp))

            // Explicit +1 and Reset Buttons
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                GoldOutlinedButton(
                    text = "Reset",
                    onClick = { showResetDialog = true },
                    leadingIcon = {
                        Icon(Icons.Default.Refresh, contentDescription = null, modifier = Modifier.size(18.dp))
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(54.dp)
                        .testTag("tasbeeh_reset_button")
                )

                GoldPrimaryButton(
                    text = "+1 Count",
                    onClick = doTap,
                    leadingIcon = {
                        Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(20.dp))
                    },
                    modifier = Modifier
                        .weight(1.6f)
                        .height(54.dp)
                        .testTag("tasbeeh_plus_one_button")
                )
            }

            Spacer(modifier = Modifier.height(14.dp))
            Text(
                text = "Your count is saved automatically on this device.",
                style = MaterialTheme.typography.bodySmall.copy(color = TextMuted),
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
        }
    }

    if (showResetDialog) {
        AlertDialog(
            onDismissRequest = { showResetDialog = false },
            containerColor = CardDarkGrey,
            titleContentColor = GoldPrimary,
            textContentColor = TextWhite,
            title = { Text("Reset Tasbeeh Count?") },
            text = { Text("This will reset your current count (${state.count}) back to 0. Your lifetime total (${state.lifetimeCount}) will remain saved.") },
            confirmButton = {
                TextButton(onClick = {
                    onReset()
                    showResetDialog = false
                }) {
                    Text("Reset", color = GoldPrimary, fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showResetDialog = false }) {
                    Text("Cancel", color = TextMuted)
                }
            }
        )
    }
}
