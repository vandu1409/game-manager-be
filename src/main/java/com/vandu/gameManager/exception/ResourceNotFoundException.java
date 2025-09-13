package com.vandu.gameManager.exception;

import com.vandu.gameManager.exception.common.ApplicationException;
import com.vandu.gameManager.exception.common.ErrorCode;

public class ResourceNotFoundException extends ApplicationException {
    public ResourceNotFoundException(String message) {
        super(ErrorCode.GAME_NOT_FOUND, message);
    }

    public ResourceNotFoundException() {
        super(ErrorCode.GAME_NOT_FOUND);
    }
}
