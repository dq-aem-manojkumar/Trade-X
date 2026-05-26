package com.tradex.auth.controller;

import com.tradex.auth.dto.request.UpdateProfileRequest;
import com.tradex.auth.dto.response.ApiResponse;
import com.tradex.auth.dto.response.UserResponse;
import com.tradex.auth.service.UserService;
import com.tradex.common.api.ApiPaths;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;

/**
 * REST controller for authenticated user operations.
 *
 * Handles user registration, profile retrieval,
 * profile updates, and account deletion.
 */
@RestController
@RequestMapping(ApiPaths.USERS)
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * Registers authenticated user locally or reactivates existing account.
     *
     * @param jwt authenticated JWT token
     * @return registered user response
     */
    @PostMapping(ApiPaths.SYNC)
    public ResponseEntity<ApiResponse<UserResponse>> registerUser(
            @AuthenticationPrincipal Jwt jwt
    ) {
        UserResponse response = UserResponse.from(
                userService.syncUser(jwt)
        );

        return ApiResponse.success(
                HttpStatus.CREATED,
                "User registered successfully",
                response
        );
    }

    /**
     * Retrieves currently authenticated user details.
     *
     * @param jwt authenticated JWT token
     * @return current user details
     */
    @GetMapping(ApiPaths.ME)
    public ResponseEntity<ApiResponse<UserResponse>> getCurrentUser(
            @AuthenticationPrincipal Jwt jwt
    ) {
        UserResponse response = UserResponse.from(
                userService.getCurrentUser(jwt)
        );

        return ApiResponse.success(
                "User fetched successfully",
                response
        );
    }

    /**
     * Updates authenticated user profile.
     *
     * @param jwt authenticated JWT token
     * @param request profile update request
     * @return updated user details
     */
    @PutMapping(ApiPaths.ME)
    public ResponseEntity<ApiResponse<UserResponse>> updateProfile(
            @AuthenticationPrincipal Jwt jwt,
            @Valid @RequestBody UpdateProfileRequest request
    ) {
        UserResponse response = UserResponse.from(
                userService.updateProfile(jwt, request)
        );

        return ApiResponse.success(
                "Profile updated successfully",
                response
        );
    }

    /**
     * Deletes authenticated user account.
     *
     * @param jwt authenticated JWT token
     * @return success response
     */
    @DeleteMapping(ApiPaths.ME)
    public ResponseEntity<ApiResponse<Void>> deleteMyAccount(
            @AuthenticationPrincipal Jwt jwt
    ) {
        userService.deleteUser(jwt);

        return ApiResponse.success(
                "Account deleted successfully"
        );
    }
}