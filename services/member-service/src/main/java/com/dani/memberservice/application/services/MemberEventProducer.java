package com.dani.memberservice.application.services;

import com.dani.memberservice.application.services.dto.MemberDeletedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class MemberEventProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishMembershipToDelete(Long membershipId){
        kafkaTemplate.send("member-events", new MemberDeletedEvent(membershipId));
    }
}
