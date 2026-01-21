package com.example.kotlinperusteet

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.kotlinperusteet.domain.Task
import com.example.kotlinperusteet.viewmodel.TaskViewModel
import java.time.LocalDate

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun Home(taskViewModel: TaskViewModel = viewModel()) {

    var newTaskTitle by remember { mutableStateOf("") }

    Scaffold(
        containerColor = Color.Black,
        topBar = {
            CenterAlignedTopAppBar(
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Black,
                ),
                title = { Text("Quest List", color = Color.White) }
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
                    .padding(8.dp),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                Button(onClick = { taskViewModel.showAll() }) {
                    Text("Kaikki")
                }
                Button(onClick = { taskViewModel.showDone() }) {
                    Text("Tehdyt")
                }
                Button(onClick = { taskViewModel.showNotDone() }) {
                    Text("Kesken")
                }
                Button(onClick = { taskViewModel.sortByDate() }) {
                    Text("Järjestä")
                }
            }

            Row(
                modifier = Modifier.padding(8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextField(
                    value = newTaskTitle,
                    onValueChange = { newTaskTitle = it },
                    modifier = Modifier.weight(1f),
                    placeholder = { Text("Uusi tehtävä") }
                )

                Spacer(modifier = Modifier.width(8.dp))

                Button(onClick = {
                    if (newTaskTitle.isNotBlank()) {
                        taskViewModel.addTask(
                            Task(
                                id = taskViewModel.tasks.size + 1,
                                title = newTaskTitle,
                                description = "",
                                priority = 1,
                                dueDate = LocalDate.now(),
                                done = false
                            )
                        )
                        newTaskTitle = ""
                    }
                }) {
                    Text("Lisää")
                }
            }

            LazyColumn {
                items(taskViewModel.tasks) { task ->
                    Row(
                        modifier = Modifier.padding(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Checkbox(
                            checked = task.done,
                            onCheckedChange = {
                                taskViewModel.toggleDone(task.id)
                            }
                        )

                        Text(
                            modifier = Modifier.weight(1f),
                            color = Color.White,
                            text = task.title
                        )

                        Button(onClick = {
                            taskViewModel.removeTask(task.id)
                        }) {
                            Text("Poista")
                        }
                    }
                }
            }
        }
    }
}
