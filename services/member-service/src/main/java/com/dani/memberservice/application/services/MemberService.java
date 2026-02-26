package com.dani.memberservice.application.services;

import com.dani.memberservice.domain.models.Member;
import com.dani.memberservice.domain.models.MembershipInfo;
import com.dani.memberservice.domain.ports.in.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class MemberService implements CreateMemberUseCase, DeleteMemberUseCase, GetMembershipInfoUseCase, RetrieveMemberUseCase, UpdateMemberUseCase, DeleteMembershipUseCase {

    private final CreateMemberUseCase createMemberUseCase;
    private final DeleteMemberUseCase deleteMemberUseCase;
    private final GetMembershipInfoUseCase getMembershipInfoUseCase;
    private final RetrieveMemberUseCase retrieveMemberUseCase;
    private final UpdateMemberUseCase updateMemberUseCase;
    private final DeleteMembershipUseCase deleteMembershipUseCase;

    @Override
    public Member createMember(Member member) {
        return createMemberUseCase.createMember(member);
    }

    @Override
    public boolean deleteMember(Long memberId) {
        return deleteMemberUseCase.deleteMember(memberId);
    }

    @Override
    public MembershipInfo getMemembershipInfo(Long membershipId) {
        return getMembershipInfoUseCase.getMemembershipInfo(membershipId);
    }

    @Override
    public Optional<Member> getMemberById(Long memberId) {
        return retrieveMemberUseCase.getMemberById(memberId);
    }

    @Override
    public List<Member> getAllMembers(){
        return retrieveMemberUseCase.getAllMembers();
    }

    @Override
    public Optional<Member> updateMember(Member member) {
        return updateMemberUseCase.updateMember(member);
    }

    @Override
    public void deleteMembership(Long membershipId) {
        deleteMembershipUseCase.deleteMembership(membershipId);
    }
}
