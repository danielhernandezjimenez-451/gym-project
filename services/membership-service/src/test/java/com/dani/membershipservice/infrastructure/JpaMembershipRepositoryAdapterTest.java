package com.dani.membershipservice.infrastructure;

import com.dani.membershipservice.domain.models.Membership;
import com.dani.membershipservice.domain.models.MembershipType;
import com.dani.membershipservice.infrastructure.adapters.JpaMembershipRepositoryAdapter;
import com.dani.membershipservice.infrastructure.entities.MembershipEntity;
import com.dani.membershipservice.infrastructure.entities.MembershipMapper;
import com.dani.membershipservice.infrastructure.repositories.JpaMembershipRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class JpaMembershipRepositoryAdapterTest {

    @InjectMocks
    private JpaMembershipRepositoryAdapter jpaMembershipRepositoryAdapter;

    @Mock
    JpaMembershipRepository jpaMembershipRepository;

    @Mock
    MembershipMapper mapper;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @DisplayName("Saving correct member")
    @Test
    public void successfullySaveMembership(){
        MembershipEntity membershipEntity = new MembershipEntity(null, MembershipType.MONTHLY, LocalDate.now(), LocalDate.now().plusDays(30), 1L, 300.00, true);
        Membership membership = new Membership(null, MembershipType.MONTHLY, LocalDate.now(), 300.00);
        MembershipEntity savedMembershipEntity = new MembershipEntity(1L, MembershipType.MONTHLY, LocalDate.now(), LocalDate.now().plusDays(30), 1L, 300.00, true);
        Membership savedMembership = new Membership(1L, MembershipType.MONTHLY, LocalDate.now(), 300.00);

        Mockito.when(mapper.toEntity(membership)).thenReturn(membershipEntity);
        Mockito.when(jpaMembershipRepository.save(membershipEntity)).thenReturn(savedMembershipEntity);
        Mockito.when(mapper.toDomain(savedMembershipEntity)).thenReturn(savedMembership);

        Membership testSavedMembership = jpaMembershipRepositoryAdapter.save(membership);

        assertEquals(savedMembership, testSavedMembership);

        Mockito.verify(mapper).toEntity(membership);
        Mockito.verify(jpaMembershipRepository).save(membershipEntity);
        Mockito.verify(mapper).toDomain(savedMembershipEntity);
    }

    @DisplayName("Retrieving existing membership")
    @Test
    public void successfullyRetrieveMembership(){
        MembershipEntity membershipEntity = new MembershipEntity(null, MembershipType.MONTHLY, LocalDate.now(), LocalDate.now().plusDays(30), 1L, 300.00, true);
        Membership membership = new Membership(null, MembershipType.MONTHLY, LocalDate.now(), 300.00);
        Long membershipId = 1L;

        Mockito.when(jpaMembershipRepository.findById(membershipId)).thenReturn(Optional.of(membershipEntity));
        Mockito.when(mapper.toDomain(membershipEntity)).thenReturn(membership);

        Optional<Membership> optionalMembership = jpaMembershipRepositoryAdapter.findById(membershipId);
        Membership retrievedMembership = optionalMembership.get();

        assertEquals(membership, retrievedMembership);

        Mockito.verify(jpaMembershipRepository).findById(membershipId);
        Mockito.verify(mapper).toDomain(membershipEntity);
    }

    @DisplayName("Retrieving non existing membership")
    @Test
    public void unsuccessfullyRetrieveMembership(){
        Long membershipId = -1L;

        Mockito.when(jpaMembershipRepository.findById(membershipId)).thenReturn(Optional.empty());

        Optional<Membership> notFoundMembership = jpaMembershipRepositoryAdapter.findById(membershipId);

        assertTrue(notFoundMembership.isEmpty());

        Mockito.verify(jpaMembershipRepository).findById(membershipId);
        Mockito.verifyNoInteractions(mapper);
    }

    @DisplayName("Retrieving existing memberships")
    @Test
    public void successfullyRetrieveMemberships(){
        List<MembershipEntity> membershipEntities = new ArrayList<>();
        membershipEntities.add(new MembershipEntity(1l, MembershipType.MONTHLY, LocalDate.now(), LocalDate.now().plusDays(30), 30l, 300.00, true));
        membershipEntities.add(new MembershipEntity(2l, MembershipType.QUARTERLY, LocalDate.now(), LocalDate.now().plusDays(90), 90l, 750.00, true));

        Mockito.when(jpaMembershipRepository.findAll()).thenReturn(membershipEntities);
        Mockito.when(mapper.toDomain(membershipEntities.get(0))).thenReturn(
                new Membership(1l, MembershipType.MONTHLY, LocalDate.now(), LocalDate.now().plusDays(30), 30l, 300.00, true)
        );
        Mockito.when(mapper.toDomain(membershipEntities.get(1))).thenReturn(
                new Membership(2l, MembershipType.QUARTERLY, LocalDate.now(), LocalDate.now().plusDays(90), 90l, 750.00, true)
        );

        List<Membership> memberships = jpaMembershipRepositoryAdapter.findAll();

        assertEquals(memberships.get(0).getMembershipType(), membershipEntities.get(0).getMembershipType());
        assertEquals(memberships.get(1).getMembershipType(), membershipEntities.get(1).getMembershipType());

        Mockito.verify(jpaMembershipRepository).findAll();
        Mockito.verify(mapper, Mockito.times(2)).toDomain(Mockito.any(MembershipEntity.class));
    }

    @DisplayName("Retrieving non-existing memberships")
    @Test
    public void unsuccessfullyRetrieveMemberships() {
        Mockito.when(jpaMembershipRepository.findAll()).thenReturn(Collections.emptyList());

        List<Membership> notFoundMemberships = jpaMembershipRepositoryAdapter.findAll();

        assertTrue(notFoundMemberships.isEmpty());

        Mockito.verify(jpaMembershipRepository).findAll();
        Mockito.verifyNoInteractions(mapper);
    }

    @DisplayName("Updating existing membership")
    @Test
    public void successfullyUpdateMembership() {
        LocalDate startDate = LocalDate.of(2025, 1, 1);
        LocalDate endDate = startDate.plusDays(30);
        MembershipEntity membershipEntity = new MembershipEntity(1L, MembershipType.MONTHLY, startDate, endDate, 30L, 300.00, true);
        Membership membership = new Membership(1L, MembershipType.MONTHLY, startDate, endDate, 30L, 300.00, true);

        Mockito.when(jpaMembershipRepository.existsById(membership.getMembershipId())).thenReturn(true);
        Mockito.when(mapper.toEntity(membership)).thenReturn(membershipEntity);
        Mockito.when(jpaMembershipRepository.save(membershipEntity)).thenReturn(membershipEntity);
        Mockito.when(mapper.toDomain(membershipEntity)).thenReturn(membership);

        Optional<Membership> optionalMembership = jpaMembershipRepositoryAdapter.update(membership);
        Membership updatedMembership = optionalMembership.get();

        assertEquals(membership, updatedMembership);

        Mockito.verify(jpaMembershipRepository).existsById(membership.getMembershipId());
        Mockito.verify(mapper).toEntity(membership);
        Mockito.verify(jpaMembershipRepository).save(membershipEntity);
        Mockito.verify(mapper).toDomain(membershipEntity);
    }

    @DisplayName("Updating non-existing membership")
    @Test
    public void unsuccessfullyUpdateMembership() {
        LocalDate startDate = LocalDate.of(2025, 1, 1);
        LocalDate endDate = startDate.plusDays(30);
        Membership membership = new Membership(1L, MembershipType.MONTHLY, startDate, endDate, 30L, 300.00, true);
        MembershipEntity membershipEntity = new MembershipEntity(1L, MembershipType.MONTHLY, startDate, endDate, 30L, 300.00, true);

        Mockito.when(jpaMembershipRepository.existsById(membership.getMembershipId())).thenReturn(false);
        Optional<Membership> nonExistingMembership = jpaMembershipRepositoryAdapter.update(membership);

        assertTrue(nonExistingMembership.isEmpty());

        Mockito.verifyNoInteractions(mapper);
        Mockito.verify(jpaMembershipRepository, Mockito.times(0)).save(membershipEntity);
    }

    @DisplayName("Deleting existing membership")
    @Test
    public void successfullyDeleteMembership() {
        Long membershipId = 1L;

        Mockito.when(jpaMembershipRepository.existsById(membershipId)).thenReturn(true);
        Mockito.doNothing().when(jpaMembershipRepository).deleteById(membershipId);

        boolean deleted = jpaMembershipRepositoryAdapter.deleteById(membershipId);
        assertTrue(deleted);

        Mockito.verify(jpaMembershipRepository).existsById(membershipId);
        Mockito.verify(jpaMembershipRepository).deleteById(membershipId);
    }

    @DisplayName("Deleting non-existing membership")
    @Test
    public void unsuccessfullyDeleteMembership() {
        Long membershipId = 1L;

        Mockito.when(jpaMembershipRepository.existsById(membershipId)).thenReturn(false);

        boolean deletedMembership = jpaMembershipRepositoryAdapter.deleteById(membershipId);

        assertFalse(deletedMembership);

        Mockito.verify(jpaMembershipRepository).existsById(membershipId);
        Mockito.verify(jpaMembershipRepository, Mockito.times(0)).deleteById(membershipId);
    }


}
