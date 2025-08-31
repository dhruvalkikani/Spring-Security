package org.example.service;

import org.example.model.Reservation;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ReservationService {
    private final Map<Long, Reservation> reservations = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong();

    public List<Reservation> getAllReservations() {
        return new ArrayList<>(reservations.values());
    }

    public Reservation createReservation(Long bookId, String username) {
        Reservation reservation = new Reservation(
                idGenerator.incrementAndGet(),
                bookId,
                username,
                LocalDateTime.now(),
                "PENDING"
        );
        reservations.put(reservation.getId(), reservation);
        return reservation;
    }

    public Optional<Reservation> approveReservation(Long id, boolean approved) {
        Reservation reservation = reservations.get(id);
        if (reservation != null) {
            reservation.setStatus(approved ? "APPROVED" : "REJECTED");
            return Optional.of(reservation);
        }
        return Optional.empty();
    }
}
