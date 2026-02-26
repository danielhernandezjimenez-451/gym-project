package com.dani.memberservice.infrastructure.adapters;

import com.dani.memberservice.domain.models.MembershipInfo;
import com.dani.memberservice.domain.ports.out.MembershipServicePort;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDate;

@Component
@RequiredArgsConstructor
public class MembershipServiceAdapter implements MembershipServicePort {

    private final RestTemplate restTemplate;

    @Override
    public MembershipInfo getMemberShipInfo(Long membershipId) {
        String apiUrl = "http://localhost:8082/api/v1/memberships/" + membershipId;


        ResponseEntity<JsonMemberhsip> membershipResponse = restTemplate.getForEntity(apiUrl, JsonMemberhsip.class);
        JsonMemberhsip jsonMemberhsip = membershipResponse.getBody();
        if (jsonMemberhsip == null){
            return null;
        }
        return new MembershipInfo(jsonMemberhsip.getMembershipId(),
                jsonMemberhsip.getEndDate(),
                jsonMemberhsip.getPrice(),
                jsonMemberhsip.getValid());
    }

    @Override
    public void deleteMembershipById(Long membershipId) {
        String apiUrl = "http://localhost:8082/api/v1/memberships/" + membershipId;
        restTemplate.delete(apiUrl);
    }

    @Getter
    public static class JsonMemberhsip{
        private Long membershipId;
        private String membershipType;
        private LocalDate startDate;
        private LocalDate endDate;
        private Long remainingDays;
        private Double price;
        private Boolean valid;
    }
}
