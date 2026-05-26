package com.tradex.auth.service;

import com.tradex.auth.dto.request.UpdateProfileRequest;
import com.tradex.auth.entity.User;
import org.springframework.security.oauth2.jwt.Jwt;

/**
 * Service contract for user management operations.
 *
 * Defines user lifecycle actions such as registration,
 * authenticated user retrieval, profile updates,
 * and account deletion.
 */
public interface UserService {

    /**
     * Registers a new user based on authenticated JWT details.
     *
     * If the user already exists, updates login-related details
     * or reactivates the account when required.
     *
     * @param jwt authenticated JWT containing user identity information
     * @return registered or existing user
     */
    User syncUser(Jwt jwt);

    /**
     * Retrieves the currently authenticated user.
     *
     * @param jwt authenticated JWT token
     * @return current authenticated user
     */
    User getCurrentUser(Jwt jwt);

    /**
     * Updates the authenticated user's profile information.
     *
     * Synchronizes profile changes with external identity provider
     * and updates local user data.
     *
     * @param jwt authenticated JWT token
     * @param request profile update request
     * @return updated user
     */
    User updateProfile(Jwt jwt, UpdateProfileRequest request);

    /**
     * Deletes the authenticated user's account.
     *
     * Performs external identity provider cleanup and marks
     * the local user account as deleted.
     *
     * @param jwt authenticated JWT token
     */
    void deleteUser(Jwt jwt);
}