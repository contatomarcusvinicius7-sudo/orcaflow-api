package br.com.orcaflow.api.dto;

public record LoginResponse(
        String accessToken,
        UserResponse user,
        CompanyResponse company
) {}
