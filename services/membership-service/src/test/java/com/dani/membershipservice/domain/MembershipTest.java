package com.dani.membershipservice.domain;

import com.dani.membershipservice.domain.models.Membership;
import com.dani.membershipservice.domain.models.MembershipType;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;


public class MembershipTest {

    @DisplayName("Recalculating remaining days before end date should get positive number")
    @Test
    public void recalculateRemainingDaysBeforeEndDate(){
        Membership notExpiredMonthlyMembership = new Membership(
                1L,
                MembershipType.MONTHLY,
                LocalDate.now(),
                300.00
        );

        Membership notExpiredQuarterlyMembership = new Membership(
                1L,
                MembershipType.QUARTERLY,
                LocalDate.now(),
                750.00
        );

        Membership notExpiredAnnuallyMembership = new Membership(
                1L,
                MembershipType.ANNUALLY,
                LocalDate.now(),
                2800.00
        );

        notExpiredMonthlyMembership.recalculateRemainingDays(notExpiredMonthlyMembership.getStartDate().plusDays(20));
        notExpiredQuarterlyMembership.recalculateRemainingDays(notExpiredQuarterlyMembership.getStartDate().plusDays(20));
        notExpiredAnnuallyMembership.recalculateRemainingDays(notExpiredAnnuallyMembership.getStartDate().plusDays(20));

        assertEquals(notExpiredMonthlyMembership.getRemainingDays(), 10);
        assertEquals(notExpiredQuarterlyMembership.getRemainingDays(), 70);
        assertEquals(notExpiredAnnuallyMembership.getRemainingDays(), 345);
    }

    @DisplayName("Recalculating remaining days after end date should get 0 and set valid=false")
    @Test
    public void recalculatingRemainingDaysAfterEndDate(){
        Membership expiredMonthlyMembership = new Membership(
                1L,
                MembershipType.MONTHLY,
                LocalDate.of(2025, 1, 1),
                300.00
        );

        Membership expiredQuarterlyMembership = new Membership(
                1L,
                MembershipType.QUARTERLY,
                LocalDate.of(2025, 1, 1),
                750.00
        );

        Membership expiredAnnuallyMembership = new Membership(
                1L,
                MembershipType.ANNUALLY,
                LocalDate.of(2025, 1, 1),
                2800.00
        );

        expiredMonthlyMembership.recalculateRemainingDays(LocalDate.now());
        expiredQuarterlyMembership.recalculateRemainingDays(LocalDate.now());
        expiredAnnuallyMembership.recalculateRemainingDays(LocalDate.now());

        assertEquals(0, expiredMonthlyMembership.getRemainingDays());
        assertEquals(0, expiredQuarterlyMembership.getRemainingDays());
        assertEquals(0, expiredAnnuallyMembership.getRemainingDays());

        assertTrue(!expiredMonthlyMembership.getValid());
        assertTrue(!expiredQuarterlyMembership.getValid());
        assertTrue(!expiredAnnuallyMembership.getValid());

    }

    @DisplayName("Renew monthly membership before end date should recalculate remaining days")
    @Test
    public void renewMonthlyMembershipBeforeEndDate(){
        //30 días
        Membership notExpiredMonthlyMembership1 = new Membership(
                1L,
                MembershipType.MONTHLY,
                LocalDate.now(),
                300.00
        );

        Membership notExpiredMonthlyMembership2 = new Membership(
                1L,
                MembershipType.MONTHLY,
                LocalDate.now(),
                300.00
        );

        Membership notExpiredMonthlyMembership3 = new Membership(
                1L,
                MembershipType.MONTHLY,
                LocalDate.now(),
                300.00
        );

        notExpiredMonthlyMembership1.renewMembership(MembershipType.MONTHLY, notExpiredMonthlyMembership1.getStartDate().plusDays(15), 300.00);
        notExpiredMonthlyMembership2.renewMembership(MembershipType.QUARTERLY, notExpiredMonthlyMembership2.getStartDate().plusDays(15), 750.00);
        notExpiredMonthlyMembership3.renewMembership(MembershipType.ANNUALLY, notExpiredMonthlyMembership3.getStartDate().plusDays(15), 2800.00);

        assertEquals(notExpiredMonthlyMembership1.getRemainingDays(), 45);
        assertEquals(notExpiredMonthlyMembership2.getRemainingDays(), 105);
        assertEquals(notExpiredMonthlyMembership3.getRemainingDays(), 380);
    }

    @DisplayName("Renew monthly membership after end date should set base remaining days")
    @Test
    public void renewMonthlyMembershipAfterEndDate(){
        Membership expiredMonthlyMembership1 = new Membership(
                1L,
                MembershipType.MONTHLY,
                LocalDate.of(2025, 1, 1),
                300.00
        );

        Membership expiredMonthlyMembership2 = new Membership(
                1L,
                MembershipType.MONTHLY,
                LocalDate.of(2025, 1, 1),
                300.00
        );

        Membership expiredMonthlyMembership3 = new Membership(
                1L,
                MembershipType.MONTHLY,
                LocalDate.of(2025, 1, 1),
                300.00
        );

        expiredMonthlyMembership1.renewMembership(MembershipType.MONTHLY, LocalDate.now(), 300.00);
        expiredMonthlyMembership2.renewMembership(MembershipType.QUARTERLY, LocalDate.now(), 750.00);
        expiredMonthlyMembership3.renewMembership(MembershipType.ANNUALLY, LocalDate.now(), 2800.00);

        assertEquals(expiredMonthlyMembership1.getRemainingDays(), 30);
        assertEquals(expiredMonthlyMembership2.getRemainingDays(), 90);
        assertEquals(expiredMonthlyMembership3.getRemainingDays(), 365);
    }

    @DisplayName("Renew quarterly membership before end date should recalculate remaining days")
    @Test
    public void renewQuarterlyMembershipBeforeEndDate(){
        Membership notExpiredQuarterlyMembership1 = new Membership(
                1L,
                MembershipType.QUARTERLY,
                LocalDate.now(),
                750.00
        );

        Membership notExpiredQuarterlyMembership2 = new Membership(
                1L,
                MembershipType.QUARTERLY,
                LocalDate.now(),
                750.00
        );

        Membership notExpiredQuarterlyMembership3 = new Membership(
                1L,
                MembershipType.QUARTERLY,
                LocalDate.now(),
                750.00
        );

        notExpiredQuarterlyMembership1.renewMembership(MembershipType.MONTHLY, notExpiredQuarterlyMembership1.getStartDate().plusDays(15), 300.00);
        notExpiredQuarterlyMembership2.renewMembership(MembershipType.QUARTERLY, notExpiredQuarterlyMembership2.getStartDate().plusDays(15), 750.00);
        notExpiredQuarterlyMembership3.renewMembership(MembershipType.ANNUALLY, notExpiredQuarterlyMembership3.getStartDate().plusDays(15), 2800.00);

        assertEquals(notExpiredQuarterlyMembership1.getRemainingDays(), 105);
        assertEquals(notExpiredQuarterlyMembership2.getRemainingDays(), 165);
        assertEquals(notExpiredQuarterlyMembership3.getRemainingDays(), 440);
    }

    @DisplayName("Renew quarterly membership after end date should set base remaining days")
    @Test
    public void renewQuarterlyMembershipAfterEndDate(){
        Membership expiredQuarterlyMembership1 = new Membership(
                1L,
                MembershipType.QUARTERLY,
                LocalDate.of(2025, 1, 1),
                750.00
        );

        Membership expiredQuarterlyMembership2 = new Membership(
                1L,
                MembershipType.QUARTERLY,
                LocalDate.of(2025, 1, 1),
                750.00
        );

        Membership expiredQuarterlyMembership3 = new Membership(
                1L,
                MembershipType.QUARTERLY,
                LocalDate.of(2025, 1, 1),
                750.00
        );

        expiredQuarterlyMembership1.renewMembership(MembershipType.MONTHLY, LocalDate.now(), 300.00);
        expiredQuarterlyMembership2.renewMembership(MembershipType.QUARTERLY, LocalDate.now(), 750.00);
        expiredQuarterlyMembership3.renewMembership(MembershipType.ANNUALLY, LocalDate.now(), 2800.00);

        assertEquals(expiredQuarterlyMembership1.getRemainingDays(), 30);
        assertEquals(expiredQuarterlyMembership2.getRemainingDays(), 90);
        assertEquals(expiredQuarterlyMembership3.getRemainingDays(), 365);
    }

    @DisplayName("Renew annually membership before end date should recalculate remaining days")
    @Test
    public void renewAnnuallyMembershipBeforeEndDate(){
        //365 días
        Membership notExpiredAnnuallyMembership1 = new Membership(
                1L,
                MembershipType.ANNUALLY,
                LocalDate.now(),
                2800.00
        );

        Membership notExpiredAnnuallyMembership2 = new Membership(
                1L,
                MembershipType.ANNUALLY,
                LocalDate.now(),
                2800.00
        );

        Membership notExpiredAnnuallyMembership3 = new Membership(
                1L,
                MembershipType.ANNUALLY,
                LocalDate.now(),
                2800.00
        );

        notExpiredAnnuallyMembership1.renewMembership(MembershipType.MONTHLY, notExpiredAnnuallyMembership1.getStartDate().plusDays(15), 300.00);
        notExpiredAnnuallyMembership2.renewMembership(MembershipType.QUARTERLY, notExpiredAnnuallyMembership2.getStartDate().plusDays(15), 750.00);
        notExpiredAnnuallyMembership3.renewMembership(MembershipType.ANNUALLY, notExpiredAnnuallyMembership3.getStartDate().plusDays(15), 2800.00);

        assertEquals(notExpiredAnnuallyMembership1.getRemainingDays(), 380);
        assertEquals(notExpiredAnnuallyMembership2.getRemainingDays(), 440);
        assertEquals(notExpiredAnnuallyMembership3.getRemainingDays(), 715);
    }

    @DisplayName("Renew annually membership after end date should set base remaining days")
    @Test
    public void renewAnnuallyMembershipAfterEndDate(){
        Membership expiredAnnuallyMembership1 = new Membership(
                1L,
                MembershipType.ANNUALLY,
                LocalDate.of(2025, 1, 1),
                2800.00
        );

        Membership expiredAnnuallyMembership2 = new Membership(
                1L,
                MembershipType.ANNUALLY,
                LocalDate.of(2025, 1, 1),
                2800.00
        );

        Membership expiredAnnuallyMembership3 = new Membership(
                1L,
                MembershipType.ANNUALLY,
                LocalDate.of(2025, 1, 1),
                2800.00
        );

        expiredAnnuallyMembership1.renewMembership(MembershipType.MONTHLY, LocalDate.now(), 300.00);
        expiredAnnuallyMembership2.renewMembership(MembershipType.QUARTERLY, LocalDate.now(), 750.00);
        expiredAnnuallyMembership3.renewMembership(MembershipType.ANNUALLY, LocalDate.now(), 2800.00);

        assertEquals(expiredAnnuallyMembership1.getRemainingDays(), 30);
        assertEquals(expiredAnnuallyMembership2.getRemainingDays(), 90);
        assertEquals(expiredAnnuallyMembership3.getRemainingDays(), 365);
    }
}
