package com.dani.memberservice.application.usecases;

import com.dani.memberservice.domain.models.MembershipInfo;
import com.dani.memberservice.domain.ports.in.GetMembershipInfoUseCase;
import com.dani.memberservice.domain.ports.out.MemberRepositoryPort;
import com.dani.memberservice.domain.ports.out.MembershipServicePort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class GetMembershipInfoUseCaseImpl implements GetMembershipInfoUseCase {
    private final MembershipServicePort membershipServicePort;

    @Override
    public MembershipInfo getMemembershipInfo(Long membershipId){
        return membershipServicePort.getMemberShipInfo(membershipId);
    }
}
