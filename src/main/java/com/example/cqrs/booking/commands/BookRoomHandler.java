package com.example.cqrs.booking.commands;

import com.example.cqrs.booking.domain.Booking;
import com.example.cqrs.booking.domain.BookingStatus;
import com.example.cqrs.booking.domain.Room;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
public class BookRoomHandler {
    private final RoomRepository roomRepository;
    private final BookingRepository bookingRepository;

    public BookRoomHandler(RoomRepository roomRepository, BookingRepository bookingRepository) {
        this.roomRepository = roomRepository;
        this.bookingRepository = bookingRepository;
    }

    @Transactional
    public BookRoomResult handle(BookRoomCommand command) {
        if(command.checkIn().isAfter(command.checkOut())) {
            throw new IllegalArgumentException("Check-in date must be before check-out date");
        }
        Room room = roomRepository.findByIdForUpdate(command.roomId())
                .orElseThrow(() -> new NoSuchElementException("Room not found: " + command.roomId()));


        boolean overlaps = bookingRepository.existsOverlappingBooking(
                room.getId(),
                BookingStatus.CONFIRMED,
                command.checkIn(),
                command.checkOut()
        );
        if (overlaps) {
            throw new IllegalStateException("Room " + room.getRoomNumber() + " is already booked for those dates");
        }

        Booking saved = bookingRepository.save(
                Booking.confirm(room, command.guestName(), command.checkIn(), command.checkOut())
        );

        return new BookRoomResult(saved.getId(), saved.getTotalPrice(), saved.getStatus().name());
        }
}
