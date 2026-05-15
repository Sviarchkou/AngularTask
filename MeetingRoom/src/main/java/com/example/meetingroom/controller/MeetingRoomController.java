package com.example.meetingroom.controller;

import com.example.meetingroom.dto.MeetingRoomDto;
import com.example.meetingroom.service.MeetingRoomService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/rooms")
@RequiredArgsConstructor
public class MeetingRoomController {

    private final MeetingRoomService meetingRoomService;

    @GetMapping("{id}")
    public ResponseEntity<MeetingRoomDto> getMeetingRoomById(@PathVariable Long id) {
        return ResponseEntity.ok(meetingRoomService.getByIdWithBookingsAfterNow(id));
    }

    @GetMapping()
    public ResponseEntity<List<MeetingRoomDto>> getAllMeetingRooms() {
        return ResponseEntity.ok(meetingRoomService.getAllWithBookingsAfterNow());
    }

}
