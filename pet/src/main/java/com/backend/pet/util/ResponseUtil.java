package com.backend.pet.util;

import com.backend.pet.dto.ApiResponseDTO;
import com.backend.pet.dto.ErrorDTO;

public class ResponseUtil {

    public static <T> ApiResponseDTO<T> success(T data) {
        return new ApiResponseDTO<>(true, data, null);
    }

    public static <T> ApiResponseDTO<T> success() {
        return new ApiResponseDTO<>(true, null, null);
    }

    public static <T> ApiResponseDTO<T> error(String message, String code, String details) {
        ErrorDTO error = new ErrorDTO(message, code, details);
        return new ApiResponseDTO<>(false, null, error);
    }

    public static <T> ApiResponseDTO<T> error(String message, String code) {
        return error(message, code, null);
    }

    public static <T> ApiResponseDTO<T> error(String message) {
        return error(message, "ERROR", null);
    }
}
