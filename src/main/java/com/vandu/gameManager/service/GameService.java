package com.vandu.gameManager.service;

import com.vandu.gameManager.dto.request.GameRequest;
import com.vandu.gameManager.dto.response.GameResponse;
import com.vandu.gameManager.enums.Category;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface GameService {
    GameResponse create(GameRequest request);
    GameResponse update(String id, GameRequest request);
    GameResponse findById(String id);
    Page<GameResponse> findAll(Category category, String keyword, Pageable pageable);
    void deleteByIds(List<String> ids);
}
