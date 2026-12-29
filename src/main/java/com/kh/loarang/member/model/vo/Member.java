package com.kh.loarang.member.model.vo;

import java.sql.Date;

import lombok.Builder;
import lombok.Value;

@Value
@Builder
public class Member {
	private Long memberNo;
	private String memberId;
	private String memberPwd;
	private String memberNickname;
	private Date createDate;
	
	public static Member create(String memberId, String memberPwd, String memberNickname) {
		return Member.builder()
					 .memberId(memberId)
					 .memberPwd(memberPwd)
					 .memberNickname(memberNickname)
					 .build();
	}
}
