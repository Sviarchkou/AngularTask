package com.example.meetingroom.service;

import com.example.meetingroom.dto.MeetingRoomDto;
import com.example.meetingroom.entity.MeetingRoom;
import com.example.meetingroom.exception.MeetingRoomNotFoundException;
import com.example.meetingroom.mapper.MeetingRoomMapper;
import com.example.meetingroom.repository.MeetingRoomRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MeetingRoomService {

    private final MeetingRoomRepository meetingRoomRepository;
    private final MeetingRoomMapper meetingRoomMapper;

    @Transactional(readOnly = true)
    public MeetingRoomDto getByIdWithBookingsAfterNow(Long id) {
        MeetingRoom meetingRoom = meetingRoomRepository.findByIdWithBookingEndTimeAfterNow(id, Instant.now())
                .orElseThrow(() -> new MeetingRoomNotFoundException("Meeting Room Not Found"));
        return meetingRoomMapper.toDto(meetingRoom);
    }

    @Transactional(readOnly = true)
    public List<MeetingRoomDto> getAllWithBookingsAfterNow() {
        return meetingRoomRepository.findAllWithBookingEndTimeAfterNow(Instant.now())
                .stream().map(meetingRoomMapper::toDto).toList();
    }
}
