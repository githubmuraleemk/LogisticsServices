package com.logistics.parcel.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.logistics.parcel.service.master.MasterDataService;

@RestController
@RequestMapping("/api/cache")
public class CacheController {

    private final MasterDataService masterDataService;

    public CacheController(MasterDataService masterDataService) {
        this.masterDataService = masterDataService;
    }

    @DeleteMapping("/status/{code}")
    public String evictByCode(@PathVariable String code) {
        masterDataService.evictStatusCache(code);
        return "Cache cleared for: " + code;
    }

    @DeleteMapping("/status")
    public String evictAll() {
        masterDataService.evictAllStatusCache();
        return "All status cache cleared";
    }
}
