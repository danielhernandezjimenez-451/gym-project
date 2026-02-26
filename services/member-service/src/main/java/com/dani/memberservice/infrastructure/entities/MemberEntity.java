package com.dani.memberservice.infrastructure.entities;

import com.dani.memberservice.domain.models.Member;
import jakarta.persistence.*;
import lombok.*;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class MemberEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long memberId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private Long membershipId;

    /*
    public static MemberEntity fromDomainModel(Member member){
        return MemberEntity.builder()
                .memberId(member.getMemberId())
                .firstName(member.getFirstName())
                .lastName(member.getLastName())
                .email(member.getEmail())
                .phoneNumber(member.getPhoneNumber())
                .membershipId(member.getMembershipId())
                .build();
    }

    public Member toDomainModel(){
        return Member.builder()
                .memberId(this.memberId)
                .firstName(this.firstName)
                .lastName(this.lastName)
                .email(this.email)
                .phoneNumber(this.phoneNumber)
                .membershipId(this.membershipId)
                .build();
    }

     */
}
