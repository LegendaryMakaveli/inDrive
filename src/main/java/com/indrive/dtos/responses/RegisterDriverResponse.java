package com.indrive.dtos.responses;

import lombok.Data;

@Data
public class RegisterDriverResponse {
    private String username;
    private String message;
    private String driverId;
}
