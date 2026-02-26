package com.dani.membershipservice.domain.ports.in;

import com.dani.membershipservice.domain.models.Membership;
import org.springframework.stereotype.Component;

import java.util.Optional;


public interface UpdateMembershipUseCase {
    Optional<Membership> updateMembership(Membership updatedMembership);
}
