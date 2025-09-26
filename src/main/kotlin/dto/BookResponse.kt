package com.example.libraryapi.dto

import java.time.LocalDate

data class BookResponse(
    val id: Long,
    val title: String,
    val author: String,
    val publishedDate: LocalDate,
    val isbn: String,
    val available: Boolean
)
