package com.dani.memberservice.domain.models;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@RequiredArgsConstructor
@Getter
public class MembershipInfo {
    private final Long membershipId;
    private final LocalDate endDate;
    private final Double price;
    private final Boolean valid;
}
