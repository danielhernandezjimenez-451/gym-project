package com.dani.memberservice.application.usecases;

import com.dani.memberservice.domain.ports.in.DeleteMemberUseCase;
import com.dani.memberservice.domain.ports.out.MemberRepositoryPort;
import lombok.RequiredArgsConstructor;

import java.util.Optional;

@RequiredArgsConstructor
public class DeleteMemberUseCaseImpl implements DeleteMemberUseCase {

    private final MemberRepositoryPort memberRepositoryPort;

    public boolean deleteMember(Long memberId){
        return memberRepositoryPort.deleteById(memberId);
    }
}
