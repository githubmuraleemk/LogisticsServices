package com.logistics.customer.service;

import com.logistics.customer.dto.CustomerRequestDTO;
import com.logistics.customer.dto.CustomerResponseDTO;

import java.util.List;

public interface CustomerService {

    CustomerResponseDTO createCustomer(CustomerRequestDTO request);

    CustomerResponseDTO getCustomerById(Long id);

    CustomerResponseDTO getCustomerByMobile(String mobile);

    CustomerResponseDTO getCustomerByEmail(String email);

    List<CustomerResponseDTO> searchByName(String name);

    List<CustomerResponseDTO> searchByPhone(String phone);

    List<CustomerResponseDTO> searchByCity(String city);

    List<CustomerResponseDTO> searchByCustomerType(String customerType);

    List<CustomerResponseDTO> getAllCustomers();
}
