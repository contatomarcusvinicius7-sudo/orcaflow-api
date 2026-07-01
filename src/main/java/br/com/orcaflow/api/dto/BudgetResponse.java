package br.com.orcaflow.api.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record BudgetResponse(
        UUID id,
        UUID companyId,
        UUID clientId,
        String clientName,
        String clientWhatsapp,
        String clientCity,
        String environment,
        BigDecimal value,
        LocalDateTime estimatedDeadline,
        LocalDateTime nextReturn,
        String description,
        String observations,
        String status,
        LocalDateTime createdAt
) {}
