package com.tradex.auth.service.impl;

import com.tradex.auth.dto.request.UpdateProfileRequest;
import com.tradex.auth.exception.ClerkIntegrationException;
import com.tradex.auth.service.ClerkClient;
import com.tradex.common.config.ClerkProperties;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;

/**
 * Implementation of Clerk client for external identity management operations.
 *
 * Handles communication with Clerk APIs for user profile updates
 * and account deletion.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class ClerkClientImpl implements ClerkClient {

    private final ClerkProperties clerkProperties;

    /**
     * Creates configured WebClient instance for Clerk API communication.
     *
     * @return configured WebClient
     */
    private WebClient webClient() {
        log.debug("Creating WebClient for Clerk API communication");

        return WebClient.builder()
                .baseUrl(clerkProperties.getApiUrl())
                .defaultHeader(
                        HttpHeaders.AUTHORIZATION,
                        "Bearer " + clerkProperties.getSecretKey()
                )
                .defaultHeader(
                        HttpHeaders.CONTENT_TYPE,
                        "application/json"
                )
                .build();
    }

    /**
     * Deletes a user from Clerk identity provider.
     *
     * @param clerkUserId Clerk user identifier
     */
    @Override
    public void deleteUser(String clerkUserId) {
        log.info("Deleting Clerk user clerkUserId={}", clerkUserId);

        webClient()
                .delete()
                .uri("/users/{id}", clerkUserId)
                .retrieve()
                .onStatus(
                        HttpStatusCode::isError,
                        response -> response.bodyToMono(String.class)
                                .map(error -> {
                                    log.error(
                                            "Failed to delete Clerk user clerkUserId={}, error={}",
                                            clerkUserId,
                                            error
                                    );
                                    return new ClerkIntegrationException(
                                            "Clerk delete failed: " + error
                                    );
                                })
                )
                .toBodilessEntity()
                .timeout(Duration.ofSeconds(10))
                .block();

        log.info("Clerk user deleted successfully clerkUserId={}", clerkUserId);
    }

    /**
     * Updates user profile in Clerk identity provider.
     *
     * @param clerkUserId Clerk user identifier
     * @param firstName updated first name
     * @param lastName updated last name
     * @param phone updated phone number
     */
    @Override
    public void updateUser(
            String clerkUserId,
            String firstName,
            String lastName,
            String phone
    ) {
        log.info("Updating Clerk user clerkUserId={}", clerkUserId);

        UpdateProfileRequest request = new UpdateProfileRequest();
        request.setFirstName(firstName);
        request.setLastName(lastName);
        request.setPhone(phone);

        webClient()
                .patch()
                .uri("/users/{id}", clerkUserId)
                .bodyValue(request)
                .retrieve()
                .onStatus(
                        HttpStatusCode::isError,
                        response -> response.bodyToMono(String.class)
                                .map(error -> {
                                    log.error(
                                            "Failed to update Clerk user clerkUserId={}, error={}",
                                            clerkUserId,
                                            error
                                    );
                                    return new ClerkIntegrationException(
                                            "Clerk update failed: " + error
                                    );
                                })
                )
                .toBodilessEntity()
                .timeout(Duration.ofSeconds(10))
                .block();

        log.info("Clerk user updated successfully clerkUserId={}", clerkUserId);
    }
}