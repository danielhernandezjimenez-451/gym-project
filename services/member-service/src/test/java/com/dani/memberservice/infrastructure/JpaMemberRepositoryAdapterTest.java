package com.dani.memberservice.infrastructure;

import com.dani.memberservice.application.services.MemberEventProducer;
import com.dani.memberservice.domain.models.Member;
import com.dani.memberservice.infrastructure.adapters.JpaMemberRepositoryAdapter;
import com.dani.memberservice.infrastructure.entities.MemberEntity;
import com.dani.memberservice.infrastructure.entities.MemberMapper;
import com.dani.memberservice.infrastructure.repositories.JpaMemberRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class JpaMemberRepositoryAdapterTest {

    @InjectMocks
    private JpaMemberRepositoryAdapter jpaMemberRepositoryAdapter;

    @Mock
    private JpaMemberRepository jpaMemberRepository;
    @Mock
    private MemberMapper mapper;
    @Mock
    private MemberEventProducer producer;

    @BeforeEach
    void setUp(){
        MockitoAnnotations.openMocks(this);
    }

    @DisplayName("Saving correct member")
    @Test
    public void successfullySaveMember(){
        MemberEntity memberEntity = new MemberEntity(1L, "Alejandro", "Quiroz", "ale@mail.com", "4559876123", 1L);
        Member member = new Member(1L, "Alejandro", "Quiroz", "ale@mail.com", "4559876123", 1L);

        Mockito.when(mapper.toEntity(member)).thenReturn(memberEntity);
        Mockito.when(jpaMemberRepository.save(memberEntity)).thenReturn(memberEntity);
        Mockito.when(mapper.toDomain(memberEntity)).thenReturn(new Member(1L, "Alejandro", "Quiroz", "ale@mail.com", "4559876123", 1L));

        Member savedMember = jpaMemberRepositoryAdapter.save(member);

        assertEquals(member.getMemberId(), savedMember.getMemberId());
        assertEquals(member.getFirstName(), savedMember.getFirstName());
        assertEquals(member.getLastName(), savedMember.getLastName());
        assertEquals(member.getEmail(), savedMember.getEmail());
        assertEquals(member.getPhoneNumber(), savedMember.getPhoneNumber());
        assertEquals(member.getMembershipId(), savedMember.getMembershipId());

        Mockito.verify(mapper).toEntity(member);
        Mockito.verify(jpaMemberRepository).save(memberEntity);
        Mockito.verify(mapper).toDomain(memberEntity);
    }

    @DisplayName("Retrieving existing member")
    @Test
    public void successfullyRetrieveMember(){
        MemberEntity memberEntity = new MemberEntity(1L, "Alejandro", "Quiroz", "ale@mail.com", "4559876123", 1L);
        Member member = new Member(1L, "Alejandro", "Quiroz", "ale@mail.com", "4559876123", 1L);
        Long memberId = 1L;

        Mockito.when(mapper.toDomain(memberEntity)).thenReturn(member);
        Mockito.when(jpaMemberRepository.findById(1L)).thenReturn(Optional.of(memberEntity));

        Optional<Member> optionalMember = jpaMemberRepositoryAdapter.findById(memberId);
        Member retrievedMember = optionalMember.get();

        assertEquals(memberEntity.getMemberId(), retrievedMember.getMemberId());
        assertEquals(memberEntity.getFirstName(), retrievedMember.getFirstName());
        assertEquals(memberEntity.getLastName(), retrievedMember.getLastName());
        assertEquals(memberEntity.getEmail(), retrievedMember.getEmail());
        assertEquals(memberEntity.getPhoneNumber(), retrievedMember.getPhoneNumber());
        assertEquals(memberEntity.getMembershipId(), retrievedMember.getMembershipId());

        Mockito.verify(mapper).toDomain(memberEntity);
        Mockito.verify(jpaMemberRepository).findById(memberId);
    }

    @DisplayName("Retrieving non-existing member")
    @Test
    public void unsuccessfullyRetrieveMember(){
        Long memberId = -1L;

        Mockito.when(jpaMemberRepository.findById(memberId)).thenReturn(Optional.empty());
        Optional<Member> notFoundMember = jpaMemberRepositoryAdapter.findById(memberId);

        assertTrue(notFoundMember.isEmpty());

        Mockito.verify(jpaMemberRepository).findById(memberId);
        Mockito.verifyNoInteractions(mapper);
    }

    @DisplayName("Retrieving existing members")
    @Test
    public void successfullyRetrieveMembers(){
        List<MemberEntity> members = new ArrayList<>();
        members.add(new MemberEntity(1L, "Alejandro", "Quiroz", "ale@mail.com", "4559876123", 1L));
        members.add(new MemberEntity(2L, "Patricia", "Gutiérrez", "paty@mail.com", "4559576123", 2L));

        Mockito.when(jpaMemberRepository.findAll()).thenReturn(members);

        Mockito.when(mapper.toDomain(members.get(0)))
                .thenReturn(new Member(1L, "Alejandro", "Quiroz", "ale@mail.com", "4559876123", 1L));
        Mockito.when(mapper.toDomain(members.get(1)))
                .thenReturn(new Member(2L, "Patricia", "Gutiérrez", "paty@mail.com", "4559576123", 2L));

        List<Member> retrievedMembers = jpaMemberRepositoryAdapter.findAll();

        assertEquals(members.size(), retrievedMembers.size());

        assertEquals(members.get(0).getFirstName(), retrievedMembers.get(0).getFirstName());
        assertEquals(members.get(1).getFirstName(), retrievedMembers.get(1).getFirstName());

        Mockito.verify(jpaMemberRepository).findAll();
        Mockito.verify(mapper, Mockito.times(2)).toDomain(Mockito.any(MemberEntity.class));

    }

    @DisplayName("Retrieving non-existing members")
    @Test
    public void unsuccessfullyRetrieveMembers(){
        Mockito.when(jpaMemberRepository.findAll()).thenReturn(Collections.emptyList());

        List<Member> notFoundMembers = jpaMemberRepositoryAdapter.findAll();

        assertTrue(notFoundMembers.isEmpty());

        Mockito.verify(jpaMemberRepository).findAll();
        Mockito.verifyNoInteractions(mapper);

    }

    @DisplayName("Updating existing member")
    @Test
    public void successfullyUpdateMember(){
        MemberEntity memberEntity = new MemberEntity(1L, "Alejandro", "Quiroz", "ale@mail.com", "4559876123", 1L);
        Member member = new Member(1L, "Alejandro", "Quiroz", "ale@mail.com", "4559876123", 1L);

        Mockito.when(jpaMemberRepository.existsById(member.getMemberId())).thenReturn(true);
        Mockito.when(mapper.toEntity(member)).thenReturn(memberEntity);
        Mockito.when(jpaMemberRepository.save(memberEntity)).thenReturn(memberEntity);
        Mockito.when(mapper.toDomain(memberEntity)).thenReturn(member);

        Optional<Member> optionalMember = jpaMemberRepositoryAdapter.update(member);
        Member updatedMember = optionalMember.get();

        assertEquals(member.getMemberId(), updatedMember.getMemberId());
        assertEquals(member.getFirstName(), updatedMember.getFirstName());
        assertEquals(member.getLastName(), updatedMember.getLastName());
        assertEquals(member.getEmail(), updatedMember.getEmail());
        assertEquals(member.getPhoneNumber(), updatedMember.getPhoneNumber());
        assertEquals(member.getMembershipId(), updatedMember.getMembershipId());

        Mockito.verify(jpaMemberRepository).existsById(member.getMemberId());
        Mockito.verify(mapper).toEntity(member);
        Mockito.verify(jpaMemberRepository).save(memberEntity);
        Mockito.verify(mapper).toDomain(memberEntity);
    }

    @DisplayName("Updating non-existing member")
    @Test
    public void unsuccessfullyUpdateMember(){
        Member member = new Member(1L, "Alejandro", "Quiroz", "ale@mail.com", "4559876123", 1L);
        MemberEntity memberEntity = new MemberEntity(1L, "Alejandro", "Quiroz", "ale@mail.com", "4559876123", 1L);

        Mockito.when(jpaMemberRepository.existsById(member.getMemberId())).thenReturn(false);

        Optional<Member> nonExistingMember = jpaMemberRepositoryAdapter.update(member);

        assertTrue(nonExistingMember.isEmpty());

        Mockito.verifyNoInteractions(mapper);
        Mockito.verify(jpaMemberRepository, Mockito.times(0)).save(memberEntity);
    }

    @DisplayName("Deleting existing member")
    @Test
    public void successfullyDeleteMember(){
        Long memberId = 1L;
        MemberEntity memberEntity = new MemberEntity(1L, "Alejandro", "Quiroz", "ale@mail.com", "4559876123", 1L);


        Mockito.when(jpaMemberRepository.existsById(memberId)).thenReturn(true);
        Mockito.when(jpaMemberRepository.findById(memberId)).thenReturn(Optional.of(memberEntity));
        Mockito.doNothing().when(producer).publishMembershipToDelete(memberEntity.getMembershipId());
        Mockito.doNothing().when(jpaMemberRepository).deleteById(memberId);

        boolean deleted = jpaMemberRepositoryAdapter.deleteById(memberId);

        assertTrue(deleted);

        Mockito.verify(jpaMemberRepository).existsById(memberId);
        Mockito.verify(jpaMemberRepository).deleteById(memberId);
    }

    @DisplayName("Deleting non-existing member")
    @Test
    public void unsuccessfullyDeleteMember(){
        Long memberId = 1L;

        Mockito.when(jpaMemberRepository.existsById(memberId)).thenReturn(false);

        boolean deletedMember = jpaMemberRepositoryAdapter.deleteById(memberId);

        assertFalse(deletedMember);

        Mockito.verify(jpaMemberRepository).existsById(memberId);
        Mockito.verify(jpaMemberRepository, Mockito.times(0)).deleteById(memberId);
    }


}
