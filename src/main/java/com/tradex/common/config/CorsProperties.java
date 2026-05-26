package com.tradex.common.config;

import org.springframework.boot.context.properties.ConfigurationProperties;

import java.util.List;

@ConfigurationProperties(prefix = "tradex.cors")
public record CorsProperties(
        List<String> allowedOrigins
) {
}