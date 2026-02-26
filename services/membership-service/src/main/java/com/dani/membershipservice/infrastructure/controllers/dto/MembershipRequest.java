package com.dani.membershipservice.infrastructure.controllers.dto;

import com.dani.membershipservice.domain.models.MembershipType;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record MembershipRequest(
        Long membershipId,
        @NotNull(message = "The membership type cannot be null")
        MembershipType membershipType,
        @NotNull(message = "The start date cannot be null")
        LocalDate startDate,
        LocalDate endDate,
        @NotNull(message = "The price cannot be null")
        Double price,
        Boolean valid
) {
}
