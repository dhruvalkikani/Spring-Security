package org.example.service;

import org.springframework.security.access.prepost.PreAuthorize;
import org.example.model.Book;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    private final Map<Long, Book> books = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public BookService() {
        // Initialize with sample books
        addBook(new Book(nextId(), "The Great Gatsby", "F. Scott Fitzgerald", "978-0-7432-7356-5", true));
        addBook(new Book(nextId(), "To Kill a Mockingbird", "Harper Lee", "978-0-06-112008-4", true));
        addBook(new Book(nextId(), "1984", "George Orwell", "978-0-452-28423-4", false));
        addBook(new Book(nextId(), "Pride and Prejudice", "Jane Austen", "978-0-14-143951-8", true));
    }

    public List<Book> getAllBooks() {
        return new ArrayList<>(books.values());
    }

    public List<Book> getPublicBooks() {
        return books.values().stream()
                .map(book -> new Book(book.getId(), book.getTitle(), book.getAuthor(), "", book.isAvailable()))
                .toList();
    }

    public Optional<Book> getBookById(Long id) {
        return Optional.ofNullable(books.get(id));
    }

    @PreAuthorize("hasRole('LIBRARIAN') or hasRole('ADMIN')")
    public Book addBook(Book book) {
        if (book.getId() == null) {
            book.setId(nextId());
        }
        books.put(book.getId(), book);
        return book;
    }

    @PreAuthorize("hasRole('LIBRARIAN') or hasRole('ADMIN')")
    public Book updateBook(Book book) {
        books.put(book.getId(), book);
        return book;
    }

    @PostAuthorize("hasRole('ADMIN')")
    public boolean deleteBook(Long id) {
        return books.remove(id) != null;
    }

    private Long nextId() {
        return idGenerator.incrementAndGet();
    }
}
