package br.com.orcaflow.api.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record FollowUpResponse(
        UUID id,
        UUID companyId,
        UUID clientId,
        UUID budgetId,
        String clientName,
        String clientWhatsapp,
        String environment,
        LocalDateTime scheduledAt,
        String status,
        LocalDateTime doneAt
) {}
