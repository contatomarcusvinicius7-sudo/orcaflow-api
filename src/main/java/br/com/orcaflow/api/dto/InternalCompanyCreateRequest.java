package br.com.orcaflow.api.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;

public record InternalCompanyCreateRequest(
        @NotBlank String companyName,
        @NotBlank String userName,
        @Email @NotBlank String email,
        @NotBlank String password,
        @Positive Integer trialDays
) {}
