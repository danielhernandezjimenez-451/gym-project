package com.dani.memberservice.infrastructure.config;

import com.dani.memberservice.application.services.MemberService;
import com.dani.memberservice.application.usecases.*;
import com.dani.memberservice.domain.ports.in.DeleteMembershipUseCase;
import com.dani.memberservice.domain.ports.in.GetMembershipInfoUseCase;
import com.dani.memberservice.domain.ports.out.MemberRepositoryPort;
import com.dani.memberservice.domain.ports.out.MembershipServicePort;
import com.dani.memberservice.infrastructure.adapters.MembershipServiceAdapter;
import com.dani.memberservice.infrastructure.adapters.JpaMemberRepositoryAdapter;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

@Configuration
public class ApplicationConfiguration {

    @Bean
    public MemberService memberService(MemberRepositoryPort memberRepositoryPort, GetMembershipInfoUseCase getMembershipInfoUseCase, DeleteMembershipUseCase deleteMembershipUseCase){
        return new MemberService(
                new CreateMemberUseCaseImpl(memberRepositoryPort),
                new DeleteMemberUseCaseImpl(memberRepositoryPort),
                getMembershipInfoUseCase,
                new RetrieveMemberUseCaseImpl(memberRepositoryPort),
                new UpdateMemberUseCaseImpl(memberRepositoryPort),
                deleteMembershipUseCase
        );
    }

    @Bean
    public MemberRepositoryPort memberRepositoryPort(JpaMemberRepositoryAdapter jpaMemberRepositoryAdapter){
        return jpaMemberRepositoryAdapter;
    }

    @Bean
    public MembershipServicePort membershipServicePort(RestTemplate restTemplateConfig){
        return new MembershipServiceAdapter(restTemplateConfig);
    }

    @Bean
    public  GetMembershipInfoUseCase getMembershipInfoUseCase(MembershipServicePort membershipServicePort){
        return new GetMembershipInfoUseCaseImpl(membershipServicePort);
    }

    @Bean
    public DeleteMembershipUseCase deleteMembershipUseCase(MembershipServicePort membershipServicePort){
        return new DeleteMembershipUseCaseImpl(membershipServicePort);
    }

    /*
    @Bean
    public RestTemplate restTemplate() {
        RestTemplate restTemplate = new RestTemplate();

        restTemplate.getInterceptors().add((request, body, execution) -> {
            String token = getTokenFromRequest();

            if (token != null) {
                request.getHeaders().add("Authorization", token);
            }

            return execution.execute(request, body);
        });

        return restTemplate;
    }

    private String getTokenFromRequest() {
        ServletRequestAttributes attrs =
                (ServletRequestAttributes) RequestContextHolder.getRequestAttributes();

        if (attrs == null) return null;

        HttpServletRequest request = attrs.getRequest();
        return request.getHeader("Authorization");
    }

     */

}
