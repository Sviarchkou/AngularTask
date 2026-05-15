package com.example.meetingroom.mapper;

import com.example.meetingroom.dto.BookingDto;
import com.example.meetingroom.entity.Booking;
import com.example.meetingroom.entity.MeetingRoom;
import org.springframework.stereotype.Service;

@Service
public class BookingMapper {

    public Booking toEntity(BookingDto bookingDto) {
        return Booking.builder()
                .firstname(bookingDto.firstname())
                .lastname(bookingDto.lastname())
                .meetingRoom(MeetingRoom.builder().id(bookingDto.meetingRoomId()).build())
                .startDateTime(bookingDto.startDateTime())
                .endDateTime(bookingDto.endDateTime())
                .build();
    }

    public BookingDto toDto(Booking booking) {
        return new BookingDto(booking.getId(),
                booking.getMeetingRoom().getId(),
                booking.getFirstname(),
                booking.getLastname(),
                booking.getStartDateTime(),
                booking.getEndDateTime());
    }
}
