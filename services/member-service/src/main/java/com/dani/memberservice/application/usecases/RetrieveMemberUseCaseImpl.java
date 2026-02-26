package com.dani.memberservice.application.usecases;

import com.dani.memberservice.domain.models.Member;
import com.dani.memberservice.domain.ports.in.RetrieveMemberUseCase;
import com.dani.memberservice.domain.ports.out.MemberRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
public class RetrieveMemberUseCaseImpl implements RetrieveMemberUseCase {
    private final MemberRepositoryPort memberRepositoryPort;

    @Override
    public Optional<Member> getMemberById(Long memberId){
        return memberRepositoryPort.findById(memberId);
    }

    @Override
    public List<Member> getAllMembers(){
        return memberRepositoryPort.findAll();
    }
}
