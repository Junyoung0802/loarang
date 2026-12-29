package com.kh.loarang.member.model.dao;

import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.kh.loarang.member.model.vo.Member;

@Mapper
public interface MemberMapper {

	@Insert("INSERT INTO LOAR_MEMBER(MEMBER_ID, MEMBER_PWD, MEMBER_NICKNAME) VALUES(#{memberId}, #{memberPwd}, #{memberNickname})")
	int insertMember(Member member);
	
	@Select("SELECT COUNT(*) FROM LOAR_MEMBER WHERE MEMBER_ID = #{memberId} AND STATUS = 'N'")
	int countByMemberId(String memberId);
}
