package com.tradex.common.config;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;

@Getter
@Setter
@Configuration
@ConfigurationProperties(prefix = "tradex.security.clerk")
public class ClerkProperties {

    private String secretKey;
    private String apiUrl;
}