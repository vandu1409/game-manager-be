package com.vandu.gameManager.exception;

import com.vandu.gameManager.dto.response.ApiError;
import com.vandu.gameManager.dto.response.ApiResponse;
import com.vandu.gameManager.exception.common.ApplicationException;
import com.vandu.gameManager.exception.common.ErrorCode;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.ConstraintViolationException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.time.LocalDateTime;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@ControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ApplicationException.class)
    public ResponseEntity<ApiResponse<Void>> handleAppException(ApplicationException ex, HttpServletRequest req) {
        ApiError error = ApiError.builder()
                .status(ex.getErrorCode().getStatus())
                .error(ex.getErrorCode().name())
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(ex.getErrorCode().getStatus())
                .body(ApiResponse.fail(error));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<ApiResponse<Void>> handleMethodArgumentNotValid(
            MethodArgumentNotValidException ex,
            HttpServletRequest request) {

        String message = Stream.concat(
                ex.getBindingResult().getFieldErrors().stream()
                        .map(f -> f.getField() + " : " + f.getDefaultMessage()),
                ex.getBindingResult().getGlobalErrors().stream()
                        .map(g -> g.getObjectName() + ": " + g.getDefaultMessage())
        ).collect(Collectors.joining("; "));

        ApiError error = ApiError.builder()
                .status(ErrorCode.VALIDATION_ERROR.getStatus())
                .error(ErrorCode.VALIDATION_ERROR.name())
                .message(message)
                .path(request.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.badRequest().body(ApiResponse.fail(error));
    }


    @ExceptionHandler(ConstraintViolationException.class)
    protected ResponseEntity<Object> handleConstraintViolation(ConstraintViolationException ex, HttpServletRequest req) {
        String message = ex.getConstraintViolations().stream()
                .map(v -> v.getPropertyPath() + " : " + v.getMessage())
                .collect(Collectors.joining("; "));

        ApiError error = ApiError.builder()
                .status(ErrorCode.VALIDATION_ERROR.getStatus())
                .error(ErrorCode.VALIDATION_ERROR.name())
                .message(message)
                .path(req.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();

        return ResponseEntity.badRequest().body(ApiResponse.fail(error));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<Void>> handleAll(Exception ex, HttpServletRequest req) {
        ApiError error = ApiError.builder()
                .status(ErrorCode.INTERNAL_ERROR.getStatus())
                .error(ErrorCode.INTERNAL_ERROR.name())
                .message(ex.getMessage())
                .path(req.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.status(500).body(ApiResponse.fail(error));
    }

    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ApiResponse<Void>> handleInvalidJson(HttpMessageNotReadableException ex, HttpServletRequest req) {
        String message = "Invalid input format";
        ApiError error = ApiError.builder()
                .status(HttpStatus.BAD_REQUEST.value())
                .error(HttpStatus.BAD_REQUEST.name())
                .message(message)
                .path(req.getRequestURI())
                .timestamp(LocalDateTime.now())
                .build();
        return ResponseEntity.badRequest().body(ApiResponse.fail(error));
    }


}