package org.example.model;

import java.time.LocalDateTime;

public class Reservation {
    private Long id;
    private Long bookId;
    private String username;
    private LocalDateTime reservationDate;
    private String status; // PENDING, APPROVED, REJECTED

    public Reservation() {}

    public Reservation(Long id, Long bookId, String username, LocalDateTime reservationDate, String status) {
        this.id = id;
        this.bookId = bookId;
        this.username = username;
        this.reservationDate = reservationDate;
        this.status = status;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Long getBookId() { return bookId; }
    public void setBookId(Long bookId) { this.bookId = bookId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public LocalDateTime getReservationDate() { return reservationDate; }
    public void setReservationDate(LocalDateTime reservationDate) { this.reservationDate = reservationDate; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
}
