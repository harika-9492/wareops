package com.example.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "bin")
public class Bin {
    @Id
    @Column(name = "binid")
    private int binid;
    
    @Column(name = "warehouseid")
    private int warehouseid;
    
    private String code;
    private String zone;
    private int capacity;
    private String status;
    
    // Constructors
    public Bin() {}
    public Bin(int binid, int warehouseid, String code, String zone, int capacity, String status) {
        this.binid = binid;
        this.warehouseid = warehouseid;
        this.code = code;
        this.zone = zone;
        this.capacity = capacity;
        this.status = status;
    }
    
    // Getters and Setters
    public int getBinid() { return binid; }
    public void setBinid(int binid) { this.binid = binid; }
    public int getWarehouseid() { return warehouseid; }
    public void setWarehouseid(int warehouseid) { this.warehouseid = warehouseid; }
    public String getCode() { return code; }
    public void setCode(String code) { this.code = code; }
    public String getZone() { return zone; }
    public void setZone(String zone) { this.zone = zone; }
    public int getCapacity() { return capacity; }
    public void setCapacity(int capacity) { this.capacity = capacity; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return String.format("Bin [ID=%d, WarehouseID=%d, Code=%s, Zone=%s, Capacity=%d, Status=%s]", 
            binid, warehouseid, code, zone, capacity, status);
    }
}
