package com.biblioteca.demo.Model

import jakarta.persistence.Entity
import jakarta.persistence.GeneratedValue
import jakarta.persistence.GenerationType
import jakarta.persistence.Id
import jakarta.persistence.Table

@Entity
@Table(name = "books")
data class Book(
    @Id val id: String = java.util.UUID.randomUUID().toString(),
    val title: String = "",
    val author: String = "",
    val coverUrl: String = "",
    val description: String = ""
)