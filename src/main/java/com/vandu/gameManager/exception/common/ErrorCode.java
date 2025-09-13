package com.vandu.gameManager.exception.common;

import lombok.Getter;
import lombok.RequiredArgsConstructor;

@Getter
@RequiredArgsConstructor
public enum ErrorCode {
    GAME_NOT_FOUND(404, "Game not found"),
    DUPLICATE_GAME_ID(400, "Game ID already exists"),
    VALIDATION_ERROR(400, "Validation failed"),
    DEFAULT_LANGUAGE_MISSING(400, "defaultLanguage must exist in names"),
    INTERNAL_ERROR(500, "Internal server error");

    private final int status;
    private final String message;
}