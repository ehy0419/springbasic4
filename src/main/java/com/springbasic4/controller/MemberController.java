package com.springbasic4.controller;

import com.springbasic4.dto.MemberRequestDto;
import com.springbasic4.dto.MemberResponseDto;
import com.springbasic4.service.MemberService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class MemberController {

    private final MemberService memberService;

    @GetMapping("/")
    public String home() {
        return "Spring Boot가 정상적으로 작동 중입니다!";
    }

    @PostMapping("/members")
    public MemberResponseDto createMember(
            @RequestBody MemberRequestDto memberRequestDto
    ) {
        return memberService.createMember(memberRequestDto);
    }

    @GetMapping("/members")
    public List<MemberResponseDto> getMembers() {
        return memberService.getMembers();
    }

    @GetMapping("/members/{memberId}")
    public MemberResponseDto getMember(
            @PathVariable Long memberId
    ) {
        return memberService.getMember(memberId);
    }

    @PutMapping("/members/{memberId}")
    public MemberResponseDto updateMember(
            @RequestBody MemberRequestDto memberRequestDto,
            @PathVariable Long memberId
    ) {
        return memberService.updateMember(memberId, memberRequestDto);
    }

    @DeleteMapping("/members/{memberId}")
    public void deleteMember(
            @PathVariable Long memberId
    ) {
        memberService.deleteMember(memberId);
    }
}
