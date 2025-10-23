package com.example.board2.domain.board.presentation;

import com.example.board2.domain.board.presentation.dto.request.CreateBoardRequest;
import com.example.board2.domain.board.presentation.dto.request.UpdateBoardRequest;
import com.example.board2.domain.board.presentation.dto.response.CreateBoardResponse;
import com.example.board2.domain.board.presentation.dto.response.ReadBoardResponse;
import com.example.board2.domain.board.service.CreateBoardService;
import com.example.board2.domain.board.service.DeleteBoardService;
import com.example.board2.domain.board.service.ReadBoardService;
import com.example.board2.domain.board.service.UpdateBoardService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/boards")
public class BoardController {
    private final CreateBoardService createBoardService;
    private final DeleteBoardService deleteBoardService;
    private final ReadBoardService readBoardService;
    private final UpdateBoardService updateBoardService;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreateBoardResponse createBoard(@RequestBody @Valid CreateBoardRequest createBoardRequest) {
        return createBoardService.createBoard(createBoardRequest);
    }

    @PutMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public void updateBoard(@RequestBody @Valid UpdateBoardRequest updateBoardRequest,@PathVariable Long id) {
        updateBoardService.updateBoard(id, updateBoardRequest);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteBoard(@PathVariable Long id) {
        deleteBoardService.deletBoard(id);
    }

    @GetMapping("/{id}")
    @ResponseStatus(HttpStatus.OK)
    public ReadBoardResponse readBoard(@PathVariable Long id) {
        return readBoardService.readBoard(id);
    }
}