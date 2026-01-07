package com.example.letsdoit_tugasbesar.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.TextFieldValue
import androidx.compose.ui.unit.dp
import com.example.letsdoit_tugasbesar.data.model.Task
import com.example.letsdoit_tugasbesar.data.model.TaskPriority
import com.example.letsdoit_tugasbesar.data.model.TaskStatus
import com.example.letsdoit_tugasbesar.ui.viewmodel.TaskViewModel
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddEditTaskScreen(
    viewModel: TaskViewModel,
    taskId: String?,
    onNavigateBack: () -> Unit
) {
    var title by remember { mutableStateOf(TextFieldValue("")) }
    var description by remember { mutableStateOf(TextFieldValue("")) }
    val selectedTask by viewModel.selectedTask.collectAsState()

    LaunchedEffect(taskId) {
        if (taskId != null) {
            viewModel.getTaskById(taskId)
        } else {
            viewModel.clearSelectedTask()
        }
    }

    LaunchedEffect(selectedTask) {
        selectedTask?.let {
            title = TextFieldValue(it.title)
            description = TextFieldValue(it.description)
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (taskId == null) "Tambah Tugas" else "Edit Tugas"
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = Color.White,
                    navigationIconContentColor = Color.White
                )
            )
        }
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .padding(16.dp)
                .fillMaxSize(),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedTextField(
                value = title,
                onValueChange = { title = it },
                label = { Text("Judul Tugas") },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = description,
                onValueChange = { description = it },
                label = { Text("Deskripsi") },
                modifier = Modifier.fillMaxWidth(),
                minLines = 3
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    val baseTask = selectedTask
                    val task = Task(
                        id = baseTask?.id,
                        title = title.text,
                        description = description.text,
                        dueDate = baseTask?.dueDate ?: SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).format(Date()),
                        status = baseTask?.status ?: TaskStatus.PENDING,
                        priority = baseTask?.priority ?: TaskPriority.MEDIUM
                    )

                    if (taskId == null) {
                        viewModel.createTask(task)
                    } else {
                        viewModel.updateTask(taskId, task)
                    }
                    // Pastikan daftar terbarui saat kembali ke Home
                    viewModel.loadTasks()
                    onNavigateBack()
                },
                modifier = Modifier.align(Alignment.End),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                )
            ) {
                Text(
                    text = if (taskId == null) "Simpan" else "Perbarui",
                    color = Color.White
                )
            }
        }
    }
}
