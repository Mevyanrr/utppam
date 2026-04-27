package com.example.utppam.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.utppam.model.Todo
import com.example.utppam.viewmodel.TodoViewModel

val TealCustom = Color(0xFF00897B)

@Composable
fun HomeScreen(viewModel: TodoViewModel, onNavigateToDetail: (Int) -> Unit) {
    var text by remember { mutableStateOf("") }
    var todoToDelete by remember { mutableStateOf<Todo?>(null) }

    val sortedList = viewModel.todoList.sortedBy { it.isCompleted }

    if (todoToDelete != null) {
        AlertDialog(
            onDismissRequest = { todoToDelete = null },
            title = { Text("Hapus Tugas", fontWeight = FontWeight.Bold, color = TealCustom) },
            text = { Text("Yakin ingin menghapus '${todoToDelete?.title}'?") },
            confirmButton = {
                Button(
                    onClick = {
                        viewModel.deleteTodo(todoToDelete!!)
                        todoToDelete = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color.Red)
                ) { Text("Hapus") }
            },
            dismissButton = {
                TextButton(onClick = { todoToDelete = null }) {
                    Text("Batal", color = TealCustom)
                }
            }
        )
    }

    Surface(modifier = Modifier.fillMaxSize(), color = Color(0xFFF5F5F5)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("Daftar Tugas Harian", style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold, color = TealCustom)

            OutlinedTextField(
                value = text, onValueChange = { text = it }, label = { Text("Apa yang ingin dikerjakan?") },
                modifier = Modifier.fillMaxWidth(),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = TealCustom, focusedLabelColor = TealCustom)
            )

            Button(
                onClick = { viewModel.addTodo(text); text = "" },
                modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = TealCustom)
            ) { Text("Tambah Tugas") }

            // Gunakan sortedList di sini
            LazyColumn {
                items(sortedList) { todo ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable { onNavigateToDetail(todo.id) },
                        elevation = CardDefaults.cardElevation(4.dp),
                        colors = CardDefaults.cardColors(containerColor = if (todo.isCompleted) Color.LightGray else Color.White)
                    ) {
                        Row(modifier = Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                todo.title,
                                modifier = Modifier.weight(1f),
                                color = if (todo.isCompleted) Color.Gray else Color.Black
                            )
                            Checkbox(
                                checked = todo.isCompleted,
                                onCheckedChange = { viewModel.toggleStatus(todo.id) },
                                colors = CheckboxDefaults.colors(checkedColor = TealCustom)
                            )
                            IconButton(onClick = { todoToDelete = todo }) {
                                Icon(Icons.Default.Delete, contentDescription = "Hapus", tint = Color.Red)
                            }
                        }
                    }
                }
            }
        }
    }
}