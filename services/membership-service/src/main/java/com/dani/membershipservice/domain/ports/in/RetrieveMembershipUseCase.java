package com.dani.membershipservice.domain.ports.in;


import com.dani.membershipservice.domain.models.Membership;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

public interface RetrieveMembershipUseCase {
    Optional<Membership> getMembershipById(Long membershipId);
    List<Membership> getAllMemberships();
}
