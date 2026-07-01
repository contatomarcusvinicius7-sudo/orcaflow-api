package br.com.orcaflow.api.dto;

import java.util.UUID;

public record UserResponse(
        UUID id,
        UUID companyId,
        String name,
        String email,
        String role,
        boolean active
) {}
