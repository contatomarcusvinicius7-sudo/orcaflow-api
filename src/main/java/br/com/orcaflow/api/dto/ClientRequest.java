package br.com.orcaflow.api.dto;

import jakarta.validation.constraints.NotBlank;

public record ClientRequest(
        @NotBlank String name,
        @NotBlank String whatsapp,
        @NotBlank String city,
        @NotBlank String environment,
        String status,
        String observations
) {}
