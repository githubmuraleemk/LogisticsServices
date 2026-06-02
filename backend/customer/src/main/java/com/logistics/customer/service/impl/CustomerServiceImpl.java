package com.logistics.customer.service.impl;

import com.logistics.customer.dto.CustomerRequestDTO;
import com.logistics.customer.dto.CustomerResponseDTO;
import com.logistics.customer.entity.Customer;
import com.logistics.customer.exception.ResourceNotFoundException;
import com.logistics.customer.mapper.CustomerMapper;
import com.logistics.customer.repository.CustomerRepository;
import com.logistics.customer.service.CustomerService;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class CustomerServiceImpl implements CustomerService {

    private final CustomerRepository repository;

    public CustomerServiceImpl(CustomerRepository repository) {
        this.repository = repository;
    }

    @Override
    public CustomerResponseDTO createCustomer(CustomerRequestDTO request) {
        Customer customer = CustomerMapper.toEntity(request);
        return CustomerMapper.toDTO(repository.save(customer));
    }

    @Override
    public CustomerResponseDTO getCustomerById(Long id) {
        Customer customer = repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with id: " + id));
        return CustomerMapper.toDTO(customer);
    }

    @Override
    public CustomerResponseDTO getCustomerByMobile(String mobile) {
        Customer customer = repository.findByMobile(mobile)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with mobile: " + mobile));
        return CustomerMapper.toDTO(customer);
    }

    @Override
    public CustomerResponseDTO getCustomerByEmail(String email) {
        Customer customer = repository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("Customer not found with email: " + email));
        return CustomerMapper.toDTO(customer);
    }

    @Override
    public List<CustomerResponseDTO> searchByName(String name) {
        return repository.findByNameContainingIgnoreCase(name)
                .stream().map(CustomerMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<CustomerResponseDTO> searchByPhone(String phone) {
        return repository.findByPhoneContaining(phone)
                .stream().map(CustomerMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<CustomerResponseDTO> searchByCity(String city) {
        return repository.findByCityContainingIgnoreCase(city)
                .stream().map(CustomerMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<CustomerResponseDTO> searchByCustomerType(String customerType) {
        return repository.findByCustomerTypeIgnoreCase(customerType)
                .stream().map(CustomerMapper::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<CustomerResponseDTO> getAllCustomers() {
        return repository.findAll()
                .stream().map(CustomerMapper::toDTO).collect(Collectors.toList());
    }
}