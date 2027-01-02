package com.kh.loarang.auth.model.dto;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class LoginResponseDto {
	private Long memberNo;
	private String memberId;
	private String memberNickname;
	private String accessToken;
	private String refreshToken;

}
