package com.example.cqrs.booking.commands;

import java.math.BigDecimal;

public record BookRoomResult(
        Long bookingId,
        BigDecimal totalPrice,
        String status
) {}

