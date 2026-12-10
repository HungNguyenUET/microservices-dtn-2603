package vti.dtn.auth_service.common.response;

import vti.dtn.auth_service.common.Role;

import java.time.Instant;
import java.util.Set;
import java.util.UUID;

public record UserResponse(UUID id, String username, String displayName, String email, String avatarUrl,
                           String provider, Set<Role> roles, Instant createdAt, Instant lastLoginAt) {

}
