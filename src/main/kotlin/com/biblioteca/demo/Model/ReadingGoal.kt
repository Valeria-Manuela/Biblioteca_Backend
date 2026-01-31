package com.biblioteca.demo.Model

import jakarta.persistence.Entity
import jakarta.persistence.Id
import java.util.UUID
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@Entity
data class ReadingGoal(
    @Id
    val id: String = UUID.randomUUID().toString(),
    val title: String = "",
    val createdAt: String = LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")),
    var isCompleted: Boolean = false
)