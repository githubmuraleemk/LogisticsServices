package com.logistics.auth.security;

public class UserContext {

	private Long userId;
	private String username;
    private Long regionalId;
    private Long branchId;
    private String role;

    public UserContext(Long userId, String username, Long regionalId, Long branchId, String role) {
        this.userId = userId;
        this.username = username;
        this.regionalId = regionalId;
        this.branchId = branchId;
        this.role = role;
    }

    public Long getUserId() { return userId; }
    public String getUsername() { return username; }
    public Long getRegionalId() { return regionalId; }
    public Long getBranchId() { return branchId; }
    public String getRole() {return role; }
}
