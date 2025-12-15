package com.example.taskhabittracker

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import com.example.taskhabittracker.data.entity.TaskEntity

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AllTasksScreen(viewModel: TaskViewModel) {
    val allTasks by viewModel.allTasks.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("All Habits & Tasks") }) }
    ) { padding ->
        if (allTasks.isEmpty()) {
            Box(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("Nothing here yet. Add your first habit from Today tab.")
            }
        } else {
            LazyColumn(
                modifier = Modifier
                    .padding(padding)
                    .fillMaxSize()
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(allTasks, key = { it.id }) { task ->
                    AllTaskRow(
                        task = task,
                        onDelete = { viewModel.deleteTask(task) }
                    )
                }
            }
        }
    }
}

@Composable
fun AllTaskRow(task: TaskEntity, onDelete: () -> Unit) {
    ElevatedCard(
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(task.title, style = MaterialTheme.typography.titleMedium)
                TextButton(onClick = onDelete) {
                    Text("Delete")
                }
            }
            if (task.description.isNotBlank()) {
                Text(task.description, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}