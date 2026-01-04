package com.example.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "orderitem")
public class OrderItem {
    @Id
    @Column(name = "orderitemid")
    private int orderitemid;
    
    @Column(name = "orderid")
    private int orderid;
    
    @Column(name = "productid")
    private int productid;
    
    private int qty;
    private double sellingprice;
    
    // Constructors
    public OrderItem() {}
    public OrderItem(int orderitemid, int orderid, int productid, int qty, double sellingprice) {
        this.orderitemid = orderitemid;
        this.orderid = orderid;
        this.productid = productid;
        this.qty = qty;
        this.sellingprice = sellingprice;
    }
    
    // Getters and Setters
    public int getOrderitemid() { return orderitemid; }
    public void setOrderitemid(int orderitemid) { this.orderitemid = orderitemid; }
    public int getOrderid() { return orderid; }
    public void setOrderid(int orderid) { this.orderid = orderid; }
    public int getProductid() { return productid; }
    public void setProductid(int productid) { this.productid = productid; }
    public int getQty() { return qty; }
    public void setQty(int qty) { this.qty = qty; }
    public double getSellingprice() { return sellingprice; }
    public void setSellingprice(double sellingprice) { this.sellingprice = sellingprice; }
    
    @Override
    public String toString() {
        return String.format("OrderItem [ID=%d, OrderID=%d, ProductID=%d, Qty=%d, Price=%.2f]", 
            orderitemid, orderid, productid, qty, sellingprice);
    }
}
