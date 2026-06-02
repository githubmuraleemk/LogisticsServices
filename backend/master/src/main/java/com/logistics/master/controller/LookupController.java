package com.logistics.master.controller;

import com.logistics.master.service.MasterService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/master/lookup")
@CrossOrigin(origins = "*")
public class LookupController {

    private final MasterService masterService;

    public LookupController(
            MasterService masterService) {

        this.masterService = masterService;
    }

    // =========================================
    // Customer Lookup
    // =========================================

    @GetMapping("/customer/{id}")
    public String getCustomerName(
            @PathVariable Long id) {

        return masterService
                .getCustomerNameById(id);
    }

    // =========================================
    // Branch Lookup
    // =========================================

    @GetMapping("/branch/{id}")
    public String getBranchName(
            @PathVariable Long id) {

        return masterService
                .getBranchNameById(id);
    }

    // =========================================
    // Regional Lookup
    // =========================================

    @GetMapping("/regional/{id}")
    public String getRegionalName(
            @PathVariable Long id) {

        return masterService
                .getRegionalNameById(id);
    }
    
    @GetMapping("/regional/{id}/code")
    public String getRegionCode(
            @PathVariable Long id) {

        return masterService
                .getRegionCodeById(id);
    }

    // =========================================
    // Article Lookup
    // =========================================

    @GetMapping("/article/{id}")
    public String getArticleName(
            @PathVariable Long id) {

        return masterService
                .getArticleNameById(id);
    }

    // =========================================
    // Status Lookup
    // =========================================

    @GetMapping("/status/{id}")
    public String getStatusCode(
            @PathVariable Long id) {

        return masterService
                .getStatusCodeById(id);
    }
}
