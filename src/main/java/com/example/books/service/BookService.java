package com.example.books.service;

import com.example.books.entity.Book;
import com.example.books.repository.BookRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class BookService {

    private final BookRepository repository;

    public BookService(BookRepository repository) {
        this.repository = repository;
    }

    public List<Book> findAll() {
        return repository.findAll();
    }

    public Book findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Книга не найдена"));
    }

    public Book save(Book book) {
        book.setId(null);
        return repository.save(book);
    }

    public Book edit(Long id, Book changes) {
        Book existing = findById(id);
        existing.setTitle(changes.getTitle());
        existing.setAuthor(changes.getAuthor());
        existing.setYear(changes.getYear());
        existing.setDescription(changes.getDescription());
        return repository.save(existing);
    }

    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new EntityNotFoundException("Книга не найдена для удаления");
        }
        repository.deleteById(id);
    }
}
