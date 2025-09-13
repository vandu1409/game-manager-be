package com.vandu.gameManager.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LocalizedNameRequest {
    @NotBlank
    private String language;

    @NotBlank
    private String value;
}