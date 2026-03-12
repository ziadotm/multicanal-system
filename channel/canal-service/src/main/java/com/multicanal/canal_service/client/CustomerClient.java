package com.multicanal.canal_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.multicanal.canal_service.dto.Customer;

@FeignClient(name = "customer-service", url = "http://localhost:8081")
public interface CustomerClient {

    @GetMapping("/customers/{id}")
    Customer getCustomer(@PathVariable("id") Long id);

}