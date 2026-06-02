package com.logistics.master.service.impl;

import org.springframework.stereotype.Service;
import org.springframework.jdbc.core.JdbcTemplate;


import com.logistics.master.entity.Article;
import com.logistics.master.entity.BranchOffice;
import com.logistics.master.entity.Customer;
import com.logistics.master.entity.RegionalOffice;
import com.logistics.master.entity.StatusMaster;

import com.logistics.master.repository.ArticleRepository;
import com.logistics.master.repository.BranchOfficeRepository;
import com.logistics.master.repository.CustomerRepository;
import com.logistics.master.repository.RegionalOfficeRepository;
import com.logistics.master.repository.StatusRepository;
import com.logistics.master.service.MasterService;


@Service
public class MasterServiceImpl implements MasterService {
	
	private final CustomerRepository customerRepository;

	private final BranchOfficeRepository branchOfficeRepository;

	private final RegionalOfficeRepository regionalOfficeRepository;

	private final ArticleRepository articleRepository;

	private final StatusRepository statusRepository;
	
	private final JdbcTemplate jdbcTemplate;
	
	public MasterServiceImpl(
	        CustomerRepository customerRepository,
	        BranchOfficeRepository branchOfficeRepository,
	        RegionalOfficeRepository regionalOfficeRepository,
	        ArticleRepository articleRepository,
	        StatusRepository statusRepository,
	        JdbcTemplate jdbcTemplate
	) {

	    this.customerRepository = customerRepository;
	    this.branchOfficeRepository = branchOfficeRepository;
	    this.regionalOfficeRepository = regionalOfficeRepository;
	    this.articleRepository = articleRepository;
	    this.statusRepository = statusRepository;
	    this.jdbcTemplate = jdbcTemplate;
	}
	
	@Override
	public String getCustomerNameById(
	        Long customerId) {

	    return customerRepository
	            .findById(customerId)
	            .map(Customer::getName)
	            .orElse("Unknown Customer");
	}
	
	@Override
	public String getBranchNameById(
	        Long branchId) {

	    return branchOfficeRepository
	            .findById(branchId)
	            .map(BranchOffice::getBranchName)
	            .orElse("Unknown Branch");
	}
	
	@Override
	public String getRegionalNameById(
	        Long regionalId) {

	    return regionalOfficeRepository
	            .findById(regionalId)
	            .map(RegionalOffice::getRegionalName)
	            .orElse("Unknown Regional");
	}
	
	@Override
	public String getArticleNameById(
	        Long articleId) {

	    return articleRepository
	            .findById(articleId)
	            .map(Article::getArticleName)
	            .orElse("Unknown Article");
	}
	
	@Override
	public String getStatusCodeById(
	        Long statusId) {

	    return statusRepository
	            .findById(statusId)
	            .map(StatusMaster::getStatusCode)
	            .orElse("UNKNOWN");
	}
	
	@Override
	public Integer getStatusIdByCode(
	        String statusCode) {

	    return statusRepository
	            .findByStatusCode(statusCode)
	            .map(StatusMaster::getStatusId)
	            .orElseThrow(
	                    () -> new RuntimeException(
	                            "Invalid status : " + statusCode
	                    )
	            );
	}
	
	
	@Override
	public String getRegionCodeById(
	        Long regionalId) {

	    return regionalOfficeRepository
	            .findById(regionalId)
	            .orElseThrow(() ->
	                    new RuntimeException(
	                            "Region not found"))
	            .getRegionalCode();
	}
	/*
	@Override
	public String getRegionCodeById(Long regionalId) {

	    String sql = """
	        SELECT regional_code
	        FROM regional
	        WHERE regional_id = ?
	    """;

	    return jdbcTemplate.queryForObject(
	            sql,
	            String.class,
	            regionalId
	    );
	}
	*/

}
