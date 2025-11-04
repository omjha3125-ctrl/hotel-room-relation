package com.exception;


import dto.ExceptionDto;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.context.request.WebRequest;

import java.time.Instant;
import java.util.List;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(HotelNotFound.class)
    public ResponseEntity<ExceptionDto> handleHotelNotFoundException(HotelNotFound ex, WebRequest request) {
        List<String> details = List.of("the request was not in db", "please verify");
        ExceptionDto errorResponse = new ExceptionDto(
                Instant.now(),
                HttpStatus.NOT_FOUND.value(),
                "Hotel_Not_Found",
                ex.getMessage(),
                request.getDescription(false),
                "Hotel_Not_Found",
                details
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    // Add this for Room
    @ExceptionHandler(RoomNotFound.class)
    public ResponseEntity<ExceptionDto> handleRoomNotFoundException(RoomNotFound ex, WebRequest request) {
        List<String> details = List.of("The room was not in DB", "Please verify ID");
        ExceptionDto errorResponse = new ExceptionDto(
                Instant.now(),
                HttpStatus.NOT_FOUND.value(),
                "Room_Not_Found",
                ex.getMessage(),
                request.getDescription(false),
                "Room_Not_Found",
                details
        );
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(errorResponse);
    }

    // Optional: Catch general RuntimeException for better 500 handling
    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<ExceptionDto> handleRuntimeException(RuntimeException ex, WebRequest request) {
        List<String> details = List.of("Unexpected error", "Check server logs");
        ExceptionDto errorResponse = new ExceptionDto(
                Instant.now(),
                HttpStatus.INTERNAL_SERVER_ERROR.value(),
                "Internal_Error",
                ex.getMessage(),
                request.getDescription(false),
                "Internal_Error",
                details
        );
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(errorResponse);
    }
}