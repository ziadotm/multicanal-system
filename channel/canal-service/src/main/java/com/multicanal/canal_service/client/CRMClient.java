package com.multicanal.canal_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import com.multicanal.canal_service.dto.Manager;

@FeignClient(name = "crm-service", url = "http://localhost:8082")
public interface CRMClient {

    @GetMapping("/crm/{id}")
    Manager getManager(@PathVariable("id") Long id);
}