package com.logistics.parcel.service.master;

public interface MasterService {
	
	Long getStatusIdByCode(String statusCode);

    // Lookup methods

    String getCustomerNameById(Long customerId);

    String getBranchNameById(Long branchId);

    String getRegionalNameById(Long regionalId);

    String getArticleNameById(Long articleId);

    String getStatusCodeById(Long statusId);
    
    String getRegionCodeById(Long id);

}
