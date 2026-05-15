package com.example.meetingroom.exception;

public class MeetingRoomNotFoundException extends RuntimeException{
    public MeetingRoomNotFoundException(String message) {
        super(message);
    }
}
