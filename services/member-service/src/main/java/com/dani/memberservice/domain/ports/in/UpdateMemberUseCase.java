package com.dani.memberservice.domain.ports.in;

import com.dani.memberservice.domain.models.Member;

import java.util.Optional;

public interface UpdateMemberUseCase {
    Optional<Member> updateMember(Member member);
}
