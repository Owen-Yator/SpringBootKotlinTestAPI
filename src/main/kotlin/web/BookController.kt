package com.example.demo

import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.RestController

@RestController
class BookController {

    @GetMapping("/books")
    fun getBooks(): List<String> {
        return listOf("Book One", "Book Two", "Book Three")
    }
}
