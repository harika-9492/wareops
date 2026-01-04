package com.example.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.*;
import java.util.Date;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "returnlog")
public class ReturnLog {
    @Id
    @Column(name = "returnid")
    private int returnid;
    
    @Column(name = "warehouseid")
    private int warehouseid;
    
    @Column(name = "orderid")
    private int orderid;
    
    @Column(name = "productid")
    private int productid;
    
    @Temporal(TemporalType.DATE)
    private Date returndate;
    
    private int qty;
    private String reason;
    private double refundamount;
    private String status;
    
    // Constructors
    public ReturnLog() {}
    public ReturnLog(int returnid, int warehouseid, int orderid, int productid, 
                    Date returndate, int qty, String reason, double refundamount, String status) {
        this.returnid = returnid;
        this.warehouseid = warehouseid;
        this.orderid = orderid;
        this.productid = productid;
        this.returndate = returndate;
        this.qty = qty;
        this.reason = reason;
        this.refundamount = refundamount;
        this.status = status;
    }
    
    // Getters and Setters
    public int getReturnid() { return returnid; }
    public void setReturnid(int returnid) { this.returnid = returnid; }
    public int getWarehouseid() { return warehouseid; }
    public void setWarehouseid(int warehouseid) { this.warehouseid = warehouseid; }
    public int getOrderid() { return orderid; }
    public void setOrderid(int orderid) { this.orderid = orderid; }
    public int getProductid() { return productid; }
    public void setProductid(int productid) { this.productid = productid; }
    public Date getReturndate() { return returndate; }
    public void setReturndate(Date returndate) { this.returndate = returndate; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
    public double getRefundamount() { return refundamount; }
    public void setRefundamount(double refundamount) { this.refundamount = refundamount; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return String.format("ReturnLog [ID=%d, WarehouseID=%d, OrderID=%d, ProductID=%d, ReturnDate=%s, Qty=%d, Reason=%s, Refund=%.2f, Status=%s]", 
            returnid, warehouseid, orderid, productid, returndate, qty, reason, refundamount, status);
    }
}