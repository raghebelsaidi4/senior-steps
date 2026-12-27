package net.senior.web.security;

import java.io.Serializable;

public class AuthUser implements Serializable {
    private final String role; // ADMIN, PROVIDER, CONSUMER
    private final Integer id, providerId, branchId;
    public AuthUser(String role, Integer id, Integer providerId, Integer branchId) {
        this.role = role; this.id = id; this.providerId = providerId; this.branchId = branchId;
    }
    public String getRole() { return role; }
    public Integer getId() { return id; }
    public Integer getProviderId() { return providerId; }
    public Integer getBranchId() { return branchId; }
}
