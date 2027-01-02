package com.kh.loarang.exception;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.kh.loarang.exception.model.dto.ErrorResponse;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice
public class GlobelExceptionHandler {
	
	@ExceptionHandler(CustomAuthenticationException.class)
	public ResponseEntity<ErrorResponse> handleAuthenticationError(CustomAuthenticationException e) {
		return ResponseEntity.status(401).body(new ErrorResponse(401, e.getMessage(), null));
	}

	@ExceptionHandler(DuplicateIdException.class)
	public ResponseEntity<ErrorResponse> handleDuplicateId(DuplicateIdException e) {
		return ResponseEntity.badRequest().body(new ErrorResponse(400, e.getMessage(), null));
	}
	
	@ExceptionHandler(FailInsertMemberException.class)
	public ResponseEntity<ErrorResponse> handleFailInsertMember(FailInsertMemberException e) {
		return ResponseEntity.badRequest().body(new ErrorResponse(400, e.getMessage(), null));
	}
}
