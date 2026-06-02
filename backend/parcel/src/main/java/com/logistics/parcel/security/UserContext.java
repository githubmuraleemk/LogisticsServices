package com.logistics.parcel.security;

public class UserContext {

	private Long userId;
	private String username;
    private String role;
    private Long branchId;
    private Long regionalId;

    public UserContext(Long userId, String username, String role, Long branchId, Long regionalId) {
        this.userId = userId;
        this.username = username;
        this.role = role;
        this.branchId = branchId;
        this.regionalId = regionalId;
    }
    
    public Long getUserId() { return userId; }
    public String getUsername() { return username; }
    public String getRole() { return role; }
    public Long getBranchId() { return branchId; }
    public Long getRegionalId() { return regionalId; }
}
