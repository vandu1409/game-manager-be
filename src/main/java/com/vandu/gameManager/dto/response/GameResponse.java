package com.vandu.gameManager.dto.response;

import com.vandu.gameManager.enums.Category;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
public class GameResponse {
    private Long id;
    private Category category;
    private List<LocalizedNameResponse> name;
    private String defaultLanguage;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

}
