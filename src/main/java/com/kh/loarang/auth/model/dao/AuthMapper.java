package com.kh.loarang.auth.model.dao;

import java.util.Optional;

import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import com.kh.loarang.member.model.vo.Member;

@Mapper
public interface AuthMapper {

	@Select("""
				SELECT
				       MEMBER_NO
				     , MEMBER_ID
				     , MEMBER_PWD
				     , MEMBER_NICKNAME
				     , CREATE_DATE
				  FROM
				       LOAR_MEMBER
				 WHERE
				       MEMBER_ID = #{username}
			""")
	Optional<Member> loadUser(String username);
}
