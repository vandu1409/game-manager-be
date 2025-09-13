package com.vandu.gameManager.mapper;

import com.vandu.gameManager.dto.request.GameRequest;
import com.vandu.gameManager.dto.response.GameResponse;
import com.vandu.gameManager.dto.response.LocalizedNameResponse;
import com.vandu.gameManager.model.Game;
import com.vandu.gameManager.model.LocalizedName;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class GameMapper {
    public Game toEntity(GameRequest req) {
        Game g = new Game();
        g.setId(req.getId());
        g.setCategory(req.getCategory());
        g.setDefaultLanguage(req.getDefaultLanguage());
        List<LocalizedName> names = req.getName().stream()
                .map(n -> new LocalizedName(n.getLanguage(), n.getValue()))
                .collect(Collectors.toList());
        g.setName(names);
        return g;
    }


    public GameResponse toResponse(Game g) {
        List<LocalizedNameResponse> names = g.getName().stream()
                .map(n -> new LocalizedNameResponse(n.getLanguage(), n.getValue()))
                .collect(Collectors.toList());
        return GameResponse.builder()
                .id(g.getId())
                .category(g.getCategory())
                .defaultLanguage(g.getDefaultLanguage())
                .name(names)
                .createdAt(g.getCreatedAt())
                .updatedAt(g.getUpdatedAt())
                .build();
    }
}
