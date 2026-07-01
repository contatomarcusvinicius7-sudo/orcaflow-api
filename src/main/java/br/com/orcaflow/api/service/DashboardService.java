package br.com.orcaflow.api.service;

import br.com.orcaflow.api.dto.DashboardStatsResponse;
import br.com.orcaflow.api.enums.BudgetStatus;
import br.com.orcaflow.api.enums.FollowUpStatus;
import br.com.orcaflow.api.repository.BudgetRepository;
import br.com.orcaflow.api.repository.FollowUpRepository;
import br.com.orcaflow.api.security.CurrentUserProvider;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
public class DashboardService {
    private final BudgetRepository budgetRepository;
    private final FollowUpRepository followUpRepository;
    private final CurrentUserProvider currentUserProvider;

    public DashboardService(BudgetRepository budgetRepository, FollowUpRepository followUpRepository, CurrentUserProvider currentUserProvider) {
        this.budgetRepository = budgetRepository;
        this.followUpRepository = followUpRepository;
        this.currentUserProvider = currentUserProvider;
    }

    @Transactional(readOnly = true)
    public DashboardStatsResponse stats() {
        UUID companyId = currentUserProvider.get().companyId();
        var budgets = budgetRepository.findByCompanyIdOrderByCreatedAtDesc(companyId);
        LocalDateTime startOfMonth = LocalDateTime.now().withDayOfMonth(1).toLocalDate().atStartOfDay();
        LocalDateTime now = LocalDateTime.now();

        long openBudgets = budgets.stream()
                .filter(b -> b.getStatus() != BudgetStatus.FECHADO && b.getStatus() != BudgetStatus.PERDIDO)
                .count();

        BigDecimal negotiatingValue = budgets.stream()
                .filter(b -> b.getStatus() != BudgetStatus.FECHADO && b.getStatus() != BudgetStatus.PERDIDO)
                .map(b -> b.getValue() == null ? BigDecimal.ZERO : b.getValue())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long closedThisMonth = budgets.stream()
                .filter(b -> b.getStatus() == BudgetStatus.FECHADO)
                .filter(b -> !b.getCreatedAt().isBefore(startOfMonth) && !b.getCreatedAt().isAfter(now))
                .count();

        long pendingFollowUps = followUpRepository.countByCompanyIdAndStatus(companyId, FollowUpStatus.PENDENTE);

        return new DashboardStatsResponse(openBudgets, negotiatingValue, closedThisMonth, pendingFollowUps);
    }
}
