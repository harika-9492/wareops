package com.example.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "purchaseitem")
public class PurchaseItem {
    @Id
    @Column(name = "purchaseitemid")
    private int purchaseitemid;
    
    @Column(name = "receiptid")
    private int receiptid;
    
    @Column(name = "productid")
    private int productid;
    
    private int qty;
    private double unitcost;
    
    // Constructors
    public PurchaseItem() {}
    public PurchaseItem(int purchaseitemid, int receiptid, int productid, int qty, double unitcost) {
        this.purchaseitemid = purchaseitemid;
        this.receiptid = receiptid;
        this.productid = productid;
        this.qty = qty;
        this.unitcost = unitcost;
    }
    
    // Getters and Setters
    public int getPurchaseitemid() { return purchaseitemid; }
    public void setPurchaseitemid(int purchaseitemid) { this.purchaseitemid = purchaseitemid; }
    public int getReceiptid() { return receiptid; }
    public void setReceiptid(int receiptid) { this.receiptid = receiptid; }
    public int getProductid() { return productid; }
    public void setProductid(int productid) { this.productid = productid; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    public double getUnitcost() { return unitcost; }
    public void setUnitcost(double unitcost) { this.unitcost = unitcost; }
    
    @Override
    public String toString() {
        return String.format("PurchaseItem [ID=%d, ReceiptID=%d, ProductID=%d, Qty=%d, UnitCost=%.2f]", 
            purchaseitemid, receiptid, productid, qty, unitcost);
    }
}