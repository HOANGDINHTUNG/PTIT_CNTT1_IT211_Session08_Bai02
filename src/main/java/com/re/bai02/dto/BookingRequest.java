package com.re.bai02.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class BookingRequest {
    private String flightNumber;
    
    @NotBlank(message = "Passenger name cannot be empty or null")
    private String passengerName;
}
