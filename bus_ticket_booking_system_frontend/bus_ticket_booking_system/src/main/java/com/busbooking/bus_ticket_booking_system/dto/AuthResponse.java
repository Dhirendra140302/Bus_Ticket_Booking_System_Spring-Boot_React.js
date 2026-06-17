package com.busbooking.bus_ticket_booking_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {

    private String token;

    private Long userId;

    private String name;

    private String role;
}
