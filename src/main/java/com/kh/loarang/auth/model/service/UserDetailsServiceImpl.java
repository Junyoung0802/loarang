package com.kh.loarang.auth.model.service;

import java.util.List;

import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.kh.loarang.auth.model.dao.AuthMapper;
import com.kh.loarang.auth.model.vo.CustomUserDetails;
import com.kh.loarang.member.model.vo.Member;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class UserDetailsServiceImpl implements UserDetailsService {
	
	private final AuthMapper authMapper;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		
		Member user = authMapper.loadUser(username)
					.orElseThrow(() -> new UsernameNotFoundException("존재하지 않는 회원입니다."));
		
		/*
		if(user == null) {
			throw new UsernameNotFoundException("유저 이름을 찾지못하였습니다.");
		}
		*/
		String role = "ROLE_USER";
		GrantedAuthority authority = new SimpleGrantedAuthority(role);
		
		return CustomUserDetails.builder()
								.memberNo(user.getMemberNo())
								.username(user.getMemberId())
								.password(user.getMemberPwd())
								.memberNickname(user.getMemberNickname())
								.createDate(user.getCreateDate())
								.authorities(List.of(authority))
								.build();
	}

}
