package com.example.jc_app.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import com.example.jc_app.model.TodoItem
import com.example.jc_app.theme.AppShapes
import com.example.jc_app.theme.AppTypography

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoScreen(viewModel: TodoViewModel) {

    val items by viewModel.items.collectAsState(initial = emptyList())

    var newText by remember { mutableStateOf("") }
    var editingItem by remember { mutableStateOf<TodoItem?>(null) }
    var editingText by remember { mutableStateOf("") }

    val colors = MaterialTheme.colorScheme

    Scaffold(
        containerColor = colors.background,
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        "Список задач",
                        style = AppTypography.headlineSmall
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = colors.primaryContainer,
                    titleContentColor = colors.onPrimaryContainer
                )
            )
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .padding(innerPadding)
                .fillMaxSize()
                .imePadding()
                .padding(16.dp)
        ) {

            Card(
                shape = AppShapes.large,
                colors = CardDefaults.cardColors(
                    containerColor = colors.surface
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier.padding(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {

                    OutlinedTextField(
                        value = newText,
                        onValueChange = { newText = it },
                        modifier = Modifier.weight(1f),
                        label = {
                            Text(
                                "Новая задача",
                                style = AppTypography.labelLarge
                            )
                        },
                        singleLine = true,
                        shape = AppShapes.medium
                    )

                    Spacer(modifier = Modifier.width(8.dp))

                    Button(
                        onClick = {
                            val text = newText.trim()
                            if (text.isNotEmpty()) {
                                viewModel.add(text)
                                newText = ""
                            }
                        },
                        shape = AppShapes.medium,
                        colors = ButtonDefaults.buttonColors(
                            containerColor = colors.primary
                        )
                    ) {
                        Text(
                            "Добавить",
                            style = AppTypography.labelLarge,
                            color = colors.onPrimary
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            if (items.isEmpty()) {

                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        "Список пуст",
                        style = AppTypography.bodyLarge,
                        color = colors.onBackground.copy(alpha = 0.6f)
                    )
                }

            } else {

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(items, key = { it.id }) { item ->
                        TodoRow(
                            item = item,
                            onToggle = { viewModel.toggleDone(item) },
                            onDelete = { viewModel.delete(item) },
                            onEdit = {
                                editingItem = item
                                editingText = item.text
                            }
                        )
                    }
                }
            }
        }
    }

    editingItem?.let { item ->
        AlertDialog(
            onDismissRequest = { editingItem = null },
            containerColor = colors.surface,
            title = {
                Text(
                    "Редактирование",
                    style = AppTypography.titleMedium
                )
            },
            text = {
                OutlinedTextField(
                    value = editingText,
                    onValueChange = { editingText = it },
                    label = { Text("Текст") },
                    singleLine = true,
                    shape = AppShapes.medium
                )
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        val text = editingText.trim()
                        if (text.isNotEmpty()) {
                            viewModel.updateText(item, text)
                        }
                        editingItem = null
                    }
                ) {
                    Text("Сохранить", color = colors.primary)
                }
            },
            dismissButton = {
                TextButton(
                    onClick = { editingItem = null }
                ) {
                    Text("Отмена", color = colors.onSurface.copy(alpha = 0.6f))
                }
            }
        )
    }
}

@Composable
private fun TodoRow(
    item: TodoItem,
    onToggle: () -> Unit,
    onDelete: () -> Unit,
    onEdit: () -> Unit
) {

    val colors = MaterialTheme.colorScheme

    val textStyle = if (item.isDone) {
        AppTypography.bodyLarge.copy(
            textDecoration = TextDecoration.LineThrough
        )
    } else AppTypography.bodyLarge

    val alpha = if (item.isDone) 0.5f else 1f

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = AppShapes.medium,
        colors = CardDefaults.cardColors(
            containerColor = colors.surface
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Checkbox(
                checked = item.isDone,
                onCheckedChange = { onToggle() },
                colors = CheckboxDefaults.colors(
                    checkedColor = colors.primary
                )
            )

            Spacer(modifier = Modifier.width(8.dp))

            Text(
                text = item.text,
                modifier = Modifier.weight(1f),
                style = textStyle,
                color = colors.onSurface.copy(alpha = alpha)
            )

            IconButton(onClick = onEdit) {
                Icon(
                    Icons.Default.Edit,
                    contentDescription = null,
                    tint = colors.primary
                )
            }

            IconButton(onClick = onDelete) {
                Icon(
                    Icons.Default.Delete,
                    contentDescription = null,
                    tint = colors.secondary
                )
            }
        }
    }
}
