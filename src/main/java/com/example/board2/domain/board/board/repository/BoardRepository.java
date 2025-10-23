package com.example.board2.domain.board.board.repository;

import com.example.board2.domain.board.board.domain.Board;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BoardRepository extends JpaRepository<Board, Long>{

}
