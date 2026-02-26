package com.dani.memberservice.domain.models;

import jakarta.validation.constraints.*;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Builder
@Getter
@Setter
public class Member {

    private Long memberId;
    private String firstName;
    private String lastName;
    private String email;
    private String phoneNumber;
    private Long membershipId;

}
