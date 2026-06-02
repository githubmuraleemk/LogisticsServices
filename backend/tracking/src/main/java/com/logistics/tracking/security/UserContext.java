package com.logistics.tracking.security;

public class UserContext {

    private String username;
    private String role;
    private Long branchId;
    private Long regionalId;

    public UserContext(String username, String role, Long branchId, Long regionalId) {
        this.username = username;
        this.role = role;
        this.branchId = branchId;
        this.regionalId = regionalId;
    }

    public String getUsername() { return username; }
    public String getRole() { return role; }
    public Long getBranchId() { return branchId; }
    public Long getRegionalId() { return regionalId; }
}
