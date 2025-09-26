package com.example.libraryapi.domain

import jakarta.persistence.*
import java.time.LocalDate

@Entity
@Table(name = "books")
data class Book(
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    val id: Long = 0,

    var title: String,
    var author: String,
    var publishedDate: LocalDate,
    var isbn: String,
    var available: Boolean = true
)
