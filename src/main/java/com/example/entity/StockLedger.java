package com.example.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Temporal;
import jakarta.persistence.*;
import java.util.Date;
import jakarta.persistence.Table;

@Entity
@Table(name = "stockledger")
public class StockLedger {
    @Id
    @Column(name = "ledgerid")
    private int ledgerid;
    
    @Column(name = "warehouseid")
    private int warehouseid;
    
    @Column(name = "productid")
    private int productid;
    
    @Temporal(TemporalType.DATE)
    private Date movementdate;
    
    private String movementtype;
    private int qty;
    private String reftype;
    
    @Column(name = "refid")
    private int refid;
    
    // Constructors
    public StockLedger() {}
    public StockLedger(int ledgerid, int warehouseid, int productid, Date movementdate, 
                      String movementtype, int qty, String reftype, int refid) {
        this.ledgerid = ledgerid;
        this.warehouseid = warehouseid;
        this.productid = productid;
        this.movementdate = movementdate;
        this.movementtype = movementtype;
        this.qty = qty;
        this.reftype = reftype;
        this.refid = refid;
    }
    
    // Getters and Setters
    public int getLedgerid() { return ledgerid; }
    public void setLedgerid(int ledgerid) { this.ledgerid = ledgerid; }
    public int getWarehouseid() { return warehouseid; }
    public void setWarehouseid(int warehouseid) { this.warehouseid = warehouseid; }
    public int getProductid() { return productid; }
    public void setProductid(int productid) { this.productid = productid; }
    public Date getMovementdate() { return movementdate; }
    public void setMovementdate(Date movementdate) { this.movementdate = movementdate; }
    public String getMovementtype() { return movementtype; }
    public void setMovementtype(String movementtype) { this.movementtype = movementtype; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    public String getReftype() { return reftype; }
    public void setReftype(String reftype) { this.reftype = reftype; }
    public int getRefid() { return refid; }
    public void setRefid(int refid) { this.refid = refid; }
    
    @Override
    public String toString() {
        return String.format("StockLedger [ID=%d, WarehouseID=%d, ProductID=%d, Date=%s, Type=%s, Qty=%d, RefType=%s, RefID=%d]", 
            ledgerid, warehouseid, productid, movementdate, movementtype, qty, reftype, refid);
    }
}
