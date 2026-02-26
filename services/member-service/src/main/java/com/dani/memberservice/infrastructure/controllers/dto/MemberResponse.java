package com.dani.memberservice.infrastructure.controllers.dto;

import lombok.Builder;

@Builder
public record MemberResponse(
        Long memberId,
        String firstName,
        String lastName,
        String email,
        String phoneNumber,
        Long membershipId
) {
}
