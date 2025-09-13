package com.vandu.gameManager.dto.request;

import com.vandu.gameManager.enums.Category;
import com.vandu.gameManager.validation.ValidDefaultLanguage;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
@ValidDefaultLanguage
public class GameRequest {
    private Long id;

    @NotNull
    private Category category;

    @NotEmpty
    @Valid
    private List<LocalizedNameRequest> name;

    @NotBlank
    private String defaultLanguage;
}
