package com.dani.membershipservice.infrastructure.controllers.dto;

import com.dani.membershipservice.domain.models.MembershipType;
import lombok.Builder;

import java.time.LocalDate;

@Builder
public record MembershipResponse(
        Long membershipId,
        MembershipType membershipType,
        LocalDate startDate,
        LocalDate endDate,
        //Long remainingDays,
        Double price,
        Boolean valid
) {
}
