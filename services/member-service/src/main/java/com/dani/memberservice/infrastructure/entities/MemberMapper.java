package com.dani.memberservice.infrastructure.entities;

import com.dani.memberservice.domain.models.Member;
import com.dani.memberservice.infrastructure.controllers.dto.MemberMembershipRequest;
import com.dani.memberservice.infrastructure.controllers.dto.MemberRequest;
import com.dani.memberservice.infrastructure.controllers.dto.MemberResponse;
import org.springframework.stereotype.Component;

@Component
public class MemberMapper {

    public Member toDomain(MemberEntity memberEntity){
        return Member.builder()
                .memberId(memberEntity.getMemberId())
                .firstName(memberEntity.getFirstName())
                .lastName(memberEntity.getLastName())
                .email(memberEntity.getEmail())
                .phoneNumber(memberEntity.getPhoneNumber())
                .membershipId(memberEntity.getMembershipId())
                .build();
    }

    public MemberEntity toEntity(Member member){
        return MemberEntity.builder()
                .memberId(member.getMemberId())
                .firstName(member.getFirstName())
                .lastName(member.getLastName())
                .email(member.getEmail())
                .phoneNumber(member.getPhoneNumber())
                .membershipId(member.getMembershipId())
                .build();
    }

    public Member toDomain(MemberRequest request){
        return Member.builder()
                .memberId(request.memberId())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .membershipId(request.membershipId())
                .build();
    }

    public Member toDomain(MemberMembershipRequest request){
        return Member.builder()
                .memberId(request.memberId())
                .firstName(request.firstName())
                .lastName(request.lastName())
                .email(request.email())
                .phoneNumber(request.phoneNumber())
                .build();
    }

    public MemberResponse toResponse(Member member){
        return MemberResponse.builder()
                .memberId(member.getMemberId())
                .firstName(member.getFirstName())
                .lastName(member.getLastName())
                .email(member.getEmail())
                .phoneNumber(member.getPhoneNumber())
                .membershipId(member.getMembershipId())
                .build();
    }

}
