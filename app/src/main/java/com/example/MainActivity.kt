package com.example

import android.graphics.Color
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.SystemBarStyle
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.Crossfade
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.automirrored.outlined.MenuBook
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.outlined.AccessTime
import androidx.compose.material.icons.outlined.Explore
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Menu
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.AppDestination
import com.example.ui.MainTab
import com.example.ui.QuranPakViewModel
import com.example.ui.components.CitySelectorSheet
import com.example.ui.components.QuranPakSplashScreen
import com.example.ui.screens.BasriAcademyScreen
import com.example.ui.screens.DuainScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.MoreScreen
import com.example.ui.screens.NamazScreen
import com.example.ui.screens.PaymentScreen
import com.example.ui.screens.QiblaScreen
import com.example.ui.screens.QuranListScreen
import com.example.ui.screens.SubscriptionPlansScreen
import com.example.ui.screens.SurahDetailScreen
import com.example.ui.screens.TasbeehScreen
import com.example.ui.theme.CardDarkGrey
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.PureBlack
import com.example.ui.theme.QuranPakTheme
import com.example.ui.theme.TextMuted
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge(
            statusBarStyle = SystemBarStyle.dark(Color.BLACK),
            navigationBarStyle = SystemBarStyle.dark(Color.BLACK)
        )
        setContent {
            QuranPakTheme {
                QuranPakRoot()
            }
        }
    }
}

@Composable
private fun QuranPakRoot(viewModel: QuranPakViewModel = viewModel()) {
    var showSplash by remember { mutableStateOf(true) }
    LaunchedEffect(Unit) {
        delay(1250L)
        showSplash = false
    }

    Crossfade(
        targetState = showSplash,
        animationSpec = tween(420),
        label = "splash_crossfade"
    ) { splash ->
        if (splash) {
            QuranPakSplashScreen()
        } else {
            QuranPakAppShell(viewModel)
        }
    }
}

@Composable
private fun QuranPakAppShell(viewModel: QuranPakViewModel) {
    val backStack by viewModel.backStack.collectAsStateWithLifecycle()
    val destination = backStack.lastOrNull() ?: AppDestination.Tab(MainTab.HOME)

    val city by viewModel.selectedCity.collectAsStateWithLifecycle()
    val hanafiAsr by viewModel.hanafiAsr.collectAsStateWithLifecycle()
    val showCitySheet by viewModel.showCitySheet.collectAsStateWithLifecycle()
    val gregorianDate by viewModel.gregorianDate.collectAsStateWithLifecycle()
    val hijriDate by viewModel.hijriDate.collectAsStateWithLifecycle()
    val prayers by viewModel.prayers.collectAsStateWithLifecycle()
    val nextPrayer by viewModel.nextPrayer.collectAsStateWithLifecycle()
    val lastReadSurah by viewModel.lastReadSurahNumber.collectAsStateWithLifecycle()
    val surahDetailState by viewModel.surahDetailState.collectAsStateWithLifecycle()
    val audioState by viewModel.audioState.collectAsStateWithLifecycle()
    val playingDuaId by viewModel.playingDuaId.collectAsStateWithLifecycle()
    val tasbeehState by viewModel.tasbeehState.collectAsStateWithLifecycle()
    val enrollments by viewModel.enrollments.collectAsStateWithLifecycle()

    val canNavigateBack = backStack.size > 1 ||
        (destination is AppDestination.Tab && destination.tab != MainTab.HOME)
    BackHandler(enabled = canNavigateBack) {
        viewModel.navigateBack()
    }

    val isTabDestination = destination is AppDestination.Tab
    val activeTab = (destination as? AppDestination.Tab)?.tab

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack),
        containerColor = PureBlack,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            if (isTabDestination && activeTab != null) {
                Column {
                    HorizontalDivider(color = GoldBorderSubtle, thickness = 0.8.dp)
                    NavigationBar(
                        containerColor = CardDarkGrey,
                        contentColor = GoldPrimary,
                        tonalElevation = 0.dp,
                        windowInsets = WindowInsets.navigationBars
                    ) {
                        MainTab.entries.forEach { tab ->
                            val selected = activeTab == tab
                            val icon = when (tab) {
                                MainTab.HOME -> if (selected) Icons.Filled.Home else Icons.Outlined.Home
                                MainTab.QURAN -> if (selected) Icons.AutoMirrored.Filled.MenuBook else Icons.AutoMirrored.Outlined.MenuBook
                                MainTab.NAMAZ -> if (selected) Icons.Filled.AccessTime else Icons.Outlined.AccessTime
                                MainTab.QIBLA -> if (selected) Icons.Filled.Explore else Icons.Outlined.Explore
                                MainTab.MORE -> if (selected) Icons.Filled.Menu else Icons.Outlined.Menu
                            }
                            NavigationBarItem(
                                selected = selected,
                                onClick = { viewModel.navigateToTab(tab) },
                                icon = {
                                    Icon(imageVector = icon, contentDescription = tab.label)
                                },
                                label = {
                                    Text(
                                        text = tab.label,
                                        fontSize = 11.sp,
                                        fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium,
                                        maxLines = 1
                                    )
                                },
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = GoldPrimary,
                                    selectedTextColor = GoldLight,
                                    indicatorColor = GoldContainer,
                                    unselectedIconColor = TextMuted,
                                    unselectedTextColor = TextMuted
                                ),
                                modifier = Modifier.testTag("bottom_nav_${tab.name.lowercase()}")
                            )
                        }
                    }
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(PureBlack)
        ) {
            AnimatedContent(
                targetState = destination,
                transitionSpec = {
                    fadeIn(animationSpec = tween(220)) togetherWith fadeOut(animationSpec = tween(180))
                },
                label = "destination_transition"
            ) { dest ->
                when (dest) {
                    is AppDestination.Tab -> when (dest.tab) {
                        MainTab.HOME -> HomeScreen(
                            city = city,
                            gregorianDate = gregorianDate,
                            hijriDate = hijriDate,
                            nextPrayer = nextPrayer,
                            lastReadSurahNumber = lastReadSurah,
                            onChangeCity = viewModel::openCitySelector,
                            onNavigateTab = viewModel::navigateToTab,
                            onNavigate = viewModel::navigateTo
                        )
                        MainTab.QURAN -> QuranListScreen(
                            lastReadSurahNumber = lastReadSurah,
                            onSurahClick = { surah ->
                                viewModel.navigateTo(AppDestination.SurahDetail(surah.number))
                            }
                        )
                        MainTab.NAMAZ -> NamazScreen(
                            city = city,
                            gregorianDate = gregorianDate,
                            hijriDate = hijriDate,
                            prayers = prayers,
                            nextPrayer = nextPrayer,
                            hanafiAsr = hanafiAsr,
                            onToggleHanafi = viewModel::toggleHanafiAsr,
                            onChangeCity = viewModel::openCitySelector
                        )
                        MainTab.QIBLA -> QiblaScreen(
                            city = city,
                            onChangeCity = viewModel::openCitySelector
                        )
                        MainTab.MORE -> MoreScreen(
                            city = city,
                            onChangeCity = viewModel::openCitySelector,
                            onNavigate = viewModel::navigateTo
                        )
                    }

                    is AppDestination.SurahDetail -> SurahDetailScreen(
                        surahNumber = dest.surahNumber,
                        uiState = surahDetailState,
                        audioState = audioState,
                        onBack = { viewModel.navigateBack() },
                        onRetry = { viewModel.loadSurah(dest.surahNumber) },
                        onToggleAudio = { viewModel.toggleSurahAudio(dest.surahNumber) },
                        onSeekAudio = viewModel::seekSurahAudio
                    )

                    AppDestination.Duain -> DuainScreen(
                        playingDuaId = playingDuaId,
                        onTogglePlayDua = { dua ->
                            viewModel.duaSpeaker.toggleSpeak(dua.id, dua.arabic, dua.englishMeaning)
                        },
                        onBack = { viewModel.navigateBack() }
                    )

                    AppDestination.Tasbeeh -> TasbeehScreen(
                        state = tasbeehState,
                        onIncrement = viewModel::incrementTasbeeh,
                        onReset = viewModel::resetTasbeeh,
                        onTargetSelected = viewModel::setTasbeehTarget,
                        onDhikrSelected = viewModel::selectDhikr,
                        onBack = { viewModel.navigateBack() }
                    )

                    AppDestination.BasriAcademy -> BasriAcademyScreen(
                        enrollments = enrollments,
                        onSubmitEnrollment = viewModel::submitEnrollment,
                        onOpenPlans = { viewModel.navigateTo(AppDestination.SubscriptionPlans) },
                        onBack = { viewModel.navigateBack() }
                    )

                    AppDestination.SubscriptionPlans -> SubscriptionPlansScreen(
                        onSubscribe = { plan -> viewModel.navigateTo(AppDestination.Payment(plan)) },
                        onBack = { viewModel.navigateBack() }
                    )

                    is AppDestination.Payment -> PaymentScreen(
                        plan = dest.plan,
                        onBack = { viewModel.navigateBack() }
                    )
                }
            }
        }
    }

    if (showCitySheet) {
        CitySelectorSheet(
            selectedCity = city,
            onCitySelected = viewModel::selectCity,
            onDismiss = viewModel::dismissCitySelector
        )
    }
}
