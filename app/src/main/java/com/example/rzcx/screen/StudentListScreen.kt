package com.example.rzcx.screen

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Sort
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.rzcx.components.EmptyState
import com.example.rzcx.components.SearchBarComponent
import com.example.rzcx.components.StudentBottomSheet
import com.example.rzcx.components.StudentListItem
import com.example.rzcx.model.Student

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentListScreen(
    students: List<Student>,
    onStudentClick: (Int) -> Unit,
    onEditClick: (Int) -> Unit,
    onDeleteClick: (Int) -> Unit,
    onAddStudentClick: () -> Unit
) {
    var searchQuery by remember { mutableStateOf("") }
    var sortAscending by remember { mutableStateOf(true) }
    var selectedStudent by remember { mutableStateOf<Student?>(null) }
    var showBottomSheet by remember { mutableStateOf(false) }
    var showDeleteDialog by remember { mutableStateOf(false) }

    val filteredStudents = students.filter {
        it.name.contains(searchQuery, ignoreCase = true) ||
                it.course.contains(searchQuery, ignoreCase = true) ||
                it.phone.contains(searchQuery, ignoreCase = true)
    }.let {
        if (sortAscending) it.sortedBy { s -> s.name } else it.sortedByDescending { s -> s.name }
    }

    Scaffold(
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddStudentClick,
                icon = { Icon(Icons.Default.Add, null) },
                text = { Text("Add Student") }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(padding)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 8.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Box(modifier = Modifier.weight(1f)) {
                    SearchBarComponent(
                        query = searchQuery,
                        onQueryChange = { searchQuery = it }
                    )
                }
                
                var showSortMenu by remember { mutableStateOf(false) }
                Box {
                    IconButton(onClick = { showSortMenu = true }) {
                        Icon(Icons.Default.Sort, contentDescription = "Sort")
                    }
                    DropdownMenu(
                        expanded = showSortMenu,
                        onDismissRequest = { showSortMenu = false }
                    ) {
                        DropdownMenuItem(
                            text = { Text("Name A-Z") },
                            onClick = {
                                sortAscending = true
                                showSortMenu = false
                            }
                        )
                        DropdownMenuItem(
                            text = { Text("Name Z-A") },
                            onClick = {
                                sortAscending = false
                                showSortMenu = false
                            }
                        )
                    }
                }
            }

            if (filteredStudents.isEmpty()) {
                EmptyState(
                    title = if (searchQuery.isEmpty()) "No Students Found" else "No matches found",
                    message = if (searchQuery.isEmpty()) "Tap the Add Student button to create your first student." else "Try adjusting your search query."
                )
            } else {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredStudents) { student ->
                        StudentListItem(
                            student = student,
                            onClick = {
                                selectedStudent = student
                                showBottomSheet = true
                            }
                        )
                    }
                }
            }
        }
    }

    if (showBottomSheet && selectedStudent != null) {
        StudentBottomSheet(
            student = selectedStudent!!,
            onViewClick = { id ->
                showBottomSheet = false
                onStudentClick(id)
            },
            onEditClick = { id ->
                showBottomSheet = false
                onEditClick(id)
            },
            onDeleteClick = { _ ->
                showBottomSheet = false
                showDeleteDialog = true
            },
            onDismiss = {
                showBottomSheet = false
            }
        )
    }

    if (showDeleteDialog && selectedStudent != null) {
        DeleteConfirmationDialog(
            onConfirm = {
                showDeleteDialog = false
                onDeleteClick(selectedStudent!!.id)
                selectedStudent = null
            },
            onDismiss = {
                showDeleteDialog = false
            }
        )
    }
}
