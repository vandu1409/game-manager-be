package com.vandu.gameManager.service.impl;

import com.vandu.gameManager.dto.request.GameRequest;
import com.vandu.gameManager.dto.response.GameResponse;
import com.vandu.gameManager.enums.Category;
import com.vandu.gameManager.exception.ResourceNotFoundException;
import com.vandu.gameManager.exception.common.ErrorCode;
import com.vandu.gameManager.mapper.GameMapper;
import com.vandu.gameManager.model.Game;
import com.vandu.gameManager.model.LocalizedName;
import com.vandu.gameManager.repository.GameRepository;
import com.vandu.gameManager.service.GameService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class GameServiceImpl implements GameService {

    private final GameRepository repository;
    private final GameMapper mapper;

    @Override
    public GameResponse create(GameRequest request) {
        Game game = mapper.toEntity(request);
        Game saved = repository.save(game);
        return mapper.toResponse(saved);
    }

    @Override
    public GameResponse update(String id, GameRequest request) {
        Game existing = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorCode.GAME_NOT_FOUND.toString()));

        existing.setCategory(request.getCategory());
        existing.setDefaultLanguage(request.getDefaultLanguage());
        existing.setName(
                request.getName().stream()
                        .map(n -> new LocalizedName(n.getLanguage(), n.getValue()))
                        .collect(Collectors.toList())
        );

        Game saved = repository.save(existing);
        return mapper.toResponse(saved);
    }


    @Override
    public GameResponse findById(String id) {
        Game game = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(ErrorCode.GAME_NOT_FOUND.toString()));
        return mapper.toResponse(game);
    }

    @Override
    public Page<GameResponse> findAll(Category category, String keyword, Pageable pageable) {
        Pageable sortedPageable = PageRequest.of(
                pageable.getPageNumber(),
                pageable.getPageSize(),
                Sort.by(Sort.Direction.DESC, "updatedAt")
        );

        Page<Game> page;
        if (category != null && keyword != null && !keyword.isBlank()) {
            page = repository.searchByCategoryAndKeyword(category, keyword, sortedPageable);
        } else if (keyword != null && !keyword.isBlank()) {
            page = repository.searchByKeyword(keyword, sortedPageable);
        } else if (category != null) {
            page = repository.findByCategory(category, sortedPageable);
        } else {
            page = repository.findAll(sortedPageable);
        }

        return page.map(mapper::toResponse);
    }

    @Override
    public void deleteByIds(List<String> ids) {
        repository.deleteAllById(ids);
    }


}