package com.dani.memberservice.infrastructure.controllers.dto;

import jakarta.validation.constraints.*;

import java.time.LocalDate;

public record MemberMembershipRequest(
        Long memberId,
        @NotEmpty(message = "The first name is required")
        String firstName,
        @NotEmpty(message = "The last name is required")
        String lastName,
        @Email(message = "The email must follow a valid format")
        String email,
        @NotNull(message = "The phone number is required")
        @Size(min = 10, max = 10, message = "The phone number must be 10 digits")
        String phoneNumber,
        @NotNull(message = "The membership type is required")
        String membershipType,
        @NotNull(message = "The start date is required")
        LocalDate startDate,
        @NotNull(message = "The price is required")
        Double price

) {
}
