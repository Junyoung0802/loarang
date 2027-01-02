package com.kh.loarang.board.model.service;

import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import com.kh.loarang.auth.model.vo.CustomUserDetails;
import com.kh.loarang.board.model.dao.BoardMapper;
import com.kh.loarang.board.model.dto.BoardRequestDto;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Service
@RequiredArgsConstructor
public class BoardService {
	
	private final BoardMapper boardMapper;

	public void save(@Valid BoardRequestDto brd, MultipartFile file, CustomUserDetails user) {
		
	}

}
