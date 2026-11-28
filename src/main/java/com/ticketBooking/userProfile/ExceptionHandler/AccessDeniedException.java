package com.ticketBooking.userProfile.ExceptionHandler;

import org.springframework.web.bind.annotation.ControllerAdvice;

public class AccessDeniedException extends RuntimeException {
    public AccessDeniedException(String message) {
        super(message);
    }
}


