package com.example.rzcx.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.PersonAdd
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.rzcx.components.ActionCard
import com.example.rzcx.components.DashboardCard

data class DashboardItem(
    val title: String,
    val icon: ImageVector,
    val onClick: () -> Unit
)

@Composable
fun DashboardScreen(
    totalStudents: Int,
    onStudentsClick: () -> Unit,
    onAddStudentClick: () -> Unit,
    onSettingsClick: () -> Unit
) {
    val dashboardItems = listOf(
        DashboardItem(
            title = "View Students",
            icon = Icons.Default.Group,
            onClick = onStudentsClick
        ),
        DashboardItem(
            title = "Add Student",
            icon = Icons.Default.PersonAdd,
            onClick = onAddStudentClick
        ),
        DashboardItem(
            title = "App Settings",
            icon = Icons.Default.Settings,
            onClick = onSettingsClick
        )
    )

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddStudentClick,
                icon = { Icon(Icons.Default.PersonAdd, null) },
                text = { Text("New Student") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            Text(
                text = "Welcome Back!",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary
            )

            Text(
                text = "Overview of your student database",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            Spacer(modifier = Modifier.height(24.dp))

            DashboardCard(
                title = "Total Enrolled Students",
                value = totalStudents.toString(),
                icon = Icons.Default.Group
            )

            Spacer(modifier = Modifier.height(32.dp))

            Text(
                text = "Quick Actions",
                style = MaterialTheme.typography.titleLarge,
                fontWeight = FontWeight.SemiBold
            )

            Spacer(modifier = Modifier.height(16.dp))

            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                horizontalArrangement = Arrangement.spacedBy(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                items(dashboardItems) { item ->
                    ActionCard(
                        title = item.title,
                        icon = item.icon,
                        onClick = item.onClick
                    )
                }
            }
        }
    }
}
