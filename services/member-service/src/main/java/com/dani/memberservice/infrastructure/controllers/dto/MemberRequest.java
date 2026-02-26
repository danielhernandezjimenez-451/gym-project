package com.dani.memberservice.infrastructure.controllers.dto;

import jakarta.validation.constraints.*;
import lombok.Builder;

@Builder
public record MemberRequest(
        Long memberId,
        @NotEmpty(message = "The first name is required")
        String firstName,
        @NotEmpty(message = "The last name is required")
        String lastName,
        @Email(message = "The email must follow a valid format")
        String email,
        @Size(min = 10, max = 10, message = "The phone number must be 10 digits")
        String phoneNumber,
        @NotNull(message = "The membership id is required")
        @Positive(message = "The membership id must be positive")
        Long membershipId
) {
}
