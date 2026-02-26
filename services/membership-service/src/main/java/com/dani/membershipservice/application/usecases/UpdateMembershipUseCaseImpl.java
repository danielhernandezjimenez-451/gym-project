package com.dani.membershipservice.application.usecases;


import com.dani.membershipservice.domain.models.Membership;
import com.dani.membershipservice.domain.ports.in.UpdateMembershipUseCase;
import com.dani.membershipservice.domain.ports.out.MembershipRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class UpdateMembershipUseCaseImpl implements UpdateMembershipUseCase {
    private final MembershipRepositoryPort membershipRepositoryPort;

    @Override
    public Optional<Membership> updateMembership(Membership updatedMembership) {
        return membershipRepositoryPort.update(updatedMembership);

    }
}
