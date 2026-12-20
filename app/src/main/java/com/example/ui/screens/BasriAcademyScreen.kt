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
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Chat
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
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
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.data.AcademyAndPlansData
import com.example.data.AppPaymentConfig
import com.example.data.EnrollmentRecord
import com.example.ui.components.GoldCard
import com.example.ui.components.GoldPrimaryButton
import com.example.ui.components.GoldScreenTopBar
import com.example.ui.components.GoldTextField
import com.example.ui.theme.ArabicFontFamily
import com.example.ui.theme.CardDarkGrey
import com.example.ui.theme.DisplayFontFamily
import com.example.ui.theme.EmeraldAccent
import com.example.ui.theme.ErrorRed
import com.example.ui.theme.GoldBorder
import com.example.ui.theme.GoldBorderSubtle
import com.example.ui.theme.GoldContainer
import com.example.ui.theme.GoldLight
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.PureBlack
import com.example.ui.theme.TextIvory
import com.example.ui.theme.TextMuted
import com.example.ui.theme.TextWhite
import com.example.ui.theme.WhatsAppGreen
import com.example.util.DeviceActions

@Composable
fun BasriAcademyScreen(
    enrollments: List<EnrollmentRecord>,
    onSubmitEnrollment: (EnrollmentRecord) -> Unit,
    onOpenPlans: () -> Unit,
    onBack: () -> Unit
) {
    val context = LocalContext.current
    var studentName by remember { mutableStateOf("") }
    var fatherName by remember { mutableStateOf("") }
    var age by remember { mutableStateOf("") }
    var whatsappNumber by remember { mutableStateOf("") }
    var selectedCourse by remember { mutableStateOf("Quran") }
    var errorText by remember { mutableStateOf<String?>(null) }
    var submittedRecord by remember { mutableStateOf<EnrollmentRecord?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(PureBlack)
    ) {
        GoldScreenTopBar(
            title = "Basri Academy",
            subtitle = "Online Quran • Arabic • Islamic Studies",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .navigationBarsPadding(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 14.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Hero Banner
            item {
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(172.dp)
                        .clip(RoundedCornerShape(22.dp))
                        .border(1.dp, GoldPrimary.copy(alpha = 0.7f), RoundedCornerShape(22.dp))
                ) {
                    Image(
                        painter = painterResource(id = R.drawable.img_basri_academy_banner),
                        contentDescription = "Basri Academy Banner",
                        contentScale = ContentScale.Crop,
                        modifier = Modifier
                            .fillMaxSize()
                            .alpha(0.72f)
                    )
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.horizontalGradient(
                                    listOf(
                                        PureBlack.copy(alpha = 0.94f),
                                        PureBlack.copy(alpha = 0.55f),
                                        PureBlack.copy(alpha = 0.25f)
                                    )
                                )
                            )
                    )
                    Column(
                        modifier = Modifier
                            .align(Alignment.CenterStart)
                            .padding(20.dp)
                    ) {
                        Text(
                            text = "أكاديمية بصري للقرآن",
                            style = MaterialTheme.typography.titleLarge.copy(
                                fontFamily = ArabicFontFamily,
                                color = GoldLight,
                                fontSize = 22.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "Basri Academy",
                            style = MaterialTheme.typography.displayMedium.copy(
                                fontFamily = DisplayFontFamily,
                                color = GoldPrimary,
                                fontSize = 24.sp
                            )
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = "1-on-1 Live Classes • Kids & Adults\nQualified Scholars • WhatsApp Support",
                            style = MaterialTheme.typography.bodySmall.copy(color = TextIvory)
                        )
                    }
                }
            }

            // Courses List
            item {
                Text(
                    text = "COURSES OFFERED",
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = GoldPrimary,
                        letterSpacing = 1.6.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
            items(AcademyAndPlansData.courses, key = { it.id }) { course ->
                GoldCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = if (selectedCourse == course.title) GoldPrimary else GoldBorderSubtle,
                    onClick = { selectedCourse = course.title }
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(38.dp)
                                        .clip(RoundedCornerShape(10.dp))
                                        .background(GoldContainer),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.School,
                                        contentDescription = null,
                                        tint = GoldPrimary,
                                        modifier = Modifier.size(20.dp)
                                    )
                                }
                                Spacer(modifier = Modifier.width(10.dp))
                                Text(
                                    text = course.title,
                                    style = MaterialTheme.typography.titleMedium.copy(
                                        color = TextWhite,
                                        fontWeight = FontWeight.Bold
                                    )
                                )
                            }
                            Text(
                                text = course.arabicTitle,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    fontFamily = ArabicFontFamily,
                                    color = GoldLight
                                )
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = course.description,
                            style = MaterialTheme.typography.bodySmall.copy(color = TextIvory)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                Icons.Default.Schedule,
                                contentDescription = null,
                                tint = GoldPrimary,
                                modifier = Modifier.size(14.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${course.duration}  •  ${course.schedule}",
                                style = MaterialTheme.typography.labelSmall.copy(color = GoldLight)
                            )
                        }
                    }
                }
            }

            // Teacher Info
            item {
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "FACULTY & TEACHERS",
                    style = MaterialTheme.typography.labelMedium.copy(
                        color = GoldPrimary,
                        letterSpacing = 1.6.sp,
                        fontWeight = FontWeight.Bold
                    )
                )
            }
            items(AcademyAndPlansData.teachers, key = { it.name }) { teacher ->
                GoldCard(modifier = Modifier.fillMaxWidth()) {
                    Row(
                        modifier = Modifier.padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .background(GoldContainer)
                                .border(1.dp, GoldBorder, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = teacher.name,
                                tint = GoldPrimary,
                                modifier = Modifier.size(26.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = teacher.name,
                                style = MaterialTheme.typography.titleMedium.copy(
                                    color = GoldLight,
                                    fontWeight = FontWeight.Bold
                                )
                            )
                            Text(
                                text = teacher.role,
                                style = MaterialTheme.typography.bodySmall.copy(color = TextWhite)
                            )
                            Text(
                                text = "${teacher.experience} • ${teacher.languages}",
                                style = MaterialTheme.typography.labelSmall.copy(color = TextMuted)
                            )
                        }
                    }
                }
            }

            // Student Admission / Enrollment Form
            item {
                Spacer(modifier = Modifier.height(6.dp))
                GoldCard(
                    modifier = Modifier.fillMaxWidth(),
                    borderColor = GoldPrimary
                ) {
                    Column(
                        modifier = Modifier.padding(18.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Text(
                            text = "Admission Form",
                            style = MaterialTheme.typography.headlineMedium.copy(
                                color = GoldPrimary,
                                fontFamily = DisplayFontFamily
                            )
                        )
                        Text(
                            text = "Fill your details below to enroll in Basri Academy. Our team will contact you on WhatsApp.",
                            style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                        )

                        GoldTextField(
                            value = studentName,
                            onValueChange = { studentName = it; errorText = null },
                            label = "Student Name",
                            placeholder = "Enter full name",
                            modifier = Modifier.testTag("academy_student_name")
                        )

                        GoldTextField(
                            value = fatherName,
                            onValueChange = { fatherName = it; errorText = null },
                            label = "Father Name",
                            placeholder = "Enter father's name",
                            modifier = Modifier.testTag("academy_father_name")
                        )

                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(10.dp)
                        ) {
                            GoldTextField(
                                value = age,
                                onValueChange = { age = it.filter(Char::isDigit).take(3); errorText = null },
                                label = "Age",
                                placeholder = "e.g. 12",
                                modifier = Modifier
                                    .weight(0.38f)
                                    .testTag("academy_age")
                            )
                            GoldTextField(
                                value = whatsappNumber,
                                onValueChange = { whatsappNumber = it; errorText = null },
                                label = "WhatsApp Number",
                                placeholder = "03XX-XXXXXXX",
                                modifier = Modifier
                                    .weight(0.62f)
                                    .testTag("academy_whatsapp")
                            )
                        }

                        Text(
                            text = "Select Course",
                            style = MaterialTheme.typography.labelLarge.copy(color = GoldLight)
                        )
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            listOf("Quran", "Arabic", "Islamic Studies").forEach { course ->
                                val selected = selectedCourse == course
                                FilterChip(
                                    selected = selected,
                                    onClick = { selectedCourse = course },
                                    label = {
                                        Text(
                                            text = course,
                                            fontSize = 12.sp,
                                            fontWeight = if (selected) FontWeight.Bold else FontWeight.Medium
                                        )
                                    },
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
                                    ),
                                    modifier = Modifier.testTag("academy_course_${course.lowercase().replace(" ", "_")}")
                                )
                            }
                        }

                        if (!errorText.isNullOrBlank()) {
                            Text(
                                text = errorText!!,
                                style = MaterialTheme.typography.bodySmall.copy(color = ErrorRed)
                            )
                        }

                        GoldPrimaryButton(
                            text = "Submit Admission Form",
                            onClick = {
                                when {
                                    studentName.isBlank() -> errorText = "Please enter Student Name."
                                    fatherName.isBlank() -> errorText = "Please enter Father Name."
                                    age.isBlank() -> errorText = "Please enter Student Age."
                                    whatsappNumber.trim().length < 7 -> errorText = "Please enter a valid WhatsApp Number."
                                    else -> {
                                        val rec = EnrollmentRecord(
                                            studentName = studentName.trim(),
                                            fatherName = fatherName.trim(),
                                            age = age.trim(),
                                            whatsappNumber = whatsappNumber.trim(),
                                            course = selectedCourse,
                                            timestampMillis = System.currentTimeMillis()
                                        )
                                        onSubmitEnrollment(rec)
                                        submittedRecord = rec
                                        studentName = ""
                                        fatherName = ""
                                        age = ""
                                        whatsappNumber = ""
                                    }
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("academy_submit_button")
                        )

                        // Quick Plans CTA
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { onOpenPlans() },
                            color = GoldContainer,
                            border = BorderStroke(1.dp, GoldBorderSubtle),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Text(
                                text = "View Subscription Plans (Student $1/mo • Teacher $5/Lifetime) →",
                                style = MaterialTheme.typography.labelLarge.copy(color = GoldLight),
                                modifier = Modifier.padding(14.dp)
                            )
                        }
                    }
                }
            }

            if (enrollments.isNotEmpty()) {
                item {
                    Text(
                        text = "SAVED SUBMISSIONS (${enrollments.size})",
                        style = MaterialTheme.typography.labelMedium.copy(
                            color = GoldPrimary,
                            letterSpacing = 1.4.sp
                        )
                    )
                }
                items(enrollments.take(3)) { rec ->
                    GoldCard(modifier = Modifier.fillMaxWidth()) {
                        Row(
                            modifier = Modifier.padding(14.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = EmeraldAccent
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column {
                                Text(
                                    text = "${rec.studentName} • ${rec.course}",
                                    style = MaterialTheme.typography.titleSmall.copy(color = TextWhite)
                                )
                                Text(
                                    text = "S/O ${rec.fatherName} • Age ${rec.age} • ${rec.whatsappNumber}",
                                    style = MaterialTheme.typography.bodySmall.copy(color = TextMuted)
                                )
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }

    submittedRecord?.let { rec ->
        AlertDialog(
            onDismissRequest = { submittedRecord = null },
            containerColor = CardDarkGrey,
            titleContentColor = GoldPrimary,
            textContentColor = TextWhite,
            icon = {
                Icon(
                    imageVector = Icons.Default.CheckCircle,
                    contentDescription = null,
                    tint = EmeraldAccent,
                    modifier = Modifier.size(44.dp)
                )
            },
            title = {
                Text(
                    text = "Form Submitted",
                    style = MaterialTheme.typography.headlineMedium.copy(color = GoldPrimary)
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = "Form Submitted — Basri Academy will contact on WhatsApp.",
                        style = MaterialTheme.typography.bodyLarge.copy(color = TextWhite)
                    )
                    Text(
                        text = "Student: ${rec.studentName}\nFather: ${rec.fatherName}\nAge: ${rec.age}\nCourse: ${rec.course}\nWhatsApp: ${rec.whatsappNumber}",
                        style = MaterialTheme.typography.bodySmall.copy(color = GoldLight)
                    )
                }
            },
            confirmButton = {
                GoldPrimaryButton(
                    text = "Open WhatsApp",
                    containerColor = WhatsAppGreen,
                    contentColor = PureBlack,
                    onClick = {
                        val msg = "Assalam-o-Alaikum Basri Academy! I submitted the admission form.\n" +
                            "Student: ${rec.studentName}\nFather: ${rec.fatherName}\nAge: ${rec.age}\nCourse: ${rec.course}\nWhatsApp: ${rec.whatsappNumber}"
                        DeviceActions.openWhatsApp(context, msg)
                        submittedRecord = null
                    },
                    leadingIcon = {
                        Icon(Icons.Default.Chat, contentDescription = null, modifier = Modifier.size(18.dp))
                    }
                )
            },
            dismissButton = {
                TextButton(onClick = { submittedRecord = null }) {
                    Text("Done", color = GoldLight)
                }
            }
        )
    }
}
