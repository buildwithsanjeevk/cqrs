package com.example.cqrs.booking.queries;

import java.math.BigDecimal;

public record AvailableRoomView(
        Long roomId,
        String roomNumber,
        String roomType,
        BigDecimal pricePerNight
) {
}
