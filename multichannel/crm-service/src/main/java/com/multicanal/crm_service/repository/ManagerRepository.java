package com.multicanal.crm_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.multicanal.crm_service.model.Manager;

public interface ManagerRepository extends JpaRepository<Manager, Long> {
}