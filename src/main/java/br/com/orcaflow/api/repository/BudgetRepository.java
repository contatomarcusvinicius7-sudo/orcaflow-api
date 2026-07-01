package br.com.orcaflow.api.repository;

import br.com.orcaflow.api.entity.Budget;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BudgetRepository extends JpaRepository<Budget, UUID> {
    @EntityGraph(attributePaths = "client")
    List<Budget> findByCompanyIdOrderByCreatedAtDesc(UUID companyId);

    @EntityGraph(attributePaths = "client")
    Optional<Budget> findByIdAndCompanyId(UUID id, UUID companyId);

    long countByCompanyIdAndCreatedAtBetween(UUID companyId, LocalDateTime start, LocalDateTime end);
}
