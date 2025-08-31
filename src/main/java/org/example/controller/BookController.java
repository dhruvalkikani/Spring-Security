package org.example.controller;

import org.example.model.Book;
import org.example.service.BookService;
import org.example.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
public class BookController {

    @Autowired
    private BookService bookService;

    @Autowired
    private ReservationService reservationService;

    @GetMapping("/books/public")
    @ResponseBody
    public List<Book> getPublicBooks() {
        return bookService.getPublicBooks();
    }

    @GetMapping("/books")
    public String getAllBooks(Model model) {
        model.addAttribute("books", bookService.getAllBooks());
        return "books";
    }

    @GetMapping("/books/{id}")
    @ResponseBody
    public Book getBook(@PathVariable Long id) {
        return bookService.getBookById(id).orElse(null);
    }

    @PostMapping("/books/{id}/reserve")
    @ResponseBody
    public String reserveBook(@PathVariable Long id) {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        reservationService.createReservation(id, auth.getName());
        return "Book reserved successfully";
    }

    @PostMapping("/books")
    @ResponseBody
    public Book addBook(@RequestBody Book book) {
        return bookService.addBook(book);
    }

    @PutMapping("/books/{id}")
    @ResponseBody
    public Book updateBook(@PathVariable Long id, @RequestBody Book book) {
        book.setId(id);
        return bookService.updateBook(book);
    }

    @DeleteMapping("/books/{id}")
    @ResponseBody
    public String deleteBook(@PathVariable Long id) {
        boolean deleted = bookService.deleteBook(id);
        return deleted ? "Book deleted successfully" : "Book not found";
    }

    @GetMapping("/reservations")
    @ResponseBody
    public Object getAllReservations() {
        return reservationService.getAllReservations();
    }

    @PostMapping("/reservations/{id}/approve")
    @ResponseBody
    public String approveReservation(@PathVariable Long id, @RequestParam boolean approved) {
        reservationService.approveReservation(id, approved);
        return "Reservation " + (approved ? "approved" : "rejected");
    }
}
