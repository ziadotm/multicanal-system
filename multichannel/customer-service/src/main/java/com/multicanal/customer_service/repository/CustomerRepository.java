package com.multicanal.customer_service.repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.multicanal.customer_service.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}