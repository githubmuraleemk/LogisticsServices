package com.logistics.office.dto.response;

public class BranchDropdownResponse {

    private Long branchId;
    private String branchName;

    public BranchDropdownResponse() {}

    public BranchDropdownResponse(Long branchId, String branchName) {
        this.branchId = branchId;
        this.branchName = branchName;
    }

    public Long getBranchId() {
        return branchId;
    }

    public void setBranchId(Long branchId) {
        this.branchId = branchId;
    }

    public String getBranchName() {
        return branchName;
    }

    public void setBranchName(String branchName) {
        this.branchName = branchName;
    }
}