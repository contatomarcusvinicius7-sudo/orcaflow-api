package br.com.orcaflow.api.dto;

import java.time.LocalDateTime;
import java.util.UUID;

public record ClientResponse(
        UUID id,
        UUID companyId,
        String name,
        String whatsapp,
        String city,
        String environment,
        String status,
        LocalDateTime lastContact,
        String observations,
        LocalDateTime createdAt
) {}
