package com.example.books.controller;

import com.example.books.entity.Book;
import com.example.books.service.BookService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * REST-контроллер для управления книгами.
 * Выполняет CRUD-операции через BookService.
 */
@RestController
@RequestMapping("/api/books")
public class BookController {

    private final BookService bookService;

    public BookController(BookService bookService) {
        this.bookService = bookService;
    }

    // Получить список всех книг
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.findAll();
    }

    // Получить книгу по ID
    @GetMapping("/{id}")
    public Book getBook(@PathVariable Long id) {
        return bookService.findById(id);
    }

    // Добавить новую книгу
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Book addBook(@Valid @RequestBody Book newBook) {
        return bookService.save(newBook);
    }

    // Обновить данные существующей книги
    @PutMapping("/{id}")
    public Book modifyBook(@PathVariable Long id, @Valid @RequestBody Book updatedBook) {
        return bookService.edit(id, updatedBook);
    }

    // Удалить книгу
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void removeBook(@PathVariable Long id) {
        bookService.deleteById(id);
    }
}