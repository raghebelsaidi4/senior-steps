package net.senior.rest.api.security;

import java.security.Principal;

public class AuthUser implements Principal {
    public final String role;
    public final Integer id, providerId, branchId;

    public AuthUser(String role, Integer id, Integer providerId, Integer branchId) {
        this.role = role;
        this.id = id;
        this.providerId = providerId;
        this.branchId = branchId;
    }

    @Override
    public String getName() {
        return role + ":" + id;
    }
}
