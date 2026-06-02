package com.logistics.office.controller;

import com.logistics.office.dto.request.BranchOfficeRequest;
import com.logistics.office.dto.response.BranchDropdownResponse;
import com.logistics.office.dto.response.BranchOfficeResponse;
import com.logistics.office.service.BranchOfficeService;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/office/branch-offices")
@CrossOrigin
public class BranchOfficeController {

    private final BranchOfficeService service;

    public BranchOfficeController(BranchOfficeService service) {
        this.service = service;
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public BranchOfficeResponse create(@Valid @RequestBody BranchOfficeRequest request) {
        return service.create(request);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public BranchOfficeResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // GET ALL
    @GetMapping
    public List<BranchOfficeResponse> getAll() {
        return service.getAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public BranchOfficeResponse update(@PathVariable Long id,
                                       @Valid @RequestBody BranchOfficeRequest request) {
        return service.update(id, request);
    }

    // SOFT DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }

    // GET BY REGIONAL ID (VERY IMPORTANT FOR YOUR LOGISTICS FLOW)
    @GetMapping("/regional/{regionalId}")
    public List<BranchOfficeResponse> getByRegionalId(@PathVariable Long regionalId) {
        return service.getByRegionalId(regionalId);
    }
    
    @GetMapping("/filter")
    public List<BranchOfficeResponse> filterBranches(
            @RequestParam Long regionId,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String status
    ) {
        return service.filterBranches(regionId, city, status);
    }
    
    @GetMapping("/dropdown")
    public List<BranchDropdownResponse> getBranchDropdown(
            @RequestParam Long regionalId
    ) {
        return service.getDropdownByRegionalId(regionalId);
    }
}
