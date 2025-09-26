package com.example.libraryapi.service

import com.example.libraryapi.domain.Book
import com.example.libraryapi.dto.BookRequest
import com.example.libraryapi.dto.BookResponse
import com.example.libraryapi.repository.BookRepository
import org.springframework.stereotype.Service

@Service
class BookService(private val repository: BookRepository) {

    fun getAllBooks(): List<BookResponse> =
        repository.findAll().map { it.toResponse() }

    fun getBookById(id: Long): BookResponse =
        repository.findById(id).orElseThrow { RuntimeException("Book not found") }.toResponse()

    fun createBook(request: BookRequest): BookResponse {
        val book = Book(
            title = request.title,
            author = request.author,
            publishedDate = request.publishedDate,
            isbn = request.isbn
        )
        return repository.save(book).toResponse()
    }

    fun updateBook(id: Long, request: BookRequest): BookResponse {
        val book = repository.findById(id).orElseThrow { RuntimeException("Book not found") }
        book.title = request.title
        book.author = request.author
        book.publishedDate = request.publishedDate
        book.isbn = request.isbn
        return repository.save(book).toResponse()
    }

    fun deleteBook(id: Long) {
        if (!repository.existsById(id)) throw RuntimeException("Book not found")
        repository.deleteById(id)
    }

    private fun Book.toResponse() = BookResponse(
        id = this.id,
        title = this.title,
        author = this.author,
        publishedDate = this.publishedDate,
        isbn = this.isbn,
        available = this.available
    )
}
