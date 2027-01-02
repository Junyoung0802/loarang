package com.kh.loarang.auth.model.service;

import java.util.Map;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.stereotype.Service;

import com.kh.loarang.auth.model.dto.LoginRequestDto;
import com.kh.loarang.auth.model.dto.LoginResponseDto;
import com.kh.loarang.auth.model.vo.CustomUserDetails;
import com.kh.loarang.exception.CustomAuthenticationException;
import com.kh.loarang.token.model.service.TokenService;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class AuthService {
	
	private final AuthenticationManager authenticationManager;
	private final TokenService tokenService;

	public LoginResponseDto login(LoginRequestDto lrd) {
		
		Authentication auth = null;
		
		try {
			auth = authenticationManager.authenticate(
				new UsernamePasswordAuthenticationToken(lrd.getMemberId(), lrd.getMemberPwd()));
		} catch(AuthenticationException e) {
			throw new CustomAuthenticationException("아이디 또는 비밀번호가 일치하지 않습니다.");
		}
		CustomUserDetails user = (CustomUserDetails)auth.getPrincipal();
		log.info("로그인에 성공한 회원의 아이디 : {} , 이름 : {}", user.getUsername(), user.getMemberNickname());
		
		Map<String, String> tokens = tokenService.getTokens(user);
		
		return LoginResponseDto.builder()
							   .memberNo(user.getMemberNo())
							   .memberId(user.getUsername())
							   .memberNickname(user.getMemberNickname())
							   .accessToken(tokens.get("accessToken"))
							   .refreshToken(tokens.get("refreshToken"))
							   .build();
		
		
	}
	
	
	
}
