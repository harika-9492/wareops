package com.example.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.*;
import java.util.Date;
import jakarta.persistence.Table;

@Entity
@Table(name = "salesorder")
public class SalesOrder {
    @Id
    @Column(name = "orderid")
    private int orderid;
    
    @Column(name = "warehouseid")
    private int warehouseid;
    
    @Column(name = "customerid")
    private int customerid;
    
    @Temporal(TemporalType.DATE)
    private Date orderdate;
    
    @Temporal(TemporalType.DATE)
    private Date promiseddate;
    
    private String status;
    
    // Constructors
    public SalesOrder() {}
    public SalesOrder(int orderid, int warehouseid, int customerid, Date orderdate, Date promiseddate, String status) {
        this.orderid = orderid;
        this.warehouseid = warehouseid;
        this.customerid = customerid;
        this.orderdate = orderdate;
        this.promiseddate = promiseddate;
        this.status = status;
    }
    
    // Getters and Setters
    public int getOrderid() { return orderid; }
    public void setOrderid(int orderid) { this.orderid = orderid; }
    public int getWarehouseid() { return warehouseid; }
    public void setWarehouseid(int warehouseid) { this.warehouseid = warehouseid; }
    public int getCustomerid() { return customerid; }
    public void setCustomerid(int customerid) { this.customerid = customerid; }
    public Date getOrderdate() { return orderdate; }
    public void setOrderdate(Date orderdate) { this.orderdate = orderdate; }
    public Date getPromiseddate() { return promiseddate; }
    public void setPromiseddate(Date promiseddate) { this.promiseddate = promiseddate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return String.format("SalesOrder [ID=%d, WarehouseID=%d, CustomerID=%d, OrderDate=%s, PromisedDate=%s, Status=%s]", 
            orderid, warehouseid, customerid, orderdate, promiseddate, status);
    }
}