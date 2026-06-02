package com.logistics.parcel.service.master;

import org.springframework.stereotype.Service;

import com.logistics.parcel.client.MasterServiceClient;
import com.logistics.parcel.dto.StatusResponseDTO;
import com.logistics.parcel.exception.BusinessException;

import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;

import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.cache.Cache;
import org.springframework.cache.CacheManager;

@Service
public class MasterDataService {

	private static final Logger log = LoggerFactory.getLogger(MasterDataService.class);
	private final MasterServiceClient client;
	private final CacheManager cacheManager;

	public MasterDataService(MasterServiceClient client, CacheManager cacheManager) {
		this.client = client;
		this.cacheManager = cacheManager;
	}

	/*
	@CircuitBreaker(name = "masterService", fallbackMethod = "getStatusFallback")
	@Cacheable(value = "statusCache", key = "#code")
	public Long getStatusIdByCode(String code) {
		log.info("----------Calling MasterDataService for status: {}", code);
		try {
			StatusResponseDTO response = client.getStatusByCode(code);

			if (response == null || response.getStatusId() == null) {
				throw new BusinessException("Invalid response from MasterDataService");
			}
			return client.getStatusByCode(code).getStatusId().longValue();
		} catch (FeignException.NotFound ex) {
			throw new BusinessException("Invalid Status Code: " + code);
		}
	}
	*/
	
	// ✅ FALLBACK METHOD
    /*
	public Long getStatusFallback(String code, Exception ex) {
        log.error("⚠️ Master Service DOWN. Fallback triggered for status: {}", code);

        // Option 1: Return default value
        if ("BOOKED".equals(code)) {
            return 1L; // fallback ID (ensure this exists)
        }

        throw new BusinessException("Master Service unavailable. Cannot fetch status: " + code);
    }
    */
	
	@Cacheable(value = "statusCache", key = "#code")
	@CircuitBreaker(name = "masterService", fallbackMethod = "getStatusFallback")
	public Long getStatusIdByCode(String code) {

	    log.info("***---***---Calling Master Service for status: {}", code);

	    StatusResponseDTO response = client.getStatusByCode(code);

	    if (response == null || response.getStatusId() == null) {
	        throw new BusinessException("Invalid response from Master Service");
	    }

	    return response.getStatusId().longValue();
	}
	
	public Long getStatusFallback(String code, Exception ex) {

	    log.error("⚠️ Master Service DOWN. Trying cache for status: {}", code);
	 
	    log.info("---Callied getStatusFallback() for status: {}", code);

	    Long cachedStatus = getCachedStatus(code);

	    if (cachedStatus != null) {
	        return cachedStatus;   // ✅ BEST CASE
	    }

	    // ❌ No cache available
	    throw new BusinessException(
	        "Master Service unavailable and no cache available for status: " + code
	    );
	}

	@CacheEvict(value = "statusCache", key = "#code")
	public void evictStatusCache(String code) {
		log.info("🧹 Evicting cache for status: {}", code);
	}

	@CacheEvict(value = "statusCache", allEntries = true)
	public void evictAllStatusCache() {
		log.info("🧹 Evicting ALL status cache");
	}
	
	private Long getCachedStatus(String code) {
		
		log.info("---Called getCachedStatus() for status: {}", code);
		
		log.warn("⚠️ Master Service DOWN, attempting cache fallback");

	    Cache cache = cacheManager.getCache("statusCache");

	    if (cache != null) {
	        Cache.ValueWrapper valueWrapper = cache.get(code);

	        if (valueWrapper != null) {
	            Long cachedValue = (Long) valueWrapper.get();
	            log.info("⚡ Returning status from CACHE for code: {}", code);
	            return cachedValue;
	        }
	    }

	    return null;
	}
	
}
