package com.dani.membershipservice.infrastructure.entities;

import com.dani.membershipservice.domain.models.MembershipType;
import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Getter
@Setter
public class MembershipEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long membershipId;
    @Enumerated(EnumType.STRING)
    private MembershipType membershipType;
    private LocalDate startDate;
    private LocalDate endDate;
    private Long remainingDays;
    private Double price;
    private Boolean valid;
}