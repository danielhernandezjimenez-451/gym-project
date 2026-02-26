package com.dani.membershipservice.application.services;

import com.dani.membershipservice.domain.models.Membership;
import com.dani.membershipservice.domain.models.MembershipType;
import com.dani.membershipservice.domain.ports.in.*;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class MembershipService implements CreateMembershipUseCase, RetrieveMembershipUseCase, UpdateMembershipUseCase, DeleteMembershipUseCase {

    private final CreateMembershipUseCase createMembershipUseCase;
    private final RetrieveMembershipUseCase retrieveMembershipUseCase;
    private final UpdateMembershipUseCase updateMembershipUseCase;
    private final DeleteMembershipUseCase deleteMembershipUseCase;


    @Override
    public Membership createMembership(Membership membership) {
        return createMembershipUseCase.createMembership(membership);
    }

    @Override
    public boolean deleteMembership(Long membershipId) {
        return deleteMembershipUseCase.deleteMembership(membershipId);
    }

    @Override
    public Optional<Membership> getMembershipById(Long membershipId) {
        return retrieveMembershipUseCase.getMembershipById(membershipId);
    }

    @Override
    public List<Membership> getAllMemberships() {
        return retrieveMembershipUseCase.getAllMemberships();
    }

    @Override
    public Optional<Membership> updateMembership(Membership updatedMembership) {
        return updateMembershipUseCase.updateMembership(updatedMembership);
    }
}
