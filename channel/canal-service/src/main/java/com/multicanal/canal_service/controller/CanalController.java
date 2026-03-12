package com.multicanal.canal_service.controller;

import com.multicanal.canal_service.client.CRMClient;
import com.multicanal.canal_service.client.ContractClient;
import com.multicanal.canal_service.client.CustomerClient;
import com.multicanal.canal_service.dto.FullResponse;

import org.springframework.web.bind.annotation.*;

@CrossOrigin(origins = "http://localhost:3000")
@RestController
@RequestMapping("/api")
public class CanalController {

    private final CustomerClient customerClient;
    private final CRMClient crmClient;
    private final ContractClient contractClient;

    public CanalController(CustomerClient customerClient,
                           CRMClient crmClient,
                           ContractClient contractClient) {
        this.customerClient = customerClient;
        this.crmClient = crmClient;
        this.contractClient = contractClient;
    }

    @GetMapping("/full/{id}")
    public FullResponse getAll(@PathVariable("id") Long id) {

        return new FullResponse(
                customerClient.getCustomer(id),
                crmClient.getManager(id),
                contractClient.getAll()
        );
    }
}