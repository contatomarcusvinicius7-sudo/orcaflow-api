package br.com.orcaflow.api.service;

import br.com.orcaflow.api.dto.InternalCompanyCreateRequest;
import br.com.orcaflow.api.dto.InternalCompanyCreateResponse;
import br.com.orcaflow.api.entity.AppUser;
import br.com.orcaflow.api.entity.Company;
import br.com.orcaflow.api.enums.CompanyStatus;
import br.com.orcaflow.api.enums.UserRole;
import br.com.orcaflow.api.exception.ApiException;
import br.com.orcaflow.api.repository.CompanyRepository;
import br.com.orcaflow.api.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
public class InternalAdminService {
    private final CompanyRepository companyRepository;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final MapperService mapper;

    public InternalAdminService(CompanyRepository companyRepository, UserRepository userRepository,
                                PasswordEncoder passwordEncoder, MapperService mapper) {
        this.companyRepository = companyRepository;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.mapper = mapper;
    }

    @Transactional
    public InternalCompanyCreateResponse createCompanyWithOwner(InternalCompanyCreateRequest request) {
        String email = request.email().trim().toLowerCase();
        if (userRepository.existsByEmailIgnoreCase(email)) {
            throw new ApiException(HttpStatus.CONFLICT, "Já existe um usuário com este e-mail.");
        }

        int trialDays = request.trialDays() == null ? 14 : request.trialDays();
        if (trialDays <= 0 || trialDays > 90) {
            throw new ApiException(HttpStatus.BAD_REQUEST, "trialDays deve estar entre 1 e 90.");
        }

        Company company = new Company();
        company.setName(request.companyName().trim());
        company.setStatus(CompanyStatus.TRIAL);
        company.setTrialEndsAt(LocalDateTime.now().plusDays(trialDays));
        company = companyRepository.save(company);

        AppUser user = new AppUser();
        user.setCompany(company);
        user.setName(request.userName().trim());
        user.setEmail(email);
        user.setPasswordHash(passwordEncoder.encode(request.password()));
        user.setRole(UserRole.OWNER);
        user.setActive(true);
        user = userRepository.save(user);

        return new InternalCompanyCreateResponse(
                mapper.toCompanyResponse(company),
                mapper.toUserResponse(user),
                "Senha criada apenas no banco. Não salve nem exponha senha em logs, prints ou repositório."
        );
    }
}
