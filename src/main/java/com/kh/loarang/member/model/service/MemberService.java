package com.kh.loarang.member.model.service;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.kh.loarang.exception.DuplicateIdException;
import com.kh.loarang.member.model.dao.MemberMapper;
import com.kh.loarang.member.model.dto.MemberDto;
import com.kh.loarang.member.model.vo.Member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class MemberService {

	private final MemberMapper memberMapper;
	private final PasswordEncoder passwordEncoder;
	
	public void insertMember(MemberDto member) {
		
		int count = memberMapper.countByMemberId(member.getMemberId());
		
		if(count > 0) {
			throw new DuplicateIdException("이미 존재하는 아이디입니다.");
		}
		
		Member m = Member.create
		
	}
	
	
}
