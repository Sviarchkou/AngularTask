package com.example.meetingroom.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.ErrorResponse;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(MeetingRoomNotFoundException.class)
    public ResponseEntity<ErrorResponse> handle(MeetingRoomNotFoundException e) {
        return buildErrorResponse(e, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(MeetingRoomAlreadyOccupiedException.class)
    public ResponseEntity<ErrorResponse> handle(MeetingRoomAlreadyOccupiedException e) {
        return buildErrorResponse(e, HttpStatus.CONFLICT);
    }

    @ExceptionHandler(InvalidDateTimeRangeException.class)
    public ResponseEntity<ErrorResponse> handle(InvalidDateTimeRangeException e) {
        return buildErrorResponse(e, HttpStatus.CONFLICT);
    }

    private ResponseEntity<ErrorResponse> buildErrorResponse(Throwable ex, HttpStatus status) {
        return ResponseEntity.status(status).body(ErrorResponse.create(ex, status, ex.getMessage()));
    }
}
