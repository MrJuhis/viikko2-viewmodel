package com.example.kotlinperusteet.domain

import java.time.LocalDate

object TaskRepository {

    val mockTasks = listOf(
        Task(1, "Osta maitoa", "Käy kaupassa", 1, LocalDate.now().plusDays(1), false),
        Task(2, "Koodaa", "Compose-harjoitus", 3, LocalDate.now().plusDays(3), false),
        Task(3, "Siivoa", "Imuroi", 2, LocalDate.now().plusDays(2), true),
        Task(4, "Treeni", "Jalkapäivä", 2, LocalDate.now().plusDays(1), false),
        Task(5, "Lue", "Kirja 30 min", 1, LocalDate.now().plusDays(5), true)
    )
}
