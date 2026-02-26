package com.dani.membershipservice.infrastructure.adapters;

import com.dani.membershipservice.infrastructure.adapters.dto.MemberDeletedEvent;
import com.dani.membershipservice.domain.models.Membership;
import com.dani.membershipservice.domain.ports.out.MembershipRepositoryPort;
import com.dani.membershipservice.infrastructure.entities.MembershipEntity;
import com.dani.membershipservice.infrastructure.entities.MembershipMapper;
import com.dani.membershipservice.infrastructure.repositories.JpaMembershipRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
@RequiredArgsConstructor
public class JpaMembershipRepositoryAdapter implements MembershipRepositoryPort {


    private final JpaMembershipRepository jpaMembershipRepository;
    private final MembershipMapper mapper;

    @Override
    public Membership save(Membership membership) {
        MembershipEntity membershipEntity = mapper.toEntity(membership);
        MembershipEntity savedMembershipEntity = jpaMembershipRepository.save(membershipEntity);
        return mapper.toDomain(savedMembershipEntity);
    }

    @Override
    public Optional<Membership> findById(Long membershipId) {
        Optional<MembershipEntity> membershipEntity = jpaMembershipRepository.findById(membershipId);
        Optional<Membership> optionalMembership =
                membershipEntity.map(entity -> mapper.toDomain(entity));
        return optionalMembership;
    }

    @Override
    public List<Membership> findAll() {
        return jpaMembershipRepository.findAll()
                .stream()
                .map(entity -> mapper.toDomain(entity))
                .toList();
    }

    @Override
    public Optional<Membership> update(Membership membership) {
        if (jpaMembershipRepository.existsById(membership.getMembershipId())){
            MembershipEntity membershipEntity = mapper.toEntity(membership);
            MembershipEntity updatedMembershipEntity = jpaMembershipRepository.save(membershipEntity);
            return Optional.of(mapper.toDomain(updatedMembershipEntity));
        }
        return Optional.empty();
    }

    @Override
    public boolean deleteById(Long membershipId) {
        if (jpaMembershipRepository.existsById(membershipId)){
            jpaMembershipRepository.deleteById(membershipId);
            return true;
        }
        return false;
    }

    @KafkaListener(topics = "member-events", groupId = "membership-group")
    public void handleMemberDeleted(MemberDeletedEvent event){
        deleteById(event.membershipId());
    }


}
