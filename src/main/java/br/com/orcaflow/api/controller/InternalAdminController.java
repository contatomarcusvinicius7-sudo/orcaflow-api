package br.com.orcaflow.api.controller;

import br.com.orcaflow.api.dto.InternalCompanyCreateRequest;
import br.com.orcaflow.api.dto.InternalCompanyCreateResponse;
import br.com.orcaflow.api.exception.ApiException;
import br.com.orcaflow.api.service.InternalAdminService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/internal")
public class InternalAdminController {
    private final InternalAdminService internalAdminService;
    private final String setupToken;

    public InternalAdminController(InternalAdminService internalAdminService,
                                   @Value("${app.internal.setup-token:}") String setupToken) {
        this.internalAdminService = internalAdminService;
        this.setupToken = setupToken;
    }

    @PostMapping("/companies")
    public ResponseEntity<InternalCompanyCreateResponse> createCompany(
            @RequestHeader(value = "X-Setup-Token", required = false) String providedToken,
            @Valid @RequestBody InternalCompanyCreateRequest request
    ) {
        validateSetupToken(providedToken);
        return ResponseEntity.status(HttpStatus.CREATED).body(internalAdminService.createCompanyWithOwner(request));
    }

    private void validateSetupToken(String providedToken) {
        if (setupToken == null || setupToken.isBlank()) {
            throw new ApiException(HttpStatus.NOT_FOUND, "Rota interna não habilitada.");
        }
        if (providedToken == null || !setupToken.equals(providedToken)) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Token interno inválido.");
        }
    }
}
