package com.vandu.gameManager.dto.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class LocalizedNameResponse {
    private String language;
    private String value;
}
