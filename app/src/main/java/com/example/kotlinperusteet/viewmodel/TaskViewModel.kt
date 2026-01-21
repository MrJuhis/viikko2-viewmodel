package com.example.kotlinperusteet.viewmodel
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.kotlinperusteet.domain.*
import java.time.LocalDate
import kotlin.collections.listOf

enum class TaskFilter { ALL, DONE, NOT_DONE }

class TaskViewModel : ViewModel() {

    var tasks by mutableStateOf(listOf<Task>())
        private set

    init {
        tasks = listOf(
            Task(1, "Osta maitoa", "Käy kaupassa", 1, LocalDate.now().plusDays(1), false),
            Task(2, "Koodaa", "Compose-harjoitus", 3, LocalDate.now().plusDays(3), false),
            Task(3, "Siivoa", "Imuroi", 2, LocalDate.now().plusDays(2), true),
            Task(4, "Treeni", "Jalkapäivä", 2, LocalDate.now().plusDays(1), false),
            Task(5, "Lue", "Kirja 30 min", 1, LocalDate.now().plusDays(5), true)
        )
    }

    fun addTask(task: Task) {
        tasks = addTask(tasks, task)
    }

    fun toggleDone(id: Int) {
        tasks = toggleDone(tasks, id)
    }

    fun removeTask(id: Int) {
        tasks = tasks.filter { it.id != id }
    }

    fun showDone() {
        tasks = filterByDone(tasks, true)
    }

    fun showNotDone() {
        tasks = filterByDone(tasks, false)
    }

    fun sortByDate() {
        tasks = sortByDueDate(tasks)
    }

    fun showAll() {
        tasks = TaskRepository.mockTasks
    }
}
