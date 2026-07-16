package com.example.rzcx.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Badge
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.rzcx.model.Student

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditStudentScreen(
    student: Student? = null,
    onSave: (Student) -> Unit,
    onBack: () -> Unit
) {
    var name by remember { mutableStateOf(student?.name ?: "") }
    var course by remember { mutableStateOf(student?.course ?: "") }
    var phone by remember { mutableStateOf(student?.phone ?: "") }
    var email by remember { mutableStateOf(student?.email ?: "") }

    var nameError by remember { mutableStateOf<String?>(null) }
    var courseError by remember { mutableStateOf<String?>(null) }
    var phoneError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(if (student == null) "Add New Student" else "Edit Student Info") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(20.dp)
        ) {
            Text(
                text = "Student Information",
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.primary,
                modifier = Modifier.padding(bottom = 16.dp)
            )

            ValidatedTextField(
                value = name,
                onValueChange = { 
                    name = it
                    if (nameError != null) nameError = null
                },
                label = "Full Name",
                icon = Icons.Default.Badge,
                error = nameError
            )

            Spacer(modifier = Modifier.height(16.dp))

            ValidatedTextField(
                value = course,
                onValueChange = { 
                    course = it
                    if (courseError != null) courseError = null
                },
                label = "Course Name",
                icon = Icons.Default.School,
                error = courseError
            )

            Spacer(modifier = Modifier.height(16.dp))

            ValidatedTextField(
                value = phone,
                onValueChange = { 
                    phone = it
                    if (phoneError != null) phoneError = null
                },
                label = "Phone Number",
                icon = Icons.Default.Phone,
                keyboardType = KeyboardType.Phone,
                error = phoneError
            )

            Spacer(modifier = Modifier.height(16.dp))

            ValidatedTextField(
                value = email,
                onValueChange = { 
                    email = it
                    if (emailError != null) emailError = null
                },
                label = "Email Address",
                icon = Icons.Default.Email,
                keyboardType = KeyboardType.Email,
                error = emailError
            )

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
                onClick = {
                    val isNameValid = name.isNotBlank().also { if (!it) nameError = "Name is required" }
                    val isCourseValid = course.isNotBlank().also { if (!it) courseError = "Course is required" }
                    val isPhoneValid = (phone.length == 10).also { if (!it) phoneError = "Phone must be 10 digits" }
                    val isEmailValid = (email.contains("@") && email.contains(".")).also { if (!it) emailError = "Enter a valid email" }

                    if (isNameValid && isCourseValid && isPhoneValid && isEmailValid) {
                        onSave(
                            Student(
                                id = student?.id ?: System.currentTimeMillis().toInt(),
                                name = name,
                                course = course,
                                phone = phone,
                                email = email
                            )
                        )
                    }
                },
                shape = MaterialTheme.shapes.medium
            ) {
                Text(
                    if (student == null) "Save Student" else "Update Changes",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun ValidatedTextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    icon: ImageVector,
    error: String? = null,
    keyboardType: KeyboardType = KeyboardType.Text
) {
    Column {
        OutlinedTextField(
            value = value,
            onValueChange = onValueChange,
            label = { Text(label) },
            leadingIcon = { Icon(icon, contentDescription = null) },
            modifier = Modifier.fillMaxWidth(),
            isError = error != null,
            keyboardOptions = KeyboardOptions(keyboardType = keyboardType),
            singleLine = true,
            shape = MaterialTheme.shapes.medium
        )
        if (error != null) {
            Text(
                text = error,
                color = MaterialTheme.colorScheme.error,
                style = MaterialTheme.typography.bodySmall,
                modifier = Modifier.padding(start = 16.dp, top = 4.dp)
            )
        }
    }
}
