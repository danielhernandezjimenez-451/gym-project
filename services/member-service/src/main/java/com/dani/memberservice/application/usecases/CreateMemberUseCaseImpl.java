package com.dani.memberservice.application.usecases;

import com.dani.memberservice.domain.models.Member;
import com.dani.memberservice.domain.ports.in.CreateMemberUseCase;
import com.dani.memberservice.domain.ports.out.MemberRepositoryPort;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class CreateMemberUseCaseImpl implements CreateMemberUseCase {

    private final MemberRepositoryPort memberRepositoryPort;

    @Override
    public Member createMember(Member member){
        return memberRepositoryPort.save(member);
    }
}
