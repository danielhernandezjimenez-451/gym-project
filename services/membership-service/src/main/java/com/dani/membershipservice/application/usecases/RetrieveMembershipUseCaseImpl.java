package com.dani.membershipservice.application.usecases;


import com.dani.membershipservice.domain.models.Membership;
import com.dani.membershipservice.domain.ports.in.RetrieveMembershipUseCase;
import com.dani.membershipservice.domain.ports.out.MembershipRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class RetrieveMembershipUseCaseImpl implements RetrieveMembershipUseCase {
    private final MembershipRepositoryPort membershipRepositoryPort;


    @Override
    public Optional<Membership> getMembershipById(Long membershipId) {
        return membershipRepositoryPort.findById(membershipId);
    }

    @Override
    public List<Membership> getAllMemberships() {
        return membershipRepositoryPort.findAll();
    }
}
