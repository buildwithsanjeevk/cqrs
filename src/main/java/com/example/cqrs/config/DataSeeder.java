package com.example.cqrs.config;

import com.example.cqrs.booking.commands.RoomRepository;
import com.example.cqrs.booking.domain.Room;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DataSeeder implements ApplicationRunner {

    private final RoomRepository roomRepository;

    public DataSeeder(RoomRepository roomRepository) {
        this.roomRepository = roomRepository;
    }

    @Override
    public void run(ApplicationArguments args) {
        if(roomRepository.count() == 0) {
            roomRepository.saveAll(
                    List.of(
                            new Room( "101", "Single", new BigDecimal(100.0)),
                            new Room( "102", "Double", new BigDecimal(150.0)),
                            new Room( "103", "Suite", new BigDecimal(250.0))
                    )
            );
        }
    }
}

