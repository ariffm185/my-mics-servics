package com.app.exception;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;
    private String message;
    private ErrorType errorType;
    private List<FieldErrorDetail> errors;

   
    // Getters and setters (or use Lombok)
}
