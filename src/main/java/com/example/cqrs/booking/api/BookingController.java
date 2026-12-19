package com.example.cqrs.booking.api;


import com.example.cqrs.booking.commands.BookRoomCommand;
import com.example.cqrs.booking.commands.BookRoomHandler;
import com.example.cqrs.booking.commands.BookRoomResult;
import com.example.cqrs.booking.queries.AvailableRoomView;
import com.example.cqrs.booking.queries.GetAvailableRoomsHandler;
import com.example.cqrs.booking.queries.GetAvailableRoomsQuery;
import jakarta.validation.Valid;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api")
public class BookingController {
    private final BookRoomHandler bookRoomHandler;
    private final GetAvailableRoomsHandler getAvailableRoomsHandler;

    public BookingController(BookRoomHandler bookRoomHandler, GetAvailableRoomsHandler getAvailableRoomsHandler) {
        this.bookRoomHandler = bookRoomHandler;
        this.getAvailableRoomsHandler = getAvailableRoomsHandler;
    }
    @PostMapping("/bookings")
    public ResponseEntity<BookRoomResult> bookRoom(@Valid  @RequestBody BookRoomCommand command) {
        BookRoomResult result = bookRoomHandler.handle(command);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/rooms/available")
    public List<AvailableRoomView> getAvailableRooms(@RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkIn,
                                                     @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate checkOut) {
        return getAvailableRoomsHandler.handle(new GetAvailableRoomsQuery(checkIn, checkOut));
    }
}
