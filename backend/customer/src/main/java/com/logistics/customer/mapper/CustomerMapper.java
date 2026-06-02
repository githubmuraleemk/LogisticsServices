package com.logistics.customer.mapper;

import com.logistics.customer.dto.CustomerRequestDTO;
import com.logistics.customer.dto.CustomerResponseDTO;
import com.logistics.customer.entity.Customer;

public class CustomerMapper {

    public static Customer toEntity(CustomerRequestDTO dto) {
        Customer customer = new Customer();
        customer.setCustomerType(dto.getCustomerType());
        customer.setName(dto.getName());
        customer.setCompanyName(dto.getCompanyName());
        customer.setMobile(dto.getMobile());
        customer.setPhone(dto.getPhone());
        customer.setEmail(dto.getEmail());
        customer.setAddress(dto.getAddress());
        customer.setCity(dto.getCity());
        customer.setPostalCode(dto.getPostalCode());
        customer.setCreditAllowed(dto.getCreditAllowed());
        customer.setCreditLimit(dto.getCreditLimit());
        customer.setStatus(dto.getStatus());
        return customer;
    }

    public static CustomerResponseDTO toDTO(Customer entity) {
        CustomerResponseDTO dto = new CustomerResponseDTO();
        dto.setCustomerId(entity.getCustomerId());
        dto.setCustomerType(entity.getCustomerType());
        dto.setName(entity.getName());
        dto.setCompanyName(entity.getCompanyName());
        dto.setMobile(entity.getMobile());
        dto.setPhone(entity.getPhone());
        dto.setEmail(entity.getEmail());
        dto.setAddress(entity.getAddress());
        dto.setCity(entity.getCity());
        dto.setPostalCode(entity.getPostalCode());
        dto.setCreditAllowed(entity.getCreditAllowed());
        dto.setCreditLimit(entity.getCreditLimit());
        dto.setStatus(entity.getStatus());
        return dto;
    }
}
