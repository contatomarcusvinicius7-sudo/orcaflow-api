package br.com.orcaflow.api.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record CompanyResponse(
        UUID id,
        String name,
        String status,
        LocalDateTime trialEndsAt,
        LocalDateTime createdAt
) {}
