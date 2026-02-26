package com.dani.membershipservice.domain.ports.in;

import org.springframework.stereotype.Component;


public interface DeleteMembershipUseCase {
    boolean deleteMembership(Long membershipId);
}
