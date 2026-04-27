package com.library.library_management.service;

import com.library.library_management.entity.Member;
import com.library.library_management.repository.MemberRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MemberService {

    @Autowired
    private MemberRepository memberRepository;

    // Get all members
    public List<Member> getAllMembers() {
        return memberRepository.findAll();
    }

    // Add member
    public Member saveMember(Member member) {
        return memberRepository.save(member);
    }

    // Delete member
    public void deleteMember(int id) {
        memberRepository.deleteById(id);
    }
}