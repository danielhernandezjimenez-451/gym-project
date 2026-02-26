package com.dani.memberservice.domain.ports.in;

import com.dani.memberservice.domain.models.Member;

import java.util.List;
import java.util.Optional;

public interface RetrieveMemberUseCase {
    List<Member> getAllMembers();
    Optional<Member> getMemberById(Long memberId);
}
