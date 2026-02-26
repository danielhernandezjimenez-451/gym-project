package com.dani.membershipservice.domain.models;

import java.time.LocalDate;
import java.time.LocalDateTime;

public enum MembershipType {
    MONTHLY {
        public LocalDate addMembershipDuration(LocalDate startDate){
            return startDate.plusDays(30);
        }
    },
    QUARTERLY {
        public LocalDate addMembershipDuration(LocalDate startDate){
            return startDate.plusDays(90);
        }
    },
    ANNUALLY {
        public LocalDate addMembershipDuration(LocalDate startDate){
            return startDate.plusDays(365);
        }
    };

    public abstract LocalDate addMembershipDuration(LocalDate startDate);
}
