package com.vandu.gameManager.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ApiResponse<T> {
    private boolean success;
    private T data;
    private Object error;


    public static <T> ApiResponse<T> ok(T data) {
        return new ApiResponse<>(true, data, null);
    }


    public static <T> ApiResponse<T> fail(Object error) {
        return new ApiResponse<>(false, null, error);
    }
}