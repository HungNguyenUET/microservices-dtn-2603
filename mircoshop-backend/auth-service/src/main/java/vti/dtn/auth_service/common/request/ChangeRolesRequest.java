package vti.dtn.auth_service.common.request;

import jakarta.validation.constraints.NotEmpty;
import vti.dtn.auth_service.common.Role;

import java.util.Set;

public record ChangeRolesRequest(@NotEmpty Set<Role> roles) {

}
