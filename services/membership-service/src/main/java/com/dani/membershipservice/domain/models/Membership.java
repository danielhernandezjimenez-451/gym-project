package com.dani.membershipservice.domain.models;


import lombok.*;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Builder
@ToString
@EqualsAndHashCode
public class Membership {

    private Long membershipId;
    private MembershipType membershipType;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long remainingDays;
    private Double price;
    private Boolean valid;

    public Membership(Long membershipId, MembershipType membershipType, LocalDate startDate, Double price){
        this.membershipId = membershipId;
        this.membershipType = membershipType;
        this.startDate = startDate;
        this.price = price;
        endDate = this.membershipType.addMembershipDuration(startDate);
        remainingDays = ChronoUnit.DAYS.between(startDate, endDate);
        valid = true;
    }



    public void renewMembership(MembershipType membershipType, LocalDate startDate, Double price){
        if (endDate.isAfter(LocalDate.now())){
            this.membershipType = membershipType;
            this.price = price;
            remainingDays = remainingDays - ChronoUnit.DAYS.between(this.startDate, startDate);
            endDate = this.membershipType.addMembershipDuration(startDate);
            LocalDate auxEndDate = endDate;
            endDate = endDate.plusDays(remainingDays);
            remainingDays = remainingDays + ChronoUnit.DAYS.between(startDate, auxEndDate);
        }else{
            this.membershipType = membershipType;
            this.startDate = startDate;
            this.price = price;
            endDate = this.membershipType.addMembershipDuration(startDate);
            remainingDays = ChronoUnit.DAYS.between(startDate, endDate);
        }
    }

    public void recalculateRemainingDays(LocalDate actualDay){
        Long auxRemaining = ChronoUnit.DAYS.between(actualDay, endDate);
        if (auxRemaining <= 0){
            remainingDays = 0L;
            valid = false;
        }else{
            remainingDays = auxRemaining;
        }
    }

}
