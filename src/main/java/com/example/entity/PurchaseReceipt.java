package com.example.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Temporal;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.*;
import java.util.Date;

@Entity
@Table(name = "purchasereceipt")
public class PurchaseReceipt {
    @Id
    @Column(name = "receiptid")
    private int receiptid;
    
    @Column(name = "warehouseid")
    private int warehouseid;
    
    @Column(name = "supplierid")
    private int supplierid;
    
    @Temporal(TemporalType.DATE)
    private Date receiptdate;
    
    private String invoiceno;
    private double totalamount;
    
    // Constructors
    public PurchaseReceipt() {}
    public PurchaseReceipt(int receiptid, int warehouseid, int supplierid, Date receiptdate, String invoiceno, double totalamount) {
        this.receiptid = receiptid;
        this.warehouseid = warehouseid;
        this.supplierid = supplierid;
        this.receiptdate = receiptdate;
        this.invoiceno = invoiceno;
        this.totalamount = totalamount;
    }
    
    // Getters and Setters
    public int getReceiptid() { return receiptid; }
    public void setReceiptid(int receiptid) { this.receiptid = receiptid; }
    public int getWarehouseid() { return warehouseid; }
    public void setWarehouseid(int warehouseid) { this.warehouseid = warehouseid; }
    public int getSupplierid() { return supplierid; }
    public void setSupplierid(int supplierid) { this.supplierid = supplierid; }
    public Date getReceiptdate() { return receiptdate; }
    public void setReceiptdate(Date receiptdate) { this.receiptdate = receiptdate; }
    public String getInvoiceno() { return invoiceno; }
    public void setInvoiceno(String invoiceno) { this.invoiceno = invoiceno; }
    public double getTotalamount() { return totalamount; }
    public void setTotalamount(double totalamount) { this.totalamount = totalamount; }
    
    @Override
    public String toString() {
        return String.format("PurchaseReceipt [ID=%d, WarehouseID=%d, SupplierID=%d, Date=%s, Invoice=%s, Amount=%.2f]", 
            receiptid, warehouseid, supplierid, receiptdate, invoiceno, totalamount);
    }
}