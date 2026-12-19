package org.projectpay.dtos;

import java.time.LocalDateTime;

public class ExceptionDto {
    private String message;
    private LocalDateTime time;

    public ExceptionDto(String message, LocalDateTime time) {
        this.message = message;
        this.time = time;
    }

    public ExceptionDto() {
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public LocalDateTime getTime() {
        return time;
    }

    public void setTime(LocalDateTime time) {
        this.time = time;
    }
}
