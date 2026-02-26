package com.dani.memberservice.domain.ports.in;

import java.util.Optional;

public interface DeleteMemberUseCase {
    boolean deleteMember(Long memberId);
}
