package com.example.meetingroom.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.Instant;

@Entity
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long id;

    @ManyToOne
    @JoinColumn(name = "meeting_room_id", nullable = false)
    MeetingRoom meetingRoom;

    @Column
    String firstname;

    @Column
    String lastname;

    @Column(name = "start_date_time", nullable = false)
    Instant startDateTime;

    @Column(name = "end_date_time", nullable = false)
    Instant endDateTime;

}
