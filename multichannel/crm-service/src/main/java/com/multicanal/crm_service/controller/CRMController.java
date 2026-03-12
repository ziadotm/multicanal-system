package com.multicanal.crm_service.controller;

import com.multicanal.crm_service.model.Manager;
import com.multicanal.crm_service.service.CRMService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/crm")
@CrossOrigin(origins = "http://localhost:3000")
public class CRMController {

    private final CRMService crmService;

    public CRMController(CRMService crmService) {
        this.crmService = crmService;
    }


    @GetMapping
    public List<Manager> getAllManagers() {
        return crmService.findAll();
    }


    @GetMapping("/{id}")
    public Manager getManager(@PathVariable Long id) {
        return crmService.findById(id);
    }


    @PostMapping
    public Manager createManager(@RequestBody Manager manager) {
        return crmService.save(manager);
    }


    @PutMapping("/{id}")
    public Manager updateManager(@PathVariable Long id, @RequestBody Manager manager) {
        return crmService.update(id, manager);
    }


    @DeleteMapping("/{id}")
    public void deleteManager(@PathVariable Long id) {
        crmService.delete(id);
    }
}