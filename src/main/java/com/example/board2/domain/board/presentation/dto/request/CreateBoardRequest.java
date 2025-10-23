package com.example.board2.domain.board.presentation.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CreateBoardRequest(
        @NotBlank(message = "title은 Null이 불가합니다.")
        @Size(max = 100, message = "title은 최대 100자 입니다.")
        String title,

        @NotBlank(message = "content은 Null이 불가합니다.")
        @Size(max = 500, message = "content는 최대 500자 입니다.")
        String content,

        @NotBlank(message = "writer은 Null이 불가합니다.")
        @Size(max = 10, message = "writer은 최대 10자 입니다.")
        String writer
){

}
