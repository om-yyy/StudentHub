package com.example.rzcx.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarDuration
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.rzcx.data.StudentRepository
import com.example.rzcx.screen.AboutScreen
import com.example.rzcx.screen.AddEditStudentScreen
import com.example.rzcx.screen.DashboardScreen
import com.example.rzcx.screen.SettingsScreen
import com.example.rzcx.screen.StudentDetailsScreen
import com.example.rzcx.screen.StudentListScreen
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppNavigation(
    darkMode: Boolean,
    onDarkModeChange: (Boolean) -> Unit
) {
    val navController = rememberNavController()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)
    val scope = rememberCoroutineScope()
    val snackbarHostState = remember { SnackbarHostState() }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    val drawerScreens = listOf(
        Screen.Dashboard,
        Screen.Students,
        Screen.AddStudent,
        Screen.Settings,
        Screen.About
    )

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Text(
                    "Student Manager",
                    modifier = Modifier.padding(16.dp),
                    style = androidx.compose.material3.MaterialTheme.typography.headlineSmall
                )
                drawerScreens.forEach { screen ->
                    NavigationDrawerItem(
                        label = { Text(screen.title) },
                        selected = currentRoute == screen.route,
                        onClick = {
                            navController.navigate(screen.route) {
                                popUpTo(Screen.Dashboard.route) {
                                    saveState = true
                                }
                                launchSingleTop = true
                                restoreState = true
                            }
                            scope.launch { drawerState.close() }
                        },
                        icon = { screen.icon?.let { Icon(it, null) } },
                        modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
                    )
                }
            }
        }
    ) {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                if (currentRoute in drawerScreens.map { it.route }) {
                    TopAppBar(
                        title = {
                            val title = drawerScreens.find { it.route == currentRoute }?.title ?: "RZCX"
                            Text(title)
                        },
                        navigationIcon = {
                            IconButton(onClick = { scope.launch { drawerState.open() } }) {
                                Icon(Icons.Default.Menu, "Menu")
                            }
                        }
                    )
                }
            }
        ) { padding ->
            NavHost(
                navController = navController,
                startDestination = Screen.Dashboard.route,
                modifier = Modifier.padding(padding)
            ) {
                composable(Screen.Dashboard.route) {
                    DashboardScreen(
                        totalStudents = StudentRepository.getAllStudents().size,
                        onStudentsClick = { navController.navigate(Screen.Students.route) },
                        onAddStudentClick = { navController.navigate(Screen.AddStudent.route) },
                        onSettingsClick = { navController.navigate(Screen.Settings.route) }
                    )
                }

                composable(Screen.Students.route) {
                    StudentListScreen(
                        students = StudentRepository.getAllStudents(),
                        onStudentClick = { id ->
                            navController.navigate(Screen.StudentDetails.createRoute(id))
                        },
                        onEditClick = { id ->
                            navController.navigate(Screen.EditStudent.createRoute(id))
                        },
                        onDeleteClick = { id ->
                            StudentRepository.deleteStudent(id)
                            scope.launch {
                                snackbarHostState.showSnackbar("Student Deleted Successfully")
                            }
                        },
                        onAddStudentClick = {
                            navController.navigate(Screen.AddStudent.route)
                        }
                    )
                }

                composable(Screen.AddStudent.route) {
                    AddEditStudentScreen(
                        onSave = { student ->
                            StudentRepository.addStudent(student)
                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    message = "Student Added Successfully",
                                    duration = SnackbarDuration.Short
                                )
                            }
                            navController.popBackStack()
                        },
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(
                    route = Screen.EditStudent.route,
                    arguments = listOf(navArgument("studentId") { type = NavType.IntType })
                ) { backStackEntry ->
                    val studentId = backStackEntry.arguments?.getInt("studentId")
                    val student = studentId?.let { StudentRepository.getStudentById(it) }
                    AddEditStudentScreen(
                        student = student,
                        onSave = { updatedStudent ->
                            StudentRepository.updateStudent(updatedStudent)
                            scope.launch {
                                snackbarHostState.showSnackbar(
                                    message = "Student Updated Successfully",
                                    duration = SnackbarDuration.Short
                                )
                            }
                            navController.popBackStack()
                        },
                        onBack = { navController.popBackStack() }
                    )
                }

                composable(Screen.Settings.route) {
                    SettingsScreen(
                        darkMode = darkMode,
                        onDarkModeChange = onDarkModeChange,
                        onAboutClick = { navController.navigate(Screen.About.route) }
                    )
                }

                composable(
                    route = Screen.StudentDetails.route,
                    arguments = listOf(navArgument("studentId") { type = NavType.IntType })
                ) { backStackEntry ->
                    val studentId = backStackEntry.arguments?.getInt("studentId")
                    val student = studentId?.let { StudentRepository.getStudentById(it) }
                    student?.let {
                        StudentDetailsScreen(
                            student = it,
                            onBack = { navController.popBackStack() },
                            onEdit = { id -> navController.navigate(Screen.EditStudent.createRoute(id)) },
                            onDelete = { id ->
                                StudentRepository.deleteStudent(id)
                                scope.launch {
                                    snackbarHostState.showSnackbar("Student Deleted Successfully")
                                }
                                navController.popBackStack()
                            }
                        )
                    }
                }

                composable(Screen.About.route) {
                    AboutScreen(onBack = { navController.popBackStack() })
                }
            }
        }
    }
}
