package com.tradex.auth.dto.response;

import com.tradex.auth.enums.AuditAction;
import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class AuditResponse {

    private Long id;
    private AuditAction action;
    private String resource;
    private String resourceId;
    private String metadata;
    private LocalDateTime createdAt;
}