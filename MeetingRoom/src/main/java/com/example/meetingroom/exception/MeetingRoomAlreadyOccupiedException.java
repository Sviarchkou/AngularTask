package com.example.meetingroom.exception;

public class MeetingRoomAlreadyOccupiedException extends RuntimeException {
    public MeetingRoomAlreadyOccupiedException(String message) {
        super(message);
    }
}
