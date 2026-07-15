package org.example.sona.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GlobalExceptionHnadler {
    @ExceptionHandler(InvalidUserProfile.class)
    public ResponseEntity<String> handleInvalidUsernameException(InvalidUserProfile ex) {
        return ResponseEntity
                .badRequest()
                .body(ex.getMessage());


    }

}
