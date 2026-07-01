package br.com.orcaflow.api.security;

import br.com.orcaflow.api.enums.UserRole;
import java.util.UUID;

public record AuthenticatedUser(
        UUID id,
        UUID companyId,
        String name,
        String email,
        UserRole role
) {}
