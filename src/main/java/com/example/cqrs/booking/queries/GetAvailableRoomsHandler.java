package com.example.cqrs.booking.queries;

import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class GetAvailableRoomsHandler {
    private final JdbcClient jdbcClient;

    public GetAvailableRoomsHandler(JdbcClient jdbcClient) {
        this.jdbcClient = jdbcClient;
    }

    @Transactional(readOnly = true)
    public List<AvailableRoomView> handle(GetAvailableRoomsQuery query) {
        if (query.checkIn() == null || query.checkOut() == null
                || !query.checkOut().isAfter(query.checkIn())) {
            throw new IllegalArgumentException("checkOut date must be after checkIn date");
        }

        String sql = """
            SELECT r.id, r.room_number, r.room_type, r.price_per_night
            FROM rooms r
            WHERE NOT EXISTS (
                SELECT 1
                FROM bookings b
                WHERE b.room_id = r.id
                  AND b.status = 'CONFIRMED'
                  AND b.check_in < :checkOut
                  AND b.check_out > :checkIn
            )
            ORDER BY r.price_per_night ASC
            """;

        return jdbcClient.sql(sql)
                .param("checkIn", query.checkIn())
                .param("checkOut", query.checkOut())
                .query((rs, rowNum) -> new AvailableRoomView(
                        rs.getLong("id"),
                        rs.getString("room_number"),
                        rs.getString("room_type"),
                        rs.getBigDecimal("price_per_night")
                ))
                .list();
    }
}
