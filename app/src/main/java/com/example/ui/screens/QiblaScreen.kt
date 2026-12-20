package com.example.ui.screens

import android.content.Context
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import androidx.compose.animation.core.Spring
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.data.CityInfo
import com.example.data.PrayerCalculator
import com.example.ui.components.GoldCard
import com.example.ui.components.GoldOutlinedButton
import com.example.ui.components.GoldScreenTopBar
import com.example.ui.theme.CardElevated
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.EmeraldAccent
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
import java.util.Locale
import kotlin.math.abs
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun QiblaScreen(
    city: CityInfo,
    onChangeCity: () -> Unit
) {
    val context = LocalContext.current
    val qiblaBearing = remember(city) {
        PrayerCalculator.calculateQiblaBearing(city.latitude, city.longitude).toFloat()
    }
    val distanceKm = remember(city) {
        PrayerCalculator.distanceToKaabaKm(city.latitude, city.longitude)
    }
    val cardinal = remember(qiblaBearing) {
        PrayerCalculator.bearingToCardinal(qiblaBearing.toDouble())
    }

    var sensorAzimuth by remember { mutableFloatStateOf(0f) }
    var hasLiveSensor by remember { mutableStateOf(false) }
    var manualOffset by remember { mutableFloatStateOf(0f) }

    // Listen to device orientation sensor WITHOUT requesting any location permission
    DisposableEffect(context) {
        val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val rotationSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)
        val accelSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ACCELEROMETER)
        val magSensor = sensorManager.getDefaultSensor(Sensor.TYPE_MAGNETIC_FIELD)

        val gravity = FloatArray(3)
        val geomagnetic = FloatArray(3)
        var hasGravity = false
        var hasMag = false

        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent?) {
                event ?: return
                val rotationMatrix = FloatArray(9)
                val orientation = FloatArray(3)
                when (event.sensor.type) {
                    Sensor.TYPE_ROTATION_VECTOR -> {
                        SensorManager.getRotationMatrixFromVector(rotationMatrix, event.values)
                        SensorManager.getOrientation(rotationMatrix, orientation)
                        val deg = ((Math.toDegrees(orientation[0].toDouble()) + 360.0) % 360.0).toFloat()
                        sensorAzimuth = deg
                        hasLiveSensor = true
                    }
                    Sensor.TYPE_ACCELEROMETER -> {
                        System.arraycopy(event.values, 0, gravity, 0, 3)
                        hasGravity = true
                    }
                    Sensor.TYPE_MAGNETIC_FIELD -> {
                        System.arraycopy(event.values, 0, geomagnetic, 0, 3)
                        hasMag = true
                    }
                }
                if (event.sensor.type != Sensor.TYPE_ROTATION_VECTOR && hasGravity && hasMag) {
                    if (SensorManager.getRotationMatrix(rotationMatrix, null, gravity, geomagnetic)) {
                        SensorManager.getOrientation(rotationMatrix, orientation)
                        val deg = ((Math.toDegrees(orientation[0].toDouble()) + 360.0) % 360.0).toFloat()
                        sensorAzimuth = deg
                        hasLiveSensor = true
                    }
                }
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
        }

        if (rotationSensor != null) {
            sensorManager.registerListener(listener, rotationSensor, SensorManager.SENSOR_DELAY_UI)
        } else {
            if (accelSensor != null) sensorManager.registerListener(listener, accelSensor, SensorManager.SENSOR_DELAY_UI)
            if (magSensor != null) sensorManager.registerListener(listener, magSensor, SensorManager.SENSOR_DELAY_UI)
        }

        onDispose {
            sensorManager.unregisterListener(listener)
        }
    }

    val effectiveAzimuth = if (hasLiveSensor) sensorAzimuth else manualOffset
    val animatedAzimuth by animateFloatAsState(
        targetValue = effectiveAzimuth,
        animationSpec = spring(stiffness = Spring.StiffnessLow),
        label = "qibla_azimuth"
    )
    val relativeAngle = ((qiblaBearing - animatedAzimuth + 360f) % 360f)
    val diffFromQibla = minOf(relativeAngle, 360f - relativeAngle)
    val isAligned = abs(diffFromQibla) <= 6f

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
    ) {
        GoldScreenTopBar(
            title = "Qibla Compass",
            subtitle = "${city.displayFull} • No GPS popup"
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Bearing Info Pill
            Surface(
                shape = RoundedCornerShape(18.dp),
                color = if (isAligned) EmeraldAccent.copy(alpha = 0.2f) else GoldContainer,
                border = BorderStroke(1.dp, if (isAligned) EmeraldAccent else GoldPrimary),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column {
                        Text(
                            text = if (isAligned) "ALIGNED WITH QIBLA" else "QIBLA DIRECTION",
                            style = MaterialTheme.typography.labelSmall.copy(
                                color = if (isAligned) Color(0xFF6EF0A5) else GoldPrimary,
                                letterSpacing = 1.2.sp,
                                fontWeight = FontWeight.Bold
                            )
                        )
                        Text(
                            text = String.format(Locale.ENGLISH, "%.1f° %s", qiblaBearing, cardinal),
                            style = MaterialTheme.typography.headlineMedium.copy(
                                color = TextWhite,
                                fontFamily = DisplayFontFamily
                            ),
                            modifier = Modifier.testTag("qibla_bearing_text")
                        )
                    }

                    Column(horizontalAlignment = Alignment.End) {
                        Text(
                            text = "DISTANCE TO KAABA",
                            style = MaterialTheme.typography.labelSmall.copy(color = TextMuted)
                        )
                        Text(
                            text = "$distanceKm km",
                            style = MaterialTheme.typography.titleMedium.copy(
                                color = GoldLight,
                                fontWeight = FontWeight.Bold
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(22.dp))

            // Luxury Golden Compass Dial
            Box(
                modifier = Modifier
                    .fillMaxWidth(0.86f)
                    .aspectRatio(1f)
                    .clip(CircleShape)
                    .background(
                        Brush.radialGradient(
                            listOf(GoldContainer.copy(alpha = 0.35f), PureBlack)
                        )
                    )
                    .border(
                        2.dp,
                        if (isAligned) EmeraldAccent else GoldPrimary,
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Canvas(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(12.dp)
                ) {
                    val radius = size.minDimension / 2f
                    val center = Offset(size.width / 2f, size.height / 2f)

                    // Outer & inner hairline rings
                    drawCircle(
                        color = GoldBorder,
                        radius = radius,
                        center = center,
                        style = Stroke(width = 2.dp.toPx())
                    )
                    drawCircle(
                        color = GoldBorderSubtle,
                        radius = radius * 0.78f,
                        center = center,
                        style = Stroke(width = 1.dp.toPx())
                    )

                    // Rotating compass rose (counter-rotated by device heading)
                    rotate(degrees = -animatedAzimuth, pivot = center) {
                        for (deg in 0 until 360 step 5) {
                            val isMajor = deg % 30 == 0
                            val isCardinal = deg % 90 == 0
                            val angleRad = Math.toRadians(deg.toDouble() - 90.0)
                            val startR = if (isCardinal) radius * 0.80f else if (isMajor) radius * 0.86f else radius * 0.91f
                            val endR = radius * 0.97f
                            drawLine(
                                color = when {
                                    deg == 0 -> GoldLight
                                    isMajor -> GoldPrimary
                                    else -> GoldDark.copy(alpha = 0.6f)
                                },
                                start = Offset(
                                    center.x + (startR * cos(angleRad)).toFloat(),
                                    center.y + (startR * sin(angleRad)).toFloat()
                                ),
                                end = Offset(
                                    center.x + (endR * cos(angleRad)).toFloat(),
                                    center.y + (endR * sin(angleRad)).toFloat()
                                ),
                                strokeWidth = if (isCardinal) 3.dp.toPx() else if (isMajor) 2.dp.toPx() else 1.dp.toPx(),
                                cap = StrokeCap.Round
                            )
                        }

                        // Cardinal Labels
                        val paint = android.graphics.Paint().apply {
                            isAntiAlias = true
                            textAlign = android.graphics.Paint.Align.CENTER
                            textSize = 36f
                            typeface = android.graphics.Typeface.DEFAULT_BOLD
                        }
                        listOf(0 to "N", 90 to "E", 180 to "S", 270 to "W").forEach { (deg, lbl) ->
                            val angleRad = Math.toRadians(deg.toDouble() - 90.0)
                            val textR = radius * 0.68f
                            paint.color = if (deg == 0) android.graphics.Color.parseColor("#F0D278")
                            else android.graphics.Color.parseColor("#A6A092")
                            drawContext.canvas.nativeCanvas.drawText(
                                lbl,
                                center.x + (textR * cos(angleRad)).toFloat(),
                                center.y + (textR * sin(angleRad)).toFloat() + 12f,
                                paint
                            )
                        }

                        // Golden Qibla Needle pointing toward exact bearing
                        rotate(degrees = qiblaBearing, pivot = center) {
                            val needlePath = Path().apply {
                                moveTo(center.x, center.y - radius * 0.72f)
                                lineTo(center.x - 14.dp.toPx(), center.y)
                                lineTo(center.x + 14.dp.toPx(), center.y)
                                close()
                            }
                            drawPath(
                                path = needlePath,
                                brush = Brush.verticalGradient(
                                    listOf(
                                        if (isAligned) EmeraldAccent else GoldLight,
                                        if (isAligned) Color(0xFF6EF0A5) else GoldPrimary
                                    )
                                )
                            )
                            val tailPath = Path().apply {
                                moveTo(center.x, center.y + radius * 0.36f)
                                lineTo(center.x - 10.dp.toPx(), center.y)
                                lineTo(center.x + 10.dp.toPx(), center.y)
                                close()
                            }
                            drawPath(path = tailPath, color = GoldDark.copy(alpha = 0.55f))

                            // Golden Kaaba dot at tip
                            drawCircle(
                                color = PureBlack,
                                radius = 10.dp.toPx(),
                                center = Offset(center.x, center.y - radius * 0.80f)
                            )
                            drawCircle(
                                color = if (isAligned) Color(0xFF6EF0A5) else GoldPrimary,
                                radius = 10.dp.toPx(),
                                center = Offset(center.x, center.y - radius * 0.80f),
                                style = Stroke(width = 2.5.dp.toPx())
                            )
                        }
                    }

                    // Center pivot
                    drawCircle(color = GoldPrimary, radius = 10.dp.toPx(), center = center)
                    drawCircle(color = PureBlack, radius = 4.dp.toPx(), center = center)
                }

                // Fixed Top Indicator showing phone's forward direction
                Box(
                    modifier = Modifier
                        .align(Alignment.TopCenter)
                        .padding(top = 4.dp)
                        .size(28.dp)
                        .clip(CircleShape)
                        .background(if (isAligned) EmeraldAccent else GoldPrimary),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Default.Mosque,
                        contentDescription = "Kaaba direction",
                        tint = PureBlack,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            Text(
                text = if (hasLiveSensor) {
                    "Rotate your phone flat until the golden needle aligns with the top Kaaba icon."
                } else {
                    "From ${city.name}, face ${String.format(Locale.ENGLISH, "%.1f°", qiblaBearing)} ($cardinal) clockwise from North toward the Holy Kaaba."
                },
                style = MaterialTheme.typography.bodyMedium.copy(color = TextIvory),
                textAlign = TextAlign.Center
            )

            if (!hasLiveSensor) {
                Spacer(modifier = Modifier.height(16.dp))
                GoldCard(modifier = Modifier.fillMaxWidth()) {
                    Column(modifier = Modifier.padding(14.dp)) {
                        Text(
                            text = "Preview Facing Direction: ${manualOffset.toInt()}°",
                            style = MaterialTheme.typography.labelLarge.copy(color = GoldLight)
                        )
                        Text(
                            text = "No compass sensor detected on this device; drag to simulate facing direction.",
                            style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                        )
                        Slider(
                            value = manualOffset,
                            onValueChange = { manualOffset = it },
                            valueRange = 0f..360f,
                            colors = SliderDefaults.colors(
                                thumbColor = GoldLight,
                                activeTrackColor = GoldPrimary,
                                inactiveTrackColor = CardElevated
                            )
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            GoldOutlinedButton(
                text = "Change City (${city.name})",
                onClick = onChangeCity,
                leadingIcon = {
                    Icon(Icons.Default.LocationOn, contentDescription = null, modifier = Modifier.size(16.dp))
                },
                modifier = Modifier.testTag("qibla_change_city_button")
            )

            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
