package net.senior.spring.mvc.security;

import java.io.Serializable;

public class SessionUser implements Serializable {
    private final String role;
    private final Integer id, providerId, branchId;

    public SessionUser(String role, Integer id, Integer providerId, Integer branchId) {
        this.role = role;
        this.id = id;
        this.providerId = providerId;
        this.branchId = branchId;
    }

    public String getRole() { return role; }
    public Integer getId() { return id; }
    public Integer getProviderId() { return providerId; }
    public Integer getBranchId() { return branchId; }
}
