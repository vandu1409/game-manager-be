package com.vandu.gameManager.exception;

import com.vandu.gameManager.exception.common.ApplicationException;
import com.vandu.gameManager.exception.common.ErrorCode;

public class BadRequestException extends ApplicationException {
    public BadRequestException(ErrorCode code) {
        super(code);
    }


    public BadRequestException(ErrorCode code, String message) {
        super(code, message);
    }
}
