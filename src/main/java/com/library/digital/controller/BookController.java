package com.library.digital.controller;

import com.library.digital.exception.ResourceNotFoundException;
import com.library.digital.model.Book;
import com.library.digital.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/books")
public class BookController {
    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    @GetMapping("")
    public ResponseEntity<List<Book>> getAllBooks() {
        List<Book> bookList = bookService.getAllBooks();
        return ResponseEntity.ok(bookList);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Book book = bookService.getBookById(id);
        if (book != null) {
            return ResponseEntity.ok(book);
        }
        // return ResponseEntity.notFound().build();
        throw new ResourceNotFoundException("Book with id " + id + " not found");
    }

    @PostMapping("")
    public ResponseEntity<Book> addBook(@RequestBody @Valid Book book) {
        Book newBook = bookService.addBook(book);
        return ResponseEntity.ok(newBook);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody @Valid Book book) {
        Book updatedBook = bookService.updateBook(id, book);
        if (updatedBook != null) {
            return ResponseEntity.ok(updatedBook);
        }
        // return ResponseEntity.notFound().build();
        throw new ResourceNotFoundException("Book with id " + id + " not found");
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteBook(@PathVariable Long id) {
        if ((bookService.deleteBook(id)).contains("deleted")) {
            return ResponseEntity.noContent().build();
        }
        // return ResponseEntity.notFound().build();
        throw new ResourceNotFoundException("Book with id " + id + " not found");

    }
}
