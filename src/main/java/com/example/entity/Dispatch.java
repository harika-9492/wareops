package com.example.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.*;
import java.util.Date;
import jakarta.persistence.Temporal;
import jakarta.persistence.Table;

@Entity
@Table(name = "dispatch")
public class Dispatch {
    @Id
    @Column(name = "dispatchid")
    private int dispatchid;
    
    @Column(name = "warehouseid")
    private int warehouseid;
    
    @Column(name = "orderid")
    private int orderid;
    
    @Temporal(TemporalType.DATE)
    private Date dispatchdate;
    
    private String courier;
    private String trackingno;
    
    @Temporal(TemporalType.DATE)
    private Date delivereddate;
    
    private String status;
    
    // Constructors
    public Dispatch() {}
    public Dispatch(int dispatchid, int warehouseid, int orderid, Date dispatchdate, 
                   String courier, String trackingno, Date delivereddate, String status) {
        this.dispatchid = dispatchid;
        this.warehouseid = warehouseid;
        this.orderid = orderid;
        this.dispatchdate = dispatchdate;
        this.courier = courier;
        this.trackingno = trackingno;
        this.delivereddate = delivereddate;
        this.status = status;
    }
    
    // Getters and Setters
    public int getDispatchid() { return dispatchid; }
    public void setDispatchid(int dispatchid) { this.dispatchid = dispatchid; }
    public int getWarehouseid() { return warehouseid; }
    public void setWarehouseid(int warehouseid) { this.warehouseid = warehouseid; }
    public int getOrderid() { return orderid; }
    public void setOrderid(int orderid) { this.orderid = orderid; }
    public Date getDispatchdate() { return dispatchdate; }
    public void setDispatchdate(Date dispatchdate) { this.dispatchdate = dispatchdate; }
    public String getCourier() { return courier; }
    public void setCourier(String courier) { this.courier = courier; }
    public String getTrackingno() { return trackingno; }
    public void setTrackingno(String trackingno) { this.trackingno = trackingno; }
    public Date getDelivereddate() { return delivereddate; }
    public void setDelivereddate(Date delivereddate) { this.delivereddate = delivereddate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return String.format("Dispatch [ID=%d, WarehouseID=%d, OrderID=%d, DispatchDate=%s, Courier=%s, Tracking=%s, Delivered=%s, Status=%s]", 
            dispatchid, warehouseid, orderid, dispatchdate, courier, trackingno, delivereddate, status);
    }
}