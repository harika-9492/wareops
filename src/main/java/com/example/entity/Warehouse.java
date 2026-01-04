package com.example.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "warehouse")
public class Warehouse {
    @Id
    @Column(name = "warehouseid")
    private int warehouseid;
    
    private String name;
    private String city;
    private String status;
    
    // Constructors, Getters, Setters, toString()
    public Warehouse() {}
    public Warehouse(int warehouseid, String name, String city, String status) {
        this.warehouseid = warehouseid;
        this.name = name;
        this.city = city;
        this.status = status;
    }
    
    public int getWarehouseid() { return warehouseid; }
    public void setWarehouseid(int warehouseid) { this.warehouseid = warehouseid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return String.format("Warehouse [ID=%d, Name=%s, City=%s, Status=%s]", 
            warehouseid, name, city, status);
    }
}