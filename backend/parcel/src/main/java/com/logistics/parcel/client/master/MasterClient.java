package com.logistics.parcel.client.master;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "master-service", url = "${master.service.url}")
public interface MasterClient {

	@GetMapping("/api/v1/master/lookup/customer/{id}")
	String getCustomerName(@PathVariable("id") Long id);

	@GetMapping("/api/v1/master/lookup/branch/{id}")
	String getBranchName(@PathVariable("id") Long id);

	@GetMapping("/api/v1/master/lookup/regional/{id}")
	String getRegionalName(@PathVariable("id") Long id);

	@GetMapping("/api/v1/master/lookup/regional/{id}/code")
	String getRegionalCode(@PathVariable("id") Long regionalId);

	@GetMapping("/api/v1/master/lookup/article/{id}")
	String getArticleName(@PathVariable("id") Long id);

	@GetMapping("/api/v1/master/lookup/status/{id}")
	String getStatusCode(@PathVariable("id") Long id);

}
