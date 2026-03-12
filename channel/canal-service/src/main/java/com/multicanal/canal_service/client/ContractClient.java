package com.multicanal.canal_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;
import com.multicanal.canal_service.dto.Equipment;

import java.util.List;

@FeignClient(name = "contract-service", url = "http://localhost:8084")
public interface ContractClient {

    @GetMapping("/contracts")
    List<Equipment> getAll();

    @GetMapping("/contracts/{id}")
    Equipment getEquipment(@PathVariable("id") Long id);
}