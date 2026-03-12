package com.multicanal.contract_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.multicanal.contract_service.model.Equipment;

public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
}