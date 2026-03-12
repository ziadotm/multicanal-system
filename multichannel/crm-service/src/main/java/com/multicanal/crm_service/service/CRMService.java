package com.multicanal.crm_service.service;

import com.multicanal.crm_service.repository.ManagerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import com.multicanal.crm_service.model.Manager;

import java.util.List;

@Service
@RequiredArgsConstructor
public class CRMService {

    private final ManagerRepository repository;

    public List<Manager> findAll() {
        return repository.findAll();
    }

    public Manager findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Manager not found"));

    }

    public Manager save(Manager manager) {
        return repository.save(manager);
    }

    public Manager update(Long id, Manager updatedManager) {
        Manager existing = findById(id);
        existing.setName(updatedManager.getName());
        existing.setPosition(updatedManager.getPosition());
        return repository.save(existing);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }
}