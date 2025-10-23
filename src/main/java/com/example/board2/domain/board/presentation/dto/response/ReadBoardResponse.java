package com.example.board2.domain.board.presentation.dto.response;

import jakarta.persistence.Column;

import java.time.LocalDateTime;

public record ReadBoardResponse (
        String title,

        String content,

        String writer,

        LocalDateTime createdAt,

        LocalDateTime updatedAt
){

}
