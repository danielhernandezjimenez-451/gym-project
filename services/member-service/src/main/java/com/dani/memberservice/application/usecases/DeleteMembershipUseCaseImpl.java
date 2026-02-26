package com.dani.memberservice.application.usecases;

import com.dani.memberservice.domain.ports.in.DeleteMembershipUseCase;
import com.dani.memberservice.domain.ports.out.MembershipServicePort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteMembershipUseCaseImpl implements DeleteMembershipUseCase {
    private final MembershipServicePort membershipServicePort;

    @Override
    public void deleteMembership(Long membershipId) {
        membershipServicePort.deleteMembershipById(membershipId);
    }
}
