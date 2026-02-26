package com.dani.membershipservice.infrastructure.controllers;

import com.dani.membershipservice.application.services.MembershipService;
import com.dani.membershipservice.domain.models.Membership;
import com.dani.membershipservice.infrastructure.controllers.dto.MembershipRequest;
import com.dani.membershipservice.infrastructure.controllers.dto.MembershipResponse;
import com.dani.membershipservice.infrastructure.controllers.exceptions.MembershipNotFoundException;
import com.dani.membershipservice.infrastructure.entities.MembershipEntity;
import com.dani.membershipservice.infrastructure.entities.MembershipMapper;
import com.dani.membershipservice.infrastructure.repositories.JpaMembershipRepository;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/memberships")
public class MembershipController {

    private final MembershipService membershipService;
    private final JpaMembershipRepository jpaMembershipRepository;
    private final MembershipMapper membershipMapper;

    @GetMapping
    public ResponseEntity<List<MembershipResponse>> getAllMemberships(){
        List<Membership> memberships = membershipService.getAllMemberships();
        List<MembershipResponse> responses = memberships.stream().map(membershipMapper::toResponse).toList();
        return new ResponseEntity<>(responses, HttpStatus.OK);
    }

    @GetMapping("/{membershipId}")
    public ResponseEntity<MembershipResponse> getMembershipById(@PathVariable Long membershipId){
        return membershipService.getMembershipById(membershipId)
                .map(membershipMapper::toResponse)
                .map(membership -> new ResponseEntity<>(membership, HttpStatus.OK))
                .orElseThrow(() -> new MembershipNotFoundException("Membership not found to retrieve with id: " + membershipId));
    }

    @PostMapping
    public ResponseEntity<MembershipResponse> createMembership(@RequestBody @Valid MembershipRequest request){
        Membership membership = membershipMapper.toDomain(null, request);
        Membership createdMembership = membershipService.createMembership(membership);
        System.out.println(createdMembership);
        MembershipResponse response = membershipMapper.toResponse(createdMembership);
        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }

    @PostMapping("/{membershipId}")
    public ResponseEntity<MembershipResponse> renewMembership(@PathVariable Long membershipId, @RequestBody @Valid MembershipRequest request){
        if (jpaMembershipRepository.existsById(membershipId)){
            Optional<MembershipEntity> optMembershipEntity = jpaMembershipRepository.findById(membershipId);
            Membership membership = membershipMapper.toDomain(optMembershipEntity.get());
            membership.renewMembership(request.membershipType(), request.startDate(), request.price());
            return membershipService.updateMembership(membership)
                    .map(membershipResponse -> membershipMapper.toResponse(membershipResponse))
                    .map(membershipResponse -> new ResponseEntity<>(membershipResponse, HttpStatus.OK))
                    .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
        }else{
            throw new MembershipNotFoundException("Membership not found to renew with id: " + membershipId);
        }
    }

    @PutMapping("/{membershipId}")
    public ResponseEntity<MembershipResponse> updateMembership(@PathVariable Long membershipId, @RequestBody @Valid MembershipRequest request){
        if (jpaMembershipRepository.existsById(membershipId)) {
            Membership updatedMembership = membershipMapper.toDomain(membershipId, request);
            updatedMembership.setMembershipId(membershipId);
            return membershipService.updateMembership(updatedMembership)
                    .map(membership -> membershipMapper.toResponse(membership))
                    .map(membership -> new ResponseEntity<>(membership, HttpStatus.OK))
                    .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
        }else {
            throw new MembershipNotFoundException("Membership not found to update with id: " + membershipId);
        }
    }

    @DeleteMapping("/{membershipId}")
    public ResponseEntity<Void> deleteMembershipById(@PathVariable Long membershipId){
        if(membershipService.deleteMembership(membershipId)){
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        }else{
            throw new MembershipNotFoundException("Membership not found to delete with id: " + membershipId);
        }
    }


}
