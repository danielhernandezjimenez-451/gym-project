package com.dani.authenticationservice.dto;

public record AuthRequest(
        String username,
        String password
) {
}
