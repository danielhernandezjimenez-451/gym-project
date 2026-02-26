package com.dani.membershipservice.infrastructure.entities;

import com.dani.membershipservice.domain.models.Membership;
import com.dani.membershipservice.infrastructure.controllers.dto.MembershipRequest;
import com.dani.membershipservice.infrastructure.controllers.dto.MembershipResponse;
import org.springframework.stereotype.Component;

@Component
public class MembershipMapper {

    public Membership toDomain(MembershipEntity membershipEntity){
        return Membership.builder()
                .membershipId(membershipEntity.getMembershipId())
                .membershipType(membershipEntity.getMembershipType())
                .startDate(membershipEntity.getStartDate())
                .endDate(membershipEntity.getEndDate())
                .remainingDays(membershipEntity.getRemainingDays())
                .price(membershipEntity.getPrice())
                .valid(membershipEntity.getValid())
                .build();
    }

    public MembershipEntity toEntity(Membership membership){
        return MembershipEntity.builder()
                .membershipId(membership.getMembershipId())
                .membershipType(membership.getMembershipType())
                .startDate(membership.getStartDate())
                .endDate(membership.getEndDate())
                .remainingDays(membership.getRemainingDays())
                .price(membership.getPrice())
                .valid(membership.getValid())
                .build();
    }

    public Membership toDomain(Long membershipId, MembershipRequest request){
        return new Membership(membershipId, request.membershipType(), request.startDate(), request.price());
    }


    public MembershipResponse toResponse(Membership membership){
        return MembershipResponse.builder()
                .membershipId(membership.getMembershipId())
                .membershipType(membership.getMembershipType())
                .startDate(membership.getStartDate())
                .endDate(membership.getEndDate())
                //.remainingDays() Esto cuando ya tenga la funcionalidad
                .price(membership.getPrice())
                .valid(membership.getValid())
                .build();
    }
}
