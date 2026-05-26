package com.tradex.auth.service;

/**
 * Service contract for interacting with Clerk identity provider.
 *
 * Handles user management operations such as profile updates
 * and account deletion in the external authentication system.
 */
public interface ClerkClient {

    /**
     * Deletes a user from Clerk using the external user identifier.
     *
     * @param clerkUserId unique Clerk user identifier
     */
    void deleteUser(String clerkUserId);

    /**
     * Updates user profile information in Clerk.
     *
     * @param clerkUserId unique Clerk user identifier
     * @param firstName user's first name
     * @param lastName user's last name
     * @param phone user's phone number
     */
    void updateUser(
            String clerkUserId,
            String firstName,
            String lastName,
            String phone
    );
}