package com.kh.loarang.member.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.kh.loarang.auth.model.vo.CustomUserDetails;
import com.kh.loarang.member.model.dto.MemberDto;
import com.kh.loarang.member.model.service.MemberService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/members")
@RequiredArgsConstructor
public class MemberController {
	
	private final MemberService memberService;
	
	@PostMapping
	public ResponseEntity<Void> insertMember(@Valid @RequestBody MemberDto member) {
		memberService.insertMember(member);
		return ResponseEntity.status(201).build();
	}
	
	@GetMapping("/me")
	public ResponseEntity<?> me(@AuthenticationPrincipal CustomUserDetails user) {
		log.info("user : {}", user);
		return ResponseEntity.ok(Map.of("memberNo", user.getMemberNo(),
										"memberId", user.getUsername(),
										"memberNickname", user.getMemberNickname()));
	}

}
