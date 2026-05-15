package com.example.meetingroom.mapper;

import com.example.meetingroom.dto.MeetingRoomDto;
import com.example.meetingroom.entity.MeetingRoom;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class MeetingRoomMapper {

    private final BookingMapper bookingMapper;

    public MeetingRoom toEntity(MeetingRoomDto meetingRoomDto) {
        return MeetingRoom.builder()
                .id(meetingRoomDto.id())
                .name(meetingRoomDto.name())
                .capacity(meetingRoomDto.capacity())
                .bookings(meetingRoomDto.bookings().stream()
                        .map(bookingMapper::toEntity)
                        .collect(Collectors.toList()))
                .build();
    }


    public MeetingRoomDto toDto(MeetingRoom meetingRoom) {
        return new MeetingRoomDto(
                meetingRoom.getId(),
                meetingRoom.getName(),
                meetingRoom.getCapacity(),
                meetingRoom.getBookings().stream().map(bookingMapper::toDto).collect(Collectors.toList())
        );
    }
}
