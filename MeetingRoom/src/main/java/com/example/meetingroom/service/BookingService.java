package com.example.meetingroom.service;

import com.example.meetingroom.dto.BookingDto;
import com.example.meetingroom.entity.Booking;
import com.example.meetingroom.exception.InvalidDateTimeRangeException;
import com.example.meetingroom.exception.MeetingRoomAlreadyOccupiedException;
import com.example.meetingroom.mapper.BookingMapper;
import com.example.meetingroom.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    @Value("${constants.time_interval}")
    private Long timeInterval;

    private final Long latancy = 60L;

    private final BookingRepository bookingRepository;
    private final BookingMapper bookingMapper;

    @Transactional
    public BookingDto book(BookingDto bookingDto) {
        if (bookingDto.startDateTime().isAfter(bookingDto.endDateTime()) ||
                bookingDto.startDateTime().minusSeconds(latancy).isBefore(Instant.now()) ||
                bookingDto.endDateTime().isAfter(Instant.now().plusSeconds(timeInterval))) {
            throw new InvalidDateTimeRangeException("Invalid booking time range: Start time must be before end time, start time cannot be in the past, and end time must be within the allowed booking window (%d).".formatted(timeInterval));
        }
        List<Booking> bookings = bookingRepository.findAllByMeetingRoomIdAndDateTimeRange(
                bookingDto.meetingRoomId(),
                bookingDto.startDateTime(),
                bookingDto.endDateTime()
        );
        if (!bookings.isEmpty() && bookings.size() >= bookings.getFirst().getMeetingRoom().getCapacity()) {
            throw new MeetingRoomAlreadyOccupiedException("Meeting Room Already Occupied");
        }
        return bookingMapper.toDto(bookingRepository.save(bookingMapper.toEntity(bookingDto)));
    }

    @Transactional
    public void canselReservation(Long id) {
        bookingRepository.deleteById(id);
    }

}
