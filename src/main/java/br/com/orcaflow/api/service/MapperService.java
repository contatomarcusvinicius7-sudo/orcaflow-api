package br.com.orcaflow.api.service;

import br.com.orcaflow.api.dto.*;
import br.com.orcaflow.api.entity.*;
import org.springframework.stereotype.Component;

@Component
public class MapperService {
    public CompanyResponse toCompanyResponse(Company company) {
        return new CompanyResponse(
                company.getId(),
                company.getName(),
                company.getStatus().name(),
                company.getTrialEndsAt(),
                company.getCreatedAt()
        );
    }

    public UserResponse toUserResponse(AppUser user) {
        return new UserResponse(
                user.getId(),
                user.getCompany().getId(),
                user.getName(),
                user.getEmail(),
                user.getRole().name(),
                user.isActive()
        );
    }

    public ClientResponse toClientResponse(Client client) {
        return new ClientResponse(
                client.getId(),
                client.getCompany().getId(),
                client.getName(),
                client.getWhatsapp(),
                client.getCity(),
                client.getEnvironment(),
                client.getStatus().getApiValue(),
                client.getLastContact(),
                client.getObservations(),
                client.getCreatedAt()
        );
    }

    public BudgetResponse toBudgetResponse(Budget budget) {
        Client client = budget.getClient();
        return new BudgetResponse(
                budget.getId(),
                budget.getCompany().getId(),
                client.getId(),
                client.getName(),
                client.getWhatsapp(),
                client.getCity(),
                budget.getEnvironment(),
                budget.getValue(),
                budget.getEstimatedDeadline(),
                budget.getNextReturn(),
                budget.getDescription(),
                budget.getObservations(),
                budget.getStatus().getApiValue(),
                budget.getCreatedAt()
        );
    }

    public FollowUpResponse toFollowUpResponse(FollowUp followUp) {
        Client client = followUp.getClient();
        Budget budget = followUp.getBudget();
        return new FollowUpResponse(
                followUp.getId(),
                followUp.getCompany().getId(),
                client.getId(),
                budget.getId(),
                client.getName(),
                client.getWhatsapp(),
                budget.getEnvironment(),
                followUp.getScheduledAt(),
                followUp.getStatus().getApiValue(),
                followUp.getDoneAt()
        );
    }
}
