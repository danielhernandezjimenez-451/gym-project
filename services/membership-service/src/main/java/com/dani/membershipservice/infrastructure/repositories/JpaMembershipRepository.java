package com.dani.membershipservice.infrastructure.repositories;

import com.dani.membershipservice.infrastructure.entities.MembershipEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface JpaMembershipRepository extends JpaRepository<MembershipEntity, Long> {
}
