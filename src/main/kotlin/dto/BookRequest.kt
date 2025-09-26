package com.example.libraryapi.dto

import jakarta.validation.constraints.NotBlank
import jakarta.validation.constraints.Size
import java.time.LocalDate

data class BookRequest(
    @field:NotBlank @field:Size(min = 3, max = 100)
    val title: String,

    @field:NotBlank
    val author: String,

    val publishedDate: LocalDate,
    val isbn: String
)
