package com.example.cqrs.booking.queries;

public record GetAvailableRoomsQuery(
        java.time.LocalDate checkIn,
        java.time.LocalDate checkOut
) {
}
