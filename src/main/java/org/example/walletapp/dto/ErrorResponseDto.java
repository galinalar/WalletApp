package org.example.walletapp.dto;

import java.time.LocalDateTime;

public class ErrorResponseDto{

    String message;
    String detail;
    LocalDateTime timestamp;
    public ErrorResponseDto(String message, String detail, LocalDateTime timestamp) {
        this.message = message;
        this.detail = detail;
        this.timestamp = timestamp;
    }

    public String getMessage() {
        return message;
    }

    public String getDetail() {
        return detail;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }
}
