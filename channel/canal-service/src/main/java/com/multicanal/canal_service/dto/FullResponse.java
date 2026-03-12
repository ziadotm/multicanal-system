package com.multicanal.canal_service.dto;

import java.util.List;

public class FullResponse {

    private Customer customer;
    private Manager manager;
    private List<Equipment> equipments;

    public FullResponse() {
    }

    public FullResponse(Customer customer,
                        Manager manager,
                        List<Equipment> equipments) {
        this.customer = customer;
        this.manager = manager;
        this.equipments = equipments;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Manager getManager() {
        return manager;
    }

    public void setManager(Manager manager) {
        this.manager = manager;
    }

    public List<Equipment> getEquipments() {
        return equipments;
    }

    public void setEquipments(List<Equipment> equipments) {
        this.equipments = equipments;
    }
}