package com.multicanal.contract_service.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import com.multicanal.contract_service.service.ContractService;
import com.multicanal.contract_service.model.Equipment;

import java.util.List;

@RestController
@RequestMapping("/contracts")
@RequiredArgsConstructor
public class ContractController {

    private final ContractService service;

    @GetMapping("/{id}")
    public Equipment getEquipment(@PathVariable Long id) {
        return service.findById(id);
    }

    @GetMapping
    public List<Equipment> getAll() {
        return service.findAll();
    }

    @PostMapping
    public Equipment create(@RequestBody Equipment equipment) {
        return service.save(equipment);
    }
}