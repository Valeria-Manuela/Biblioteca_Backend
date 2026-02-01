package com.biblioteca.demo.Controller


import com.biblioteca.demo.Model.Book
import com.biblioteca.demo.Repository.BookRepository
import org.springframework.web.bind.annotation.*

@CrossOrigin(origins = ["*"])
@RestController
@RequestMapping("/api/books")
class BookController(private val bookRepository: BookRepository) {

    @GetMapping
    fun getAllBooks(): List<Book> = bookRepository.findAll()

    @PostMapping
    fun addBook(@RequestBody book: Book): Book = bookRepository.save(book)

    @GetMapping("/{id}")
    fun getBookById(@PathVariable id: String): Book {
        return bookRepository.findById(id).orElseThrow {
            RuntimeException("Livro não encontrado")
        }
    }
}