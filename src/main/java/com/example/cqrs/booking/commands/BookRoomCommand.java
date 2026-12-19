package com.example.cqrs.booking.commands;

import jakarta.validation.constraints.FutureOrPresent;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record BookRoomCommand(
        @NotNull Long roomId,
        @NotBlank String guestName,
        @NotNull @FutureOrPresent LocalDate checkIn,
        @NotNull LocalDate checkOut
) {}
