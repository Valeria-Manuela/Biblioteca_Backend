package com.biblioteca.demo.Repository

import com.biblioteca.demo.Model.Book
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.stereotype.Repository

@Repository
interface BookRepository : JpaRepository<Book, String>