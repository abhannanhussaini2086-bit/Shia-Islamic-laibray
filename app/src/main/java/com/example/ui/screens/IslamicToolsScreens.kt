package com.example.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.location.LocationManager
import android.os.Build
import android.os.VibrationEffect
import android.os.Vibrator
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.model.AppLanguage
import com.example.model.AppStrings
import com.example.tools.HijriDate
import com.example.tools.IslamicCalendarCalculator
import com.example.tools.PrayerTimesCalculator
import com.example.tools.ShiaPrayerTimes
import com.example.ui.components.SacredTopBar
import com.example.ui.theme.AntiqueGold
import com.example.ui.theme.SacredEmerald
import kotlin.math.abs

@Composable
fun PrayerTimesScreen(
    language: AppLanguage,
    prayerTimes: ShiaPrayerTimes,
    selectedCityId: String,
    onSelectCity: (String) -> Unit,
    onUseGpsLocation: (Double, Double, String) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var cityMenuExpanded by remember { mutableStateOf(false) }
    var locationStatus by remember { mutableStateOf<String?>(null) }

    @SuppressLint("MissingPermission")
    fun detectCoarseLocation() {
        val lm = context.getSystemService(Context.LOCATION_SERVICE) as LocationManager
        val loc = lm.getLastKnownLocation(LocationManager.NETWORK_PROVIDER)
            ?: lm.getLastKnownLocation(LocationManager.PASSIVE_PROVIDER)
        if (loc != null) {
            onUseGpsLocation(loc.latitude, loc.longitude, "Device Location (${"%.2f".format(loc.latitude)}, ${"%.2f".format(loc.longitude)})")
            locationStatus = "Updated using device coarse location."
        } else {
            locationStatus = "Location unavailable in emulator — select a city preset below."
        }
    }

    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            detectCoarseLocation()
        } else {
            locationStatus = "Location permission denied — using city preset."
        }
    }

    val rows = listOf(
        Triple("Fajr (ফজর / الفجر)", prayerTimes.fajr, "16° Jafari"),
        Triple("Sunrise (সূর্যোদয় / الشروق)", prayerTimes.sunrise, "Horizon"),
        Triple("Dhuhr (জোহর / الظهر)", prayerTimes.dhuhr, "Solar Noon"),
        Triple("Asr (আসর / العصر)", prayerTimes.asr, "Shafii/Jafari"),
        Triple("Sunset (সূর্যাস্ত / الغروب)", prayerTimes.sunset, "Horizon"),
        Triple("Maghrib (মাগরিব / المغرب)", prayerTimes.maghrib, "4° Jafari"),
        Triple("Isha (ইশা / العشاء)", prayerTimes.isha, "14° Jafari"),
        Triple("Midnight (অর্ধরাত্রি / منتصف الليل)", prayerTimes.midnight, "Sunset–Fajr Mid")
    )

    Scaffold(
        topBar = { SacredTopBar(title = AppStrings.prayerTimes(language), onBack = onBack) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally,
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Card(
                    shape = RoundedCornerShape(18.dp),
                    colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer),
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth()
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.LocationOn, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = prayerTimes.locationLabel,
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Text(
                            text = "Shia Ithna-Ashari (Leva Institute Qom / Jafari Method)",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onPrimaryContainer
                        )
                        Row(
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Box(modifier = Modifier.weight(1f)) {
                                OutlinedButton(
                                    onClick = { cityMenuExpanded = true },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .testTag("prayer_city_btn")
                                ) {
                                    Text("Select City")
                                }
                                DropdownMenu(
                                    expanded = cityMenuExpanded,
                                    onDismissRequest = { cityMenuExpanded = false }
                                ) {
                                    PrayerTimesCalculator.presetCities.forEach { city ->
                                        DropdownMenuItem(
                                            text = {
                                                Text(
                                                    when (language) {
                                                        AppLanguage.BANGLA -> city.nameBn
                                                        AppLanguage.ARABIC -> city.nameAr
                                                        AppLanguage.ENGLISH -> city.nameEn
                                                    }
                                                )
                                            },
                                            onClick = {
                                                onSelectCity(city.id)
                                                cityMenuExpanded = false
                                                locationStatus = null
                                            }
                                        )
                                    }
                                }
                            }
                            Button(
                                onClick = {
                                    val granted = ContextCompat.checkSelfPermission(
                                        context,
                                        Manifest.permission.ACCESS_COARSE_LOCATION
                                    ) == PackageManager.PERMISSION_GRANTED
                                    if (granted) {
                                        detectCoarseLocation()
                                    } else {
                                        permissionLauncher.launch(Manifest.permission.ACCESS_COARSE_LOCATION)
                                    }
                                },
                                modifier = Modifier.testTag("prayer_gps_btn")
                            ) {
                                Icon(Icons.Default.MyLocation, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text("Auto")
                            }
                        }
                        if (locationStatus != null) {
                            Text(locationStatus!!, style = MaterialTheme.typography.labelSmall)
                        }
                    }
                }
            }

            items(rows) { (name, time, note) ->
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.surface,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxWidth()
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 16.dp, vertical = 14.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.Schedule, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
                            Spacer(modifier = Modifier.width(12.dp))
                            Column {
                                Text(name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                                Text(note, style = MaterialTheme.typography.labelSmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
                            }
                        }
                        Text(
                            text = time,
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun QiblaCompassScreen(
    language: AppLanguage,
    prayerTimes: ShiaPrayerTimes,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var azimuthDegrees by remember { mutableFloatStateOf(0f) }
    var sensorAvailable by remember { mutableStateOf(true) }

    DisposableEffect(context) {
        val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val rotationSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)
        if (rotationSensor == null) {
            sensorAvailable = false
            onDispose { }
        } else {
            val listener = object : SensorEventListener {
                private val rotMatrix = FloatArray(9)
                private val orientation = FloatArray(3)
                override fun onSensorChanged(event: SensorEvent) {
                    SensorManager.getRotationMatrixFromVector(rotMatrix, event.values)
                    SensorManager.getOrientation(rotMatrix, orientation)
                    val deg = Math.toDegrees(orientation[0].toDouble()).toFloat()
                    azimuthDegrees = (deg + 360f) % 360f
                }

                override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) {}
            }
            sensorManager.registerListener(listener, rotationSensor, SensorManager.SENSOR_DELAY_UI)
            onDispose {
                sensorManager.unregisterListener(listener)
            }
        }
    }

    val qiblaBearing = prayerTimes.qiblaBearingDegrees.toFloat()
    val relativeAngle = ((qiblaBearing - azimuthDegrees) + 360f) % 360f
    val isAligned = abs(relativeAngle) <= 6f || abs(relativeAngle - 360f) <= 6f

    Scaffold(
        topBar = { SacredTopBar(title = AppStrings.qibla(language), onBack = onBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Surface(
                color = if (isAligned) SacredEmerald else MaterialTheme.colorScheme.surfaceVariant,
                shape = RoundedCornerShape(50),
                modifier = Modifier.testTag("qibla_status_pill")
            ) {
                Text(
                    text = if (isAligned) "Aligned with Qibla (Kaaba)" else "Qibla Bearing: ${qiblaBearing.toInt()}° from North",
                    color = if (isAligned) Color.White else MaterialTheme.colorScheme.onSurface,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 18.dp, vertical = 8.dp)
                )
            }

            Text(
                text = prayerTimes.locationLabel,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Box(
                modifier = Modifier
                    .size(280.dp)
                    .padding(12.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val radius = size.minDimension / 2f - 8.dp.toPx()

                    // Outer bezel
                    drawCircle(
                        color = SacredEmerald.copy(alpha = 0.14f),
                        radius = radius,
                        center = center
                    )
                    drawCircle(
                        color = AntiqueGold,
                        radius = radius,
                        center = center,
                        style = androidx.compose.ui.graphics.drawscope.Stroke(width = 4.dp.toPx())
                    )

                    // Compass North dial rotated by -azimuthDegrees
                    rotate(degrees = -azimuthDegrees, pivot = center) {
                        drawLine(
                            color = Color.Gray,
                            start = Offset(center.x, center.y - radius + 10.dp.toPx()),
                            end = Offset(center.x, center.y - radius + 24.dp.toPx()),
                            strokeWidth = 3.dp.toPx()
                        )
                    }

                    // Qibla needle rotated by relativeAngle
                    rotate(degrees = relativeAngle, pivot = center) {
                        val needlePath = Path().apply {
                            moveTo(center.x, center.y - radius + 24.dp.toPx())
                            lineTo(center.x - 14.dp.toPx(), center.y)
                            lineTo(center.x + 14.dp.toPx(), center.y)
                            close()
                        }
                        drawPath(needlePath, color = if (isAligned) SacredEmerald else AntiqueGold)
                        drawCircle(
                            color = SacredEmerald,
                            radius = 10.dp.toPx(),
                            center = center
                        )
                    }
                }
            }

            if (!sensorAvailable) {
                Text(
                    text = "Compass sensor not present on this device; align ${qiblaBearing.toInt()}° clockwise from True North.",
                    textAlign = TextAlign.Center,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            } else {
                Text(
                    text = "Heading: ${azimuthDegrees.toInt()}° • Hold device flat away from metal",
                    style = MaterialTheme.typography.labelLarge,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
            }
        }
    }
}

@Composable
fun TasbihScreen(
    language: AppLanguage,
    savedCount: Int,
    savedTarget: Int,
    savedPhraseIndex: Int,
    onSaveTasbih: (Int, Int, Int) -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    val phrases = listOf(
        Triple("سُبْحَانَ اللَّهِ", "সুবহানাল্লাহ", "Subhanallah (Glory be to Allah)"),
        Triple("الْحَمْدُ لِلَّهِ", "আলহামদুলিল্লাহ", "Alhamdulillah (Praise be to Allah)"),
        Triple("اللَّهُ أَكْبَرُ", "আল্লাহু আকবার", "Allahu Akbar (Allah is Greatest)"),
        Triple("اللَّهُمَّ صَلِّ عَلَىٰ مُحَمَّدٍ وَآلِ مُحَمَّدٍ", "আল্লাহুম্মা সাল্লি আলা মুহাম্মাদিন ওয়া আলি মুহাম্মাদ", "Salawat upon Prophet & Ahl al-Bayt")
    )

    var count by remember(savedCount) { mutableIntStateOf(savedCount) }
    var target by remember(savedTarget) { mutableIntStateOf(savedTarget) }
    var phraseIdx by remember(savedPhraseIndex) { mutableIntStateOf(savedPhraseIndex.coerceIn(phrases.indices)) }

    fun triggerHaptic(strong: Boolean) {
        val vibrator = context.getSystemService(Context.VIBRATOR_SERVICE) as? Vibrator ?: return
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            vibrator.vibrate(VibrationEffect.createOneShot(if (strong) 90L else 25L, VibrationEffect.DEFAULT_AMPLITUDE))
        } else {
            @Suppress("DEPRECATION")
            vibrator.vibrate(if (strong) 90L else 25L)
        }
    }

    Scaffold(
        topBar = { SacredTopBar(title = AppStrings.tasbih(language), onBack = onBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(18.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Column(
                modifier = Modifier.widthIn(max = 560.dp).fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = "Tasbih-e-Fatima al-Zahra (s.a.): 34× Allahu Akbar • 33× Alhamdulillah • 33× Subhanallah",
                    style = MaterialTheme.typography.labelSmall,
                    textAlign = TextAlign.Center,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    listOf(33, 34, 100).forEach { preset ->
                        FilterChip(
                            selected = target == preset,
                            onClick = {
                                target = preset
                                onSaveTasbih(count, target, phraseIdx)
                            },
                            label = { Text("$preset") }
                        )
                    }
                }
                Row(horizontalArrangement = Arrangement.spacedBy(6.dp)) {
                    phrases.forEachIndexed { idx, p ->
                        FilterChip(
                            selected = phraseIdx == idx,
                            onClick = {
                                phraseIdx = idx
                                onSaveTasbih(count, target, phraseIdx)
                            },
                            label = { Text(p.second.take(12)) }
                        )
                    }
                }
            }

            // Large Circular Tap Target
            Box(
                modifier = Modifier
                    .size(240.dp)
                    .clip(CircleShape)
                    .background(SacredEmerald)
                    .clickable {
                        val next = if (count + 1 >= target) {
                            triggerHaptic(true)
                            0
                        } else {
                            triggerHaptic(false)
                            count + 1
                        }
                        count = next
                        onSaveTasbih(next, target, phraseIdx)
                    }
                    .testTag("tasbih_tap_circle"),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Text(
                        text = phrases[phraseIdx].first,
                        color = Color(0xFFF6E7C1),
                        style = MaterialTheme.typography.titleMedium,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(horizontal = 16.dp)
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "$count / $target",
                        color = Color.White,
                        style = MaterialTheme.typography.displaySmall,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "Tap to count",
                        color = Color.White.copy(alpha = 0.75f),
                        style = MaterialTheme.typography.labelSmall
                    )
                }
            }

            OutlinedButton(
                onClick = {
                    count = 0
                    onSaveTasbih(0, target, phraseIdx)
                },
                modifier = Modifier.testTag("tasbih_reset_btn")
            ) {
                Icon(Icons.Default.Refresh, contentDescription = null)
                Spacer(modifier = Modifier.width(6.dp))
                Text("Reset Counter")
            }
        }
    }
}

@Composable
fun IslamicCalendarScreen(
    language: AppLanguage,
    hijriDate: HijriDate,
    selectedCityId: String,
    onBack: () -> Unit
) {
    var selectedTab by remember { mutableIntStateOf(0) }
    val city = remember(selectedCityId) { PrayerTimesCalculator.findCity(selectedCityId) }
    val ramadanDays = remember(city.id) { IslamicCalendarCalculator.generateRamadanSchedule(city) }

    Scaffold(
        topBar = { SacredTopBar(title = AppStrings.calendar(language), onBack = onBack) }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Column(
                modifier = Modifier
                    .widthIn(max = 720.dp)
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp)
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.primaryContainer,
                    shape = RoundedCornerShape(16.dp),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Text(
                            text = when (language) {
                                AppLanguage.BANGLA -> "আজকের হিজরি তারিখ"
                                AppLanguage.ARABIC -> "التاريخ الهجري اليوم"
                                AppLanguage.ENGLISH -> "Today's Hijri Date"
                            },
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                        Text(
                            text = when (language) {
                                AppLanguage.BANGLA -> "${hijriDate.day} ${hijriDate.monthNameBn}, ${hijriDate.year} হিজরি"
                                AppLanguage.ARABIC -> "${hijriDate.day} ${hijriDate.monthNameAr} ${hijriDate.year} هـ"
                                AppLanguage.ENGLISH -> "${hijriDate.day} ${hijriDate.monthNameEn} ${hijriDate.year} AH"
                            },
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
                Spacer(modifier = Modifier.height(8.dp))
                TabRow(selectedTabIndex = selectedTab) {
                    Tab(
                        selected = selectedTab == 0,
                        onClick = { selectedTab = 0 },
                        text = { Text("Shia Occasions") }
                    )
                    Tab(
                        selected = selectedTab == 1,
                        onClick = { selectedTab = 1 },
                        text = { Text("Ramadan Calendar") }
                    )
                }
            }

            if (selectedTab == 0) {
                LazyColumn(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(IslamicCalendarCalculator.shiaOccasions) { occ ->
                        Card(
                            shape = RoundedCornerShape(14.dp),
                            colors = CardDefaults.cardColors(
                                containerColor = if (occ.isMartyrdomOrMourning) {
                                    MaterialTheme.colorScheme.surfaceVariant
                                } else {
                                    MaterialTheme.colorScheme.surface
                                }
                            ),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(14.dp),
                                verticalArrangement = Arrangement.spacedBy(4.dp)
                            ) {
                                Text(
                                    text = "Hijri ${occ.hijriDay} / Month ${occ.hijriMonth}",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = when (language) {
                                        AppLanguage.BANGLA -> occ.titleBn
                                        AppLanguage.ARABIC -> occ.titleAr
                                        AppLanguage.ENGLISH -> occ.titleEn
                                    },
                                    style = MaterialTheme.typography.titleMedium,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (language == AppLanguage.BANGLA) occ.descriptionBn else occ.descriptionEn,
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant
                                )
                            }
                        }
                    }
                }
            } else {
                LazyColumn(
                    modifier = Modifier
                        .widthIn(max = 720.dp)
                        .fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    item {
                        Text(
                            text = "30-Day Jafari Suhoor & Iftar Estimate (${city.nameEn})",
                            style = MaterialTheme.typography.labelLarge,
                            color = MaterialTheme.colorScheme.primary
                        )
                    }
                    items(ramadanDays) { row ->
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = MaterialTheme.colorScheme.surface,
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text("Ramadan ${row.ramadanDay}", fontWeight = FontWeight.Bold)
                                Text("Suhoor/Fajr: ${row.suhoorEnd}", style = MaterialTheme.typography.bodyMedium)
                                Text("Iftar (Maghrib): ${row.maghribIftar}", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.primary)
                            }
                        }
                    }
                }
            }
        }
    }
}
