package com.example.cqrs.booking.domain;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@Entity
@Table(name = "bookings")
public class Booking {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "room_id", nullable = false)
    private Room room;

    @Column(name = "guest_name", nullable = false)
    private String guestName;

    @Column(name="check_in", nullable = false)
    private LocalDate checkIn;

    @Column(name="check_out", nullable = false)
    private LocalDate checkOut;

    @Enumerated(EnumType.STRING)
    @Column(name="status", nullable = false)
    private BookingStatus status;

    @Column(name="total_price", nullable = false, precision = 10, scale = 2)
    private BigDecimal totalPrice;

    @Column(name="created_at", nullable = false)
    private LocalDate createdAt;

    protected Booking() {}

    public static Booking confirm(Room room, String guestName, LocalDate checkIn, LocalDate checkOut) {
        if (!checkOut.isAfter(checkIn)) {
            throw new IllegalArgumentException("checkOut date must be after checkIn date");
        }
        long nights = ChronoUnit.DAYS.between(checkIn, checkOut);

        Booking booking = new Booking();
        booking.room = room;
        booking.guestName = guestName;
        booking.checkIn = checkIn;
        booking.checkOut = checkOut;
        booking.status = BookingStatus.CONFIRMED;
        booking.totalPrice = room.getPricePerNight().multiply(BigDecimal.valueOf(nights));
        booking.createdAt = LocalDate.from(Instant.now());
        return booking;
    }

    public Long getId() {
        return id;
    }

    public Room getRoom() {
        return room;
    }

    public String getGuestName() {
        return guestName;
    }

    public LocalDate getCheckIn() {
        return checkIn;
    }

    public LocalDate getCheckOut() {
        return checkOut;
    }

    public BookingStatus getStatus() {
        return status;
    }

    public BigDecimal getTotalPrice() {
        return totalPrice;
    }

    public LocalDate getCreatedAt() {
        return createdAt;
    }
}
