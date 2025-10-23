package com.example.board2.domain.board.service;

import com.example.board2.domain.board.board.domain.Board;
import com.example.board2.domain.board.board.repository.BoardRepository;
import com.example.board2.domain.board.mapper.BoardRequestMapper;
import com.example.board2.domain.board.mapper.BoardResponseMapper;
import com.example.board2.domain.board.presentation.dto.request.CreateBoardRequest;
import com.example.board2.domain.board.presentation.dto.response.CreateBoardResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;


@Service
@RequiredArgsConstructor
public class CreateBoardService {
    private final BoardRepository boardRepository;
    private final BoardRequestMapper boardRequestMapper;
    private final BoardResponseMapper boardResponseMapper;

    @Transactional
    public CreateBoardResponse createBoard(CreateBoardRequest request) {
        Board board = boardRequestMapper.toEntity(request);
        boardRepository.save(board);

        return boardResponseMapper.toCreateResponse(board);
    }

}

