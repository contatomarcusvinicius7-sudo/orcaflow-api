package br.com.orcaflow.api.repository;

import br.com.orcaflow.api.entity.AppUser;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.UUID;

public interface UserRepository extends JpaRepository<AppUser, UUID> {
    @EntityGraph(attributePaths = "company")
    Optional<AppUser> findByEmailIgnoreCase(String email);

    @EntityGraph(attributePaths = "company")
    Optional<AppUser> findWithCompanyById(UUID id);

    boolean existsByEmailIgnoreCase(String email);
}
