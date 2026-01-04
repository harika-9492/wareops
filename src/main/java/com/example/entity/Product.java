package com.example.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "product")
public class Product {
    @Id
    @Column(name = "productid")
    private int productid;
    
    private String sku;
    private String name;
    private String category;
    private double unitprice;
    private int reorderlevel;
    private String status;
    
    // Constructors
    public Product() {}
    public Product(int productid, String sku, String name, String category, double unitprice, int reorderlevel, String status) {
        this.productid = productid;
        this.sku = sku;
        this.name = name;
        this.category = category;
        this.unitprice = unitprice;
        this.reorderlevel = reorderlevel;
        this.status = status;
    }
    
    // Getters and Setters
    public int getProductid() { return productid; }
    public void setProductid(int productid) { this.productid = productid; }
    public String getSku() { return sku; }
    public void setSku(String sku) { this.sku = sku; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getCategory() { return category; }
    public void setCategory(String category) { this.category = category; }
    public double getUnitprice() { return unitprice; }
    public void setUnitprice(double unitprice) { this.unitprice = unitprice; }
    public int getReorderlevel() { return reorderlevel; }
    public void setReorderlevel(int reorderlevel) { this.reorderlevel = reorderlevel; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    
    @Override
    public String toString() {
        return String.format("Product [ID=%d, SKU=%s, Name=%s, Category=%s, Price=%.2f, Reorder=%d, Status=%s]", 
            productid, sku, name, category, unitprice, reorderlevel, status);
    }
}

