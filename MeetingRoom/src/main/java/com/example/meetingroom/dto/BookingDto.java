package com.example.meetingroom.dto;

import java.time.Instant;

public record BookingDto(
        Long id,
        Long meetingRoomId,
        String firstname,
        String lastname,
        Instant startDateTime,
        Instant endDateTime
) {
}
