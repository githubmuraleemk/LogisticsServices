package com.logistics.customer.controller;

import com.logistics.customer.dto.CustomerRequestDTO;
import com.logistics.customer.dto.CustomerResponseDTO;
import com.logistics.customer.service.CustomerService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/customers")
@CrossOrigin
public class CustomerController {

    private final CustomerService service;

    public CustomerController(CustomerService service) {
        this.service = service;
    }

    // ✅ Create
    @PostMapping
    public CustomerResponseDTO create(@RequestBody CustomerRequestDTO request) {
        return service.createCustomer(request);
    }

    // ✅ Get by ID
    @GetMapping("/{id}")
    public CustomerResponseDTO getById(@PathVariable Long id) {
        return service.getCustomerById(id);
    }

    // ✅ Get by Mobile
    @GetMapping("/mobile/{mobile}")
    public CustomerResponseDTO getByMobile(@PathVariable String mobile) {
        return service.getCustomerByMobile(mobile);
    }

    // ✅ Get by Email
    @GetMapping("/email/{email}")
    public CustomerResponseDTO getByEmail(@PathVariable String email) {
        return service.getCustomerByEmail(email);
    }

    // ✅ Flexible Search (Single Endpoint - BEST PRACTICE)
    @GetMapping("/search")
    public List<CustomerResponseDTO> search(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String city,
            @RequestParam(required = false) String customerType
    ) {
        if (name != null) return service.searchByName(name);
        if (phone != null) return service.searchByPhone(phone);
        if (city != null) return service.searchByCity(city);
        if (customerType != null) return service.searchByCustomerType(customerType);

        return service.getAllCustomers();
    }

    // ✅ Get All
    @GetMapping
    public List<CustomerResponseDTO> getAll() {
        return service.getAllCustomers();
    }
}