package vti.dtn.auth_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import vti.dtn.auth_service.common.AuthProvider;
import vti.dtn.auth_service.entity.AppUser;

import java.util.Optional;
import java.util.UUID;

@Repository
public interface AppUserRepository extends JpaRepository<AppUser, UUID> {

    Optional<AppUser> findByUsername(String username);

    Optional<AppUser> findByProviderAndProviderUserId(AuthProvider provider, String providerUserId);

    boolean existsByUsername(String username);
}
