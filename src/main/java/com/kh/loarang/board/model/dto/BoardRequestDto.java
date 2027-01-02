package com.kh.loarang.board.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@ToString
public class BoardRequestDto {
	@Size(min=2, max=50, message="게시글 제목은 2글자 이상 50글자 이하만 작성할 수 있습니다.")
	@NotBlank(message="제목은 필수 입력사항입니다.")
	private String boardTitle;
	@Size(min=1, max=2000, message="게시글 내용은 1글자 이상 2000글자 이하만 작성할 수 있습니다.")
	@NotBlank(message="내용을 입력해주세요.")
	private String boardContent;

}
