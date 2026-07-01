package br.com.orcaflow.api.service;

import br.com.orcaflow.api.dto.BudgetRequest;
import br.com.orcaflow.api.dto.BudgetResponse;
import br.com.orcaflow.api.dto.BudgetStatusRequest;
import br.com.orcaflow.api.entity.Budget;
import br.com.orcaflow.api.entity.FollowUp;
import br.com.orcaflow.api.enums.BudgetStatus;
import br.com.orcaflow.api.enums.FollowUpStatus;
import br.com.orcaflow.api.exception.NotFoundException;
import br.com.orcaflow.api.repository.BudgetRepository;
import br.com.orcaflow.api.repository.CompanyRepository;
import br.com.orcaflow.api.repository.FollowUpRepository;
import br.com.orcaflow.api.security.CurrentUserProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

@Service
public class BudgetService {
    private final BudgetRepository budgetRepository;
    private final FollowUpRepository followUpRepository;
    private final CompanyRepository companyRepository;
    private final ClientService clientService;
    private final CurrentUserProvider currentUserProvider;
    private final MapperService mapper;

    public BudgetService(BudgetRepository budgetRepository, FollowUpRepository followUpRepository, CompanyRepository companyRepository,
                         ClientService clientService, CurrentUserProvider currentUserProvider, MapperService mapper) {
        this.budgetRepository = budgetRepository;
        this.followUpRepository = followUpRepository;
        this.companyRepository = companyRepository;
        this.clientService = clientService;
        this.currentUserProvider = currentUserProvider;
        this.mapper = mapper;
    }

    @Transactional(readOnly = true)
    public List<BudgetResponse> list() {
        UUID companyId = currentUserProvider.get().companyId();
        return budgetRepository.findByCompanyIdOrderByCreatedAtDesc(companyId).stream()
                .map(mapper::toBudgetResponse)
                .toList();
    }

    @Transactional(readOnly = true)
    public BudgetResponse get(UUID id) {
        UUID companyId = currentUserProvider.get().companyId();
        return mapper.toBudgetResponse(getEntity(id, companyId));
    }

    @Transactional
    public BudgetResponse create(BudgetRequest request) {
        UUID companyId = currentUserProvider.get().companyId();
        var company = companyRepository.findById(companyId)
                .orElseThrow(() -> new NotFoundException("Empresa não encontrada."));
        var client = clientService.getEntity(request.clientId(), companyId);

        Budget budget = new Budget();
        budget.setCompany(company);
        budget.setClient(client);
        budget.setEnvironment(request.environment().trim());
        budget.setValue(request.value());
        budget.setEstimatedDeadline(request.estimatedDeadline());
        budget.setNextReturn(request.nextReturn());
        budget.setDescription(request.description().trim());
        budget.setObservations(blankToNull(request.observations()));
        budget.setStatus(BudgetStatus.fromApiValue(request.status()));

        Budget savedBudget = budgetRepository.save(budget);

        FollowUp followUp = new FollowUp();
        followUp.setCompany(company);
        followUp.setClient(client);
        followUp.setBudget(savedBudget);
        followUp.setScheduledAt(savedBudget.getNextReturn());
        followUp.setStatus(FollowUpStatus.PENDENTE);
        followUpRepository.save(followUp);

        return mapper.toBudgetResponse(savedBudget);
    }

    @Transactional
    public BudgetResponse updateStatus(UUID id, BudgetStatusRequest request) {
        UUID companyId = currentUserProvider.get().companyId();
        Budget budget = getEntity(id, companyId);
        budget.setStatus(BudgetStatus.fromApiValue(request.status()));
        return mapper.toBudgetResponse(budgetRepository.save(budget));
    }

    public Budget getEntity(UUID id, UUID companyId) {
        return budgetRepository.findByIdAndCompanyId(id, companyId)
                .orElseThrow(() -> new NotFoundException("Orçamento não encontrado."));
    }

    private String blankToNull(String value) {
        return value == null || value.isBlank() ? null : value.trim();
    }
}
