package com.app.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ResponseCustomer {
    private CustomerDTO customerDTO;
    private boolean isError;
    private String errorMsg;
}