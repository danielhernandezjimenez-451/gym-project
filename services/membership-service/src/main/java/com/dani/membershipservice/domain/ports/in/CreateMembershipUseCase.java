package com.dani.membershipservice.domain.ports.in;

import com.dani.membershipservice.domain.models.Membership;
import org.springframework.stereotype.Component;

public interface CreateMembershipUseCase {
    Membership createMembership(Membership membership);
}
