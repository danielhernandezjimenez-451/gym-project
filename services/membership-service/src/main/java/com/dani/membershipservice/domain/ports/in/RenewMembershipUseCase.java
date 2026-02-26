package com.dani.membershipservice.domain.ports.in;

import com.dani.membershipservice.domain.models.Membership;
import com.dani.membershipservice.domain.models.MembershipType;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.Optional;

/*Talvez ya no necesite esta interfaz ya que no es un caso que se realice en mi repositorio*/


public interface RenewMembershipUseCase {
    Optional<Membership> renewMembership(MembershipType membershipType, LocalDate startDate, Double price);
}
