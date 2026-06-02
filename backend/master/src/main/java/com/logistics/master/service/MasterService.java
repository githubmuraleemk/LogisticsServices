package com.logistics.master.service;

public interface MasterService {

    // Existing methods
    Integer getStatusIdByCode(String statusCode);

    // =========================================
    // Lookup / Name Resolution Methods
    // ====================================I=====

    String getCustomerNameById(Long customerId);

    String getBranchNameById(Long branchId);

    String getRegionalNameById(Long regionalId);

    String getArticleNameById(Long articleId);

    String getStatusCodeById(Long statusId);
    
    String getRegionCodeById(Long regionalId);
}
