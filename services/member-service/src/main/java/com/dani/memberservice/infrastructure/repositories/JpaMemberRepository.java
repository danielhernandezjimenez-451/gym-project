package com.dani.memberservice.infrastructure.repositories;

import com.dani.memberservice.domain.models.Member;
import com.dani.memberservice.infrastructure.entities.MemberEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JpaMemberRepository extends JpaRepository<MemberEntity, Long> {
}
