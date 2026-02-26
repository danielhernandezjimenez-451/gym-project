package com.dani.membershipservice.application.usecases;

import com.dani.membershipservice.domain.ports.in.DeleteMembershipUseCase;
import com.dani.membershipservice.domain.ports.out.MembershipRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class DeleteMembershipUseCaseImpl implements DeleteMembershipUseCase {
    private final MembershipRepositoryPort membershipRepositoryPort;

    @Override
    public boolean deleteMembership(Long membershipId) {
        return membershipRepositoryPort.deleteById(membershipId);
    }
}
