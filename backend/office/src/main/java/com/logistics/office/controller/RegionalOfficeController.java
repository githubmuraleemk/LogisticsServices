package com.logistics.office.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.logistics.office.dto.request.RegionalOfficeRequest;
import com.logistics.office.dto.response.RegionalOfficeResponse;
import com.logistics.office.service.RegionalOfficeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/office/regional-offices")
@CrossOrigin
public class RegionalOfficeController {

    private final RegionalOfficeService service;

    public RegionalOfficeController(RegionalOfficeService service) {
        this.service = service;
    }
    
    @GetMapping("/test")
    public String test() {
        return "Regional Office Service Working";
    }

    // CREATE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public RegionalOfficeResponse create(@Valid @RequestBody RegionalOfficeRequest request) {
        return service.create(request);
    }

    // GET BY ID
    @GetMapping("/{id}")
    public RegionalOfficeResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }

    // GET ALL
    @GetMapping
    public List<RegionalOfficeResponse> getAll() {
        return service.getAll();
    }

    // UPDATE
    @PutMapping("/{id}")
    public RegionalOfficeResponse update(@PathVariable Long id,
                                         @Valid @RequestBody RegionalOfficeRequest request) {
        return service.update(id, request);
    }

    // SOFT DELETE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
    
    @GetMapping("/{id}/code")
    public String getRegionCode(
            @PathVariable Long id) {

        return service.getRegionCodeById(id);
    }
}
