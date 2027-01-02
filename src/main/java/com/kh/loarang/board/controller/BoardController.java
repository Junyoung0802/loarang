package com.kh.loarang.board.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.kh.loarang.auth.model.vo.CustomUserDetails;
import com.kh.loarang.board.model.dto.BoardRequestDto;
import com.kh.loarang.board.model.service.BoardService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestController
@RequestMapping("/api/boards")
@RequiredArgsConstructor
public class BoardController {

	private final BoardService boardService;
	
	@PostMapping
	public ResponseEntity<Void> insertBoard(@Valid BoardRequestDto brd,
											@AuthenticationPrincipal CustomUserDetails user,
											@RequestParam(name="file", required=false) MultipartFile file) {
		log.info("게시글 정보 : {}, 파일정보 : {}, 사용자아이디 : {}", brd, 
				file != null ? file.getOriginalFilename() : "첨부파일없음", user.getUsername());
		boardService.save(brd, file, user);
		
		return ResponseEntity.status(HttpStatus.CREATED).build();
	}
}
