package com.springbasic4.service;

import com.springbasic4.dto.MemberRequestDto;
import com.springbasic4.dto.MemberResponseDto;
import com.springbasic4.entity.Member;
import com.springbasic4.repository.MemberRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class MemberService {

    private final MemberRepository memberRepository;

    // crud 의 c
    @Transactional
    public MemberResponseDto createMember(MemberRequestDto memberRequestDto) {
        Member member = new Member(memberRequestDto.getName());
        Member savedMember = memberRepository.save(member);

        // 저장된 멤버의 id와 이름을 응답 dto로 변환
        return new MemberResponseDto(
                savedMember.getId(),
                savedMember.getName()
        );
    }

    // crud 의 r - 단건 조회
    @Transactional(readOnly = true)
    public MemberResponseDto getMember(Long id) {
        Member member = memberRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Member with id: " + id + " does not exist")
        );

        return new MemberResponseDto(
                member.getId(),
                member.getName()
        );
    }

    // crud 의 r - 전체 조회
    @Transactional(readOnly = true)
    public List<MemberResponseDto> getMembers() {
        List<Member> members = memberRepository.findAll();

        List<MemberResponseDto> memberResponseDtos = new ArrayList<>();

        for (Member member : members) {
            MemberResponseDto memberResponseDto = new MemberResponseDto(
                    member.getId(),
                    member.getName()
            );
            memberResponseDtos.addAll(memberResponseDtos);
        }
        return memberResponseDtos;
    }

    // crud 의 u
    @Transactional
    public MemberResponseDto updateMember(Long id, MemberRequestDto memberRequestDto) {
        Member member = memberRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Member with id: " + id + " does not exist")
        );
        member.updateName(memberRequestDto.getName());

        return new MemberResponseDto(member.getId(), member.getName());
    }

    @Transactional
    public void deleteMember(Long id) {
        memberRepository.findById(id).orElseThrow(
                () -> new IllegalArgumentException("Member with id: " + id + " does not exist")
        );
        memberRepository.deleteById(id);
    }
}
