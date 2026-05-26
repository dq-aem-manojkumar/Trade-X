package com.tradex.auth.enums;

import lombok.Getter;

@Getter
public enum ClerkWebhookEventType {

    USER_CREATED("user.created"),
    USER_UPDATED("user.updated"),
    USER_DELETED("user.deleted");

    private final String value;

    ClerkWebhookEventType(String value) {
        this.value = value;
    }

    public static ClerkWebhookEventType fromValue(String value) {
        for (ClerkWebhookEventType type : values()) {
            if (type.value.equals(value)) {
                return type;
            }
        }
        throw new IllegalArgumentException("Unknown webhook event: " + value);
    }
}