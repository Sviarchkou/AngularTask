package com.example.meetingroom.repository;

import com.example.meetingroom.entity.MeetingRoom;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.time.Instant;
import java.util.List;
import java.util.Optional;

public interface MeetingRoomRepository extends JpaRepository<MeetingRoom, Long> {


    @Query(value = """
                select mr from MeetingRoom mr
                left join fetch Booking b on b.meetingRoom.id = mr.id
                    and b.endDateTime > :endDateTime
            """)
    List<MeetingRoom> findAllWithBookingEndTimeAfterNow(Instant endDateTime);

    @Query(value = """
                select mr from MeetingRoom mr
                left join fetch Booking b on b.meetingRoom.id = mr.id
                    and b.endDateTime > :endDateTime
                where mr.id = :id
            """)
    Optional<MeetingRoom> findByIdWithBookingEndTimeAfterNow(Long id, Instant endDateTime);

}
