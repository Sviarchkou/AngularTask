package com.example.meetingroom.dto;

import java.util.List;

public record MeetingRoomDto(
        Long id,
        String name,
        int capacity,
        List<BookingDto> bookings) {
}
