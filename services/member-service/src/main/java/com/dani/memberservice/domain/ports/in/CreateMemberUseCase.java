package com.dani.memberservice.domain.ports.in;

import com.dani.memberservice.domain.models.Member;

public interface CreateMemberUseCase {
    Member createMember(Member member);
}
