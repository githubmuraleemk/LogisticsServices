package com.logistics.parcel.service.master.impl;

import org.springframework.stereotype.Service;
import com.logistics.parcel.service.master.MasterService;
import com.logistics.parcel.client.master.MasterClient;
import com.logistics.parcel.repository.StatusRepository;


@Service
public class MasterServiceImpl implements MasterService {
	
	private final StatusRepository statusRepository;
    private final MasterClient masterClient;

    public MasterServiceImpl(
            StatusRepository statusRepository,
            MasterClient masterClient) {

        this.statusRepository =
                statusRepository;

        this.masterClient =
                masterClient;
    }

    // =====================================================
    // STATUS LOOKUP (Local DB)
    // =====================================================

    @Override
    public Long getStatusIdByCode(
            String statusCode) {

        return statusRepository
                .findByStatusCode(
                        statusCode
                )
                .orElseThrow(
                        () ->
                                new RuntimeException(
                                        "Invalid status: "
                                                + statusCode
                                )
                )
                .getStatusId();
    }

    // =====================================================
    // MASTER LOOKUPS (Feign → Master Service)
    // =====================================================

    @Override
    public String getCustomerNameById(
            Long customerId) {

        if (customerId == null) {
            return "";
        }

        return masterClient
                .getCustomerName(
                        customerId
                );
    }

    @Override
    public String getBranchNameById(
            Long branchId) {

        if (branchId == null) {
            return "";
        }

        return masterClient
                .getBranchName(
                        branchId
                );
    }

    @Override
    public String getRegionalNameById(
            Long regionalId) {

        if (regionalId == null) {
            return "";
        }

        return masterClient
                .getRegionalName(
                        regionalId
                );
    }

    @Override
    public String getArticleNameById(
            Long articleId) {

        if (articleId == null) {
            return "";
        }

        return masterClient
                .getArticleName(
                        articleId
                );
    }

    @Override
    public String getStatusCodeById(
            Long statusId) {

        if (statusId == null) {
            return "";
        }

        return masterClient
                .getStatusCode(
                        statusId
                );
    }
    
    @Override
    public String getRegionCodeById(
            Long regionalId) {

        if (regionalId == null) {
            return "";
        }

        return masterClient
                .getRegionalCode(
                        regionalId
                );
    }
    

}
