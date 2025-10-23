package com.example.board2.domain.board.service;

import com.example.board2.domain.board.board.domain.Board;
import com.example.board2.domain.board.board.repository.BoardRepository;
import com.example.board2.domain.board.mapper.BoardResponseMapper;
import com.example.board2.domain.board.presentation.dto.response.ReadBoardResponse;
import com.example.board2.global.error.exception.BoardException;
import com.example.board2.global.error.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ReadBoardService {
    private final BoardRepository boardRepository;
    private final BoardResponseMapper boardResponseMapper;

    @Transactional(readOnly = true)
    public ReadBoardResponse readBoard(Long id) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new BoardException(ErrorCode.BOARD_NOT_FOUND));

        return boardResponseMapper.toReadResponse(board);
    }
}
