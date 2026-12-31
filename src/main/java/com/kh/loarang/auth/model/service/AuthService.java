package com.kh.loarang.auth.model.service;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.kh.loarang.auth.model.dto.LoginRequestDto;
import com.kh.loarang.auth.model.vo.CustomUserDetails;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {
	
	private final AuthenticationManager authenticationManager;

	public void login(LoginRequestDto lrd) {
		
		Authentication auth =
		authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(lrd.getMemberId(), lrd.getMemberPwd()));
		
		CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();
		log.info("로그인에 성공한 회원의 아이디 : {} , 이름 : {}", user.getUsername(), user.getMemberNickname());
		
	}
	
	
	
}
