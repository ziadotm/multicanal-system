package com.multicanal.contract_service.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.multicanal.contract_service.repository.EquipmentRepository;
import com.multicanal.contract_service.model.Equipment;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContractService {

    private final EquipmentRepository repository;
    

    public Equipment findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public List<Equipment> findAll() {
        return repository.findAll();
    }

    public Equipment save(Equipment equipment) {
        return repository.save(equipment);
    }
}