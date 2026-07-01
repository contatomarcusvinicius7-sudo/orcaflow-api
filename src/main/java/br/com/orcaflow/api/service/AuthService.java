package br.com.orcaflow.api.service;

import br.com.orcaflow.api.dto.LoginRequest;
import br.com.orcaflow.api.dto.LoginResponse;
import br.com.orcaflow.api.entity.AppUser;
import br.com.orcaflow.api.enums.CompanyStatus;
import br.com.orcaflow.api.exception.ApiException;
import br.com.orcaflow.api.repository.UserRepository;
import br.com.orcaflow.api.security.JwtService;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final MapperService mapper;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService, MapperService mapper) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public LoginResponse login(LoginRequest request) {
        AppUser user = userRepository.findByEmailIgnoreCase(request.email().trim().toLowerCase())
                .orElseThrow(() -> new ApiException(HttpStatus.UNAUTHORIZED, "E-mail ou senha inválidos."));

        if (!user.isActive() || !passwordEncoder.matches(request.password(), user.getPasswordHash())) {
            throw new ApiException(HttpStatus.UNAUTHORIZED, "E-mail ou senha inválidos.");
        }

        validateCompanyAccess(user);

        String token = jwtService.generateToken(user);
        return new LoginResponse(token, mapper.toUserResponse(user), mapper.toCompanyResponse(user.getCompany()));
    }

    private void validateCompanyAccess(AppUser user) {
        var company = user.getCompany();
        if (company.getStatus() == CompanyStatus.BLOCKED) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Empresa bloqueada. Entre em contato com o suporte.");
        }
        if (company.getStatus() == CompanyStatus.EXPIRED) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Teste expirado. Entre em contato para ativar o acesso.");
        }
        if (company.getStatus() == CompanyStatus.TRIAL
                && company.getTrialEndsAt() != null
                && company.getTrialEndsAt().isBefore(LocalDateTime.now())) {
            throw new ApiException(HttpStatus.FORBIDDEN, "Teste expirado. Entre em contato para ativar o acesso.");
        }
    }
}
