package com.dani.memberservice.application.usecases;

import com.dani.memberservice.domain.models.Member;
import com.dani.memberservice.domain.ports.in.UpdateMemberUseCase;
import com.dani.memberservice.domain.ports.out.MemberRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class UpdateMemberUseCaseImpl implements UpdateMemberUseCase {
    private final MemberRepositoryPort memberRepositoryPort;

    @Override
    public Optional<Member> updateMember(Member member){
        return memberRepositoryPort.update(member);
    }
}
