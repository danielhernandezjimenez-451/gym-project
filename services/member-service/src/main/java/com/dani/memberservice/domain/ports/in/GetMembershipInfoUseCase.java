package com.dani.memberservice.domain.ports.in;

import com.dani.memberservice.domain.models.MembershipInfo;

public interface GetMembershipInfoUseCase {
    MembershipInfo getMemembershipInfo(Long membershipId);
}
