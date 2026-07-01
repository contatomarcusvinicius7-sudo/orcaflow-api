package br.com.orcaflow.api.dto;

public record InternalCompanyCreateResponse(
        CompanyResponse company,
        UserResponse user,
        String temporaryPasswordWarning
) {}
