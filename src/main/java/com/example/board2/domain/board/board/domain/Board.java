package com.example.board2.domain.board.board.domain;

import com.example.board2.global.entity.BaseEntity;
import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "board2")
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Board extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 100, nullable = false)
    private String title;

    @Column(length = 500, nullable = false)
    private String content;

    @Column(length = 10, nullable = false)
    private String writer;

    @Builder
    public Board(String title, String content, String writer) {
        this.title = title;
        this.content = content;
        this.writer = writer;
    }

    public void updateBoard(String title, String content,String writer) {
        if(!this.writer.equals(writer)) {
            throw new IllegalStateException("아이디를 아는 작성자만 수정할 수 있습니다.");
        }
        this.title = title;
        this.content = content;
    }
}
