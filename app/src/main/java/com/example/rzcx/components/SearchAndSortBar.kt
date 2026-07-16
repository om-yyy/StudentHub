package com.example.rzcx.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowDropDown
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SearchAndSortBar(
    searchText: String,
    onSearchChange: (String) -> Unit,
    selectedSort: String,
    onSortSelected: (String) -> Unit
) {

    var expanded by remember { mutableStateOf(false) }

    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(16.dp),

        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {

        OutlinedTextField(
            value = searchText,
            onValueChange = onSearchChange,
            modifier = Modifier.weight(1f),
            singleLine = true,
            placeholder = {
                Text("Search...")
            },
            leadingIcon = {
                Icon(Icons.Default.Search, null)
            }
        )

        Box {

            FilledTonalButton(
                onClick = {
                    expanded = true
                }
            ) {

                Text(selectedSort)

                Icon(
                    Icons.Default.ArrowDropDown,
                    contentDescription = null
                )

            }

            DropdownMenu(
                expanded = expanded,
                onDismissRequest = {
                    expanded = false
                }
            ) {

                DropdownMenuItem(
                    text = { Text("A-Z") },
                    onClick = {
                        onSortSelected("A-Z")
                        expanded = false
                    }
                )

                DropdownMenuItem(
                    text = { Text("Z-A") },
                    onClick = {
                        onSortSelected("Z-A")
                        expanded = false
                    }
                )

            }

        }

    }

}