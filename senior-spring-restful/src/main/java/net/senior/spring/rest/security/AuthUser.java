package net.senior.rest.api.security;

import java.security.Principal;

public record AuthUser(String role, Integer id, Integer providerId, Integer branchId) implements Principal {
    @Override
    public String getName() {
        return role + ":" + id;
    }
}
