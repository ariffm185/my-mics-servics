package com.app.exception;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class FieldErrorDetail {
    private String field;
    private String message;
    private String rejectedValue;

    

    // Getters and setters (or use Lombok)
}
