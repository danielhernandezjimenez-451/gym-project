package com.dani.memberservice.infrastructure.adapters;

import com.dani.memberservice.application.services.MemberEventProducer;
import com.dani.memberservice.domain.models.Member;
import com.dani.memberservice.domain.ports.out.MemberRepositoryPort;
import com.dani.memberservice.infrastructure.entities.MemberEntity;
import com.dani.memberservice.infrastructure.entities.MemberMapper;
import com.dani.memberservice.infrastructure.repositories.JpaMemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class JpaMemberRepositoryAdapter implements MemberRepositoryPort {

    private final JpaMemberRepository jpaMemberRepository;
    private final MemberMapper mapper;
    private final MemberEventProducer producer;

    @Override
    public Member save(Member member) {
        MemberEntity memberEntity = mapper.toEntity(member);
        MemberEntity savedMemberEntity = jpaMemberRepository.save(memberEntity);
        return mapper.toDomain(savedMemberEntity);
    }

    @Override
    public Optional<Member> findById(Long memberId) {
        return jpaMemberRepository.findById(memberId)
                .map(memberEntity -> mapper.toDomain(memberEntity));
    }

    @Override
    public List<Member> findAll() {
        return jpaMemberRepository.findAll().stream()
                .map(memberEntity -> mapper.toDomain(memberEntity))
                .toList();
    }

    @Override
    public Optional<Member> update(Member member) {
        if (jpaMemberRepository.existsById(member.getMemberId())){
            MemberEntity memberEntity = mapper.toEntity(member);
            MemberEntity updatedMemberEntity = jpaMemberRepository.save(memberEntity);
            return Optional.of(mapper.toDomain(updatedMemberEntity));
        }
        return Optional.empty();
    }

    @Override
    public boolean deleteById(Long memberId) {
        if(jpaMemberRepository.existsById(memberId)){
            Long membershipId = jpaMemberRepository.findById(memberId).get().getMembershipId();
            producer.publishMembershipToDelete(membershipId);
            jpaMemberRepository.deleteById(memberId);
            return true;
        }
        return false;
    }
}
