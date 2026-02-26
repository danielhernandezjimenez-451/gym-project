package com.dani.memberservice.infrastructure.controllers;

import com.dani.memberservice.application.services.MemberService;
import com.dani.memberservice.domain.models.Member;
import com.dani.memberservice.domain.models.MembershipInfo;
import com.dani.memberservice.infrastructure.controllers.dto.MemberMembershipRequest;
import com.dani.memberservice.infrastructure.controllers.exceptions.MembersNotFoundException;
import com.dani.memberservice.infrastructure.entities.MemberMapper;
import com.dani.memberservice.infrastructure.controllers.dto.MemberRequest;
import com.dani.memberservice.infrastructure.controllers.dto.MemberResponse;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RequiredArgsConstructor
@RestController
@RequestMapping("/api/v1/members")
public class MemberController {

    private final MemberService memberService;
    private final MemberMapper mapper;

    @GetMapping
    public ResponseEntity<List<MemberResponse>> getAllMembers(){
        List<Member> members = memberService.getAllMembers();
        List<MemberResponse> responses = members.stream().map(mapper::toResponse).toList();
        if (members.isEmpty()){
            throw new MembersNotFoundException("Members not found");
        }
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/{memberId}")
    public ResponseEntity<MemberResponse> getMemberById(@PathVariable Long memberId){
        return memberService.getMemberById(memberId)
                .map(mapper::toResponse)
                .map(member -> new ResponseEntity<>(member, HttpStatus.OK))
                .orElseThrow(() -> new MembersNotFoundException("Member not found with id: " + memberId));
    }

    @PostMapping
    public ResponseEntity<MemberResponse> createMember(@RequestBody @Valid MemberRequest newMemberRequest){
        Member newMember = mapper.toDomain(newMemberRequest);
        Member createdMember = memberService.createMember(newMember);
        MemberResponse memberResponse = mapper.toResponse(createdMember);
        return new ResponseEntity<>(memberResponse, HttpStatus.CREATED);
    }

    @PutMapping("/{memberId}")
    public ResponseEntity<MemberResponse> updateMember(@PathVariable Long memberId, @RequestBody @Valid MemberRequest updatedMemberRequest){
        Member updatedMember = mapper.toDomain(updatedMemberRequest);
        updatedMember.setMemberId(memberId);
        return memberService.updateMember(updatedMember)
                .map(mapper::toResponse)
                .map(member -> new ResponseEntity<>(member, HttpStatus.OK))
                .orElseThrow(() -> new MembersNotFoundException("Member not found with id: " + updatedMemberRequest.memberId()));
    }

    @DeleteMapping("/{memberId}")
    public ResponseEntity<Void> deleteMemberById(@PathVariable Long memberId){
        Optional<Member> optionalMember = memberService.getMemberById(memberId);
        if (optionalMember.isPresent()){
            Member toDelete = optionalMember.get();
            memberService.deleteMember(memberId);
            //aquí se podría agregar kafka para que no tengan que estar prendidos ambos
            //memberService.deleteMembership(toDelete.getMembershipId());
            return new ResponseEntity<>(HttpStatus.NO_CONTENT);
        } else{
            throw new MembersNotFoundException("Member not found with id: " + memberId);
        }
    }

    @GetMapping("/{memberId}/membership-info")
    public ResponseEntity<MembershipInfo> getMembershipInfo(@PathVariable Long memberId){
        Optional<Member> optionalMember = memberService.getMemberById(memberId);
        if (optionalMember.isPresent()){
            Member member = optionalMember.get();
            MembershipInfo membershipInfo = memberService.getMemembershipInfo(member.getMembershipId());
            return new ResponseEntity<>(membershipInfo, HttpStatus.OK);
        }
        throw new MembersNotFoundException("Member not found with id: " + memberId);
    }
}
