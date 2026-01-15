package com.library.digital.service;

import com.library.digital.model.Book;
import com.library.digital.repository.BookRepository;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Service
public class BookService {
    private final BookRepository bookRepository;

    public BookService(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }
    @PostConstruct
    public void initializeBooks() {
        if (bookRepository.count() == 0) {
            List<Book> books = List.of(
                    new Book("Effective Java", "Joshua Bloch", new Date(108, 4, 27)),
                    new Book("Clean Code", "Robert C. Martin", new Date(108, 7, 1)),
                    new Book("Java Concurrency in Practice", "Brian Goetz", new Date(106, 4, 19)),
                    new Book("Design Patterns", "Gang of Four", new Date(94, 10, 10)),
                    new Book("The Java Programming Language", "James Gosling", new Date(105, 5, 1))
            );
            bookRepository.saveAll(books);
        }
    }

    public List<Book> getAllBooks() {
        return bookRepository.findAll();
    }

    public Book getBookById(Long id) {
        return bookRepository.findById(id).orElse(null);
    }

    public Book addBook(Book book) {
        return bookRepository.save(book);
    }

    public Book updateBook(Long id, Book book) {
        Book updatingBook = bookRepository.findById(id).orElse(null);
        if (updatingBook != null) {
            updatingBook.setTitle(book.getTitle());
            updatingBook.setAuthor(book.getAuthor());
            updatingBook.setPublicationDate(book.getPublicationDate());
            updatingBook.setAvailable(book.isAvailable());
            return bookRepository.save(updatingBook);
        }
        return null;
    }

    public String deleteBook(Long id) {
        if (bookRepository.existsById(id)) {
            bookRepository.deleteById(id);
            return "Book with id " + id + " is deleted";
        }
        return "Book with id " + id + " is not found";
    }
}
