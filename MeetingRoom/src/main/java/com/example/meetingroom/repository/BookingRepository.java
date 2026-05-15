package com.example.meetingroom.repository;

import com.example.meetingroom.entity.Booking;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface BookingRepository extends JpaRepository<Booking, Long> {

    @Query(value = """
                select b from Booking b
                join MeetingRoom m on m.id = b.meetingRoom.id
                where m.id = :meetingId
                    and b.startDateTime < :end
                    and b.endDateTime > :start
            
            """)
    List<Booking> findAllByMeetingRoomIdAndDateTimeRange(Long meetingId, Instant start, Instant end);
}
