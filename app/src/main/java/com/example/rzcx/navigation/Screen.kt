package com.example.rzcx.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.People
import androidx.compose.material.icons.filled.Settings
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String, val title: String, val icon: ImageVector? = null) {

    data object Dashboard : Screen("dashboard", "Dashboard", Icons.Default.Dashboard)

    data object Students : Screen("students", "Students", Icons.Default.People)

    data object AddStudent : Screen("add_student", "Add Student", Icons.Default.Add)

    data object EditStudent : Screen("edit_student/{studentId}", "Edit Student") {
        fun createRoute(studentId: Int) = "edit_student/$studentId"
    }

    data object Settings : Screen("settings", "Settings", Icons.Default.Settings)

    data object StudentDetails : Screen("student_details/{studentId}", "Student Details") {
        fun createRoute(studentId: Int) = "student_details/$studentId"
    }

    data object About : Screen("about", "About", Icons.Default.Info)

}