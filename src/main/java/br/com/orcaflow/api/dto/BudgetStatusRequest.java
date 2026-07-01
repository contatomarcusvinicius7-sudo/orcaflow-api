package br.com.orcaflow.api.dto;

import jakarta.validation.constraints.NotBlank;

public record BudgetStatusRequest(@NotBlank String status) {}
