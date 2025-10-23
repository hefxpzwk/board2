package com.example.board2.domain.board.mapper;

import com.example.board2.domain.board.board.domain.Board;
import com.example.board2.domain.board.presentation.dto.response.CreateBoardResponse;
import com.example.board2.domain.board.presentation.dto.response.ReadBoardResponse;
import org.springframework.stereotype.Component;

@Component
public class BoardResponseMapper {

    public CreateBoardResponse toCreateResponse(Board board) {
        return new CreateBoardResponse(
                board.getId()
        );
    }
    // entity -> response dto
    public ReadBoardResponse toReadResponse(Board board) {
        return new ReadBoardResponse(
                board.getTitle(),
                board.getContent(),
                board.getWriter(),
                board.getCreatedAt(),
                board.getUpdatedAt()
        );
    }
}
