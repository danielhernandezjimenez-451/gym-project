package com.dani.membershipservice.application.usecases;

import com.dani.membershipservice.domain.models.Membership;
import com.dani.membershipservice.domain.ports.in.CreateMembershipUseCase;
import com.dani.membershipservice.domain.ports.out.MembershipRepositoryPort;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;


@RequiredArgsConstructor
public class CreateMembershipUseCaseImpl implements CreateMembershipUseCase {

    private final MembershipRepositoryPort membershipRepositoryPort;

    @Override
    public Membership createMembership(Membership membership) {
        return membershipRepositoryPort.save(membership);
    }
}
