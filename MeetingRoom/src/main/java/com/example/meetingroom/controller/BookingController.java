package com.example.meetingroom.controller;

import com.example.meetingroom.dto.BookingDto;
import com.example.meetingroom.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/booking")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping()
    public ResponseEntity<BookingDto> book(@RequestBody BookingDto bookingDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(bookingService.book(bookingDto));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> getBookingById(@PathVariable Long id) {
        bookingService.canselReservation(id);
        return ResponseEntity.noContent().build();
    }
}
