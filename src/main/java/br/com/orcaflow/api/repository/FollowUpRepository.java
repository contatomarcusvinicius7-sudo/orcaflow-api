package br.com.orcaflow.api.repository;

import br.com.orcaflow.api.entity.FollowUp;
import br.com.orcaflow.api.enums.FollowUpStatus;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface FollowUpRepository extends JpaRepository<FollowUp, UUID> {
    @EntityGraph(attributePaths = {"client", "budget"})
    List<FollowUp> findByCompanyIdOrderByScheduledAtAsc(UUID companyId);

    @EntityGraph(attributePaths = {"client", "budget"})
    Optional<FollowUp> findByIdAndCompanyId(UUID id, UUID companyId);

    long countByCompanyIdAndStatus(UUID companyId, FollowUpStatus status);
}
