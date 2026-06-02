package com.logistics.master.repository;



import org.springframework.data.jpa.repository.JpaRepository;

import com.logistics.master.entity.Customer;

public interface CustomerRepository
        extends JpaRepository<Customer, Long> {}
