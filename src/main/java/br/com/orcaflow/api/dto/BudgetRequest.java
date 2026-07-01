package br.com.orcaflow.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

public record BudgetRequest(
        @NotNull UUID clientId,
        @NotBlank String environment,
        @NotNull @PositiveOrZero BigDecimal value,
        @NotNull LocalDateTime estimatedDeadline,
        @NotNull LocalDateTime nextReturn,
        @NotBlank String description,
        String observations,
        String status
) {}
