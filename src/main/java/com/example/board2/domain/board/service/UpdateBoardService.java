package com.example.board2.domain.board.service;

import com.example.board2.domain.board.board.domain.Board;
import com.example.board2.domain.board.board.repository.BoardRepository;
import com.example.board2.domain.board.presentation.dto.request.UpdateBoardRequest;
import com.example.board2.global.error.exception.BoardException;
import com.example.board2.global.error.exception.ErrorCode;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UpdateBoardService {
    private final BoardRepository boardRepository;

    @Transactional
    public void updateBoard(Long id, UpdateBoardRequest request) {
        Board board = boardRepository.findById(id)
                .orElseThrow(() -> new BoardException(ErrorCode.BOARD_NOT_FOUND));

        board.updateBoard(request.getTitle(), request.getContent(),request.getWriter());
    }
}
