package com.vandu.gameManager.controller;

import com.vandu.gameManager.dto.request.GameRequest;
import com.vandu.gameManager.dto.response.ApiResponse;
import com.vandu.gameManager.dto.response.GameResponse;
import com.vandu.gameManager.enums.Category;
import com.vandu.gameManager.service.GameService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/games")
@RequiredArgsConstructor
@Validated
public class GameController {

    private final GameService service;

    @GetMapping
    public ResponseEntity<ApiResponse<Page<GameResponse>>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(required = false) Category category,
            @RequestParam(required = false) String keyword
    ) {
        Pageable pageable = PageRequest.of(page, size);
        Page<GameResponse> result = service.findAll(category, keyword, pageable);
        return ResponseEntity.ok(ApiResponse.ok(result));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<GameResponse>> get(@PathVariable String id) {
        GameResponse response = service.findById(id);
        return ResponseEntity.ok(ApiResponse.ok(response));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<GameResponse>> create(@Valid @RequestBody GameRequest request) {
        GameResponse saved = service.create(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.ok(saved));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<GameResponse>> update(
            @PathVariable String id,
            @Valid @RequestBody GameRequest request
    ) {

        GameResponse updated = service.update(id, request);
        return ResponseEntity.ok(ApiResponse.ok(updated));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable String id) {
        service.deleteByIds(List.of(id));
        return ResponseEntity.ok(ApiResponse.ok(null));
    }

    @DeleteMapping
    public ResponseEntity<ApiResponse<Void>> batchDelete(@RequestBody List<String> ids) {
        service.deleteByIds(ids);
        return ResponseEntity.ok(ApiResponse.ok(null));
    }
}

