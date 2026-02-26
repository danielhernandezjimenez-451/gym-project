package com.dani.membershipservice.infrastructure.config;

import com.dani.membershipservice.application.services.MembershipService;
import com.dani.membershipservice.application.usecases.CreateMembershipUseCaseImpl;
import com.dani.membershipservice.application.usecases.DeleteMembershipUseCaseImpl;
import com.dani.membershipservice.application.usecases.RetrieveMembershipUseCaseImpl;
import com.dani.membershipservice.application.usecases.UpdateMembershipUseCaseImpl;
import com.dani.membershipservice.domain.ports.out.MembershipRepositoryPort;
import com.dani.membershipservice.infrastructure.adapters.JpaMembershipRepositoryAdapter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ApplicationConfiguration {
    /*
    @Bean
    public MembershipService taskService(MembershipRepositoryPort membershipRepositoryPort) {
        return new MembershipService(
                new CreateMembershipUseCaseImpl(membershipRepositoryPort),
                new RetrieveMembershipUseCaseImpl(membershipRepositoryPort),
                new UpdateMembershipUseCaseImpl(membershipRepositoryPort),
                new DeleteMembershipUseCaseImpl(membershipRepositoryPort),
                new RenewMembershipUseCaseImpl(membershipRepositoryPort)
        );
    }
     */

    @Bean
    public MembershipService membershipService(MembershipRepositoryPort membershipRepositoryPort){
        return new MembershipService(
                new CreateMembershipUseCaseImpl(membershipRepositoryPort),
                new RetrieveMembershipUseCaseImpl(membershipRepositoryPort),
                new UpdateMembershipUseCaseImpl(membershipRepositoryPort),
                new DeleteMembershipUseCaseImpl(membershipRepositoryPort)
        );
    }

    @Bean
    public MembershipRepositoryPort membershipRepositoryPort(JpaMembershipRepositoryAdapter membershipRepositoryAdapter) {
        return membershipRepositoryAdapter;
    }
}
