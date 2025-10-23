package com.example.board2.domain.board.mapper;

import com.example.board2.domain.board.board.domain.Board;
import com.example.board2.domain.board.presentation.dto.request.CreateBoardRequest;
import org.springframework.stereotype.Component;

@Component
public class BoardRequestMapper {
    // request dto -> entity
    public Board toEntity(CreateBoardRequest request) {
        return Board.builder()
                .title(request.title())
                .content(request.content())
                .writer(request.writer())
                .build();
    }
}
