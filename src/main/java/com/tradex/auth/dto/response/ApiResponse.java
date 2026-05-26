package com.tradex.auth.dto.response;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

/**
 * Standard API response wrapper.
 *
 * @param success indicates whether request was successful
 * @param message response message
 * @param data response payload
 * @param <T> response payload type
 */
public record ApiResponse<T>(
        boolean success,
        String message,
        T data
) {

    /**
     * Creates success response with custom HTTP status.
     *
     * @param status HTTP response status
     * @param message success message
     * @param data response payload
     * @return wrapped API response
     */
    public static <T> ResponseEntity<ApiResponse<T>> success(
            HttpStatus status,
            String message,
            T data
    ) {
        return ResponseEntity.status(status)
                .body(new ApiResponse<>(true, message, data));
    }

    /**
     * Creates success response with HTTP 200 status.
     *
     * @param message success message
     * @param data response payload
     * @return wrapped API response
     */
    public static <T> ResponseEntity<ApiResponse<T>> success(
            String message,
            T data
    ) {
        return success(HttpStatus.OK, message, data);
    }

    /**
     * Creates success response without payload.
     *
     * @param message success message
     * @return wrapped API response
     */
    public static ResponseEntity<ApiResponse<Void>> success(
            String message
    ) {
        return success(HttpStatus.OK, message, null);
    }
}