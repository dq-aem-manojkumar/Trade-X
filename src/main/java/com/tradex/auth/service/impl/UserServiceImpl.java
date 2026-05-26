package com.tradex.auth.service.impl;

import com.tradex.auth.dto.request.UpdateProfileRequest;
import com.tradex.auth.entity.User;

import com.tradex.auth.enums.UserStatus;
import com.tradex.auth.exception.UserNotFoundException;
import com.tradex.auth.repository.UserRepository;
import com.tradex.auth.service.ClerkClient;
import com.tradex.auth.service.UserService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * Service implementation for user lifecycle management.
 *
 * Handles user registration, authentication-based lookup,
 * profile updates, account reactivation, and soft deletion.
 *
 * Synchronizes user profile changes with Clerk and maintains
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final ClerkClient clerkClient;

    /**
     * Registers a user if not already present.
     *
     * If the user exists and is inactive, reactivates the account.
     * If the user already exists and is active, updates last login timestamp.
     *
     * @param jwt authenticated JWT containing Clerk user details
     * @return registered or existing user
     */
    @Override
    public User syncUser(Jwt jwt) {
        String clerkUserId = jwt.getSubject();

        log.info("Processing user registration/login for clerkUserId={}", clerkUserId);

        String email = jwt.getClaimAsString("email");
        String firstName = jwt.getClaimAsString("first_name");
        String lastName = jwt.getClaimAsString("last_name");
        String phone = jwt.getClaimAsString("phone_number");

        User existing = userRepository.findByClerkUserId(clerkUserId)
                .orElse(null);

        if (existing == null) {
            User user = User.builder()
                    .clerkUserId(clerkUserId)
                    .email(email)
                    .firstName(firstName)
                    .lastName(lastName)
                    .phone(phone)
                    .status(UserStatus.ACTIVE)
                    .lastLoginAt(LocalDateTime.now())
                    .build();

            return userRepository.save(user);
        }

        existing.setEmail(email);
        existing.setFirstName(firstName);
        existing.setLastName(lastName);
        existing.setPhone(phone);
        existing.setStatus(UserStatus.ACTIVE);
        existing.setLastLoginAt(LocalDateTime.now());

        return userRepository.save(existing);
    }

    /**
     * Fetches the currently authenticated user.
     *
     * @param jwt authenticated JWT token
     * @return current user
     * @throws UserNotFoundException if user does not exist
     */
    @Override
    public User getCurrentUser(Jwt jwt) {
        String clerkUserId = jwt.getSubject();

        log.debug("Fetching current user for clerkUserId={}", clerkUserId);

        return userRepository.findByClerkUserId(clerkUserId)
                .orElseThrow(() -> {
                    log.error("User not found for clerkUserId={}", clerkUserId);
                    return new UserNotFoundException("User not found");
                });
    }

    /**
     * Updates authenticated user's profile in Clerk and local database.
     *
     * @param jwt authenticated JWT token
     * @param request profile update request
     * @return updated user
     */
    @Override
    public User updateProfile(Jwt jwt, UpdateProfileRequest request) {
        User user = getCurrentUser(jwt);

        log.info("Updating profile for userId={}", user.getId());

        clerkClient.updateUser(
                user.getClerkUserId(),
                request.getFirstName(),
                request.getLastName(),
                request.getPhone()
        );

        log.debug("Clerk profile updated for clerkUserId={}", user.getClerkUserId());

        user.setFirstName(request.getFirstName());
        user.setLastName(request.getLastName());
        user.setPhone(request.getPhone());

        User updated = userRepository.save(user);

        log.info("Profile updated successfully for userId={}", updated.getId());

        return updated;
    }

    /**
     * Soft deletes authenticated user account.
     *
     * Deletes the user from Clerk, marks the local account as deleted*
     * @param jwt authenticated JWT token
     */
    @Override
    public void deleteUser(Jwt jwt) {
        User user = getCurrentUser(jwt);

        log.warn("Deleting account for userId={}", user.getId());

        clerkClient.deleteUser(user.getClerkUserId());

        log.info("Deleted user from Clerk clerkUserId={}", user.getClerkUserId());

        user.setStatus(UserStatus.DELETED);

        userRepository.save(user);

        log.info("Marked user as deleted in database userId={}", user.getId());

    }
}