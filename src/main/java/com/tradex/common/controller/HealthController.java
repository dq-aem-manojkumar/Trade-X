package com.tradex.common.controller;

import com.tradex.auth.dto.response.ApiResponse;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Health check controller for application status verification.
 */
@RestController
public class HealthController {

    /**
     * Returns application health status.
     *
     * @return health response
     */
    @GetMapping("/health")
    public ApiResponse<String> health() {
        return new ApiResponse<>(
                true,
                "Application is running",
                "UP"
        );
    }
}