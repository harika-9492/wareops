package com.example.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "customer")
public class Customer {
    @Id
    @Column(name = "customerid")
    private int customerid;
    
    private String name;
    private String phone;
    private String city;
    private String customertype;
    
    // Constructors
    public Customer() {}
    public Customer(int customerid, String name, String phone, String city, String customertype) {
        this.customerid = customerid;
        this.name = name;
        this.phone = phone;
        this.city = city;
        this.customertype = customertype;
    }
    
    // Getters and Setters
    public int getCustomerid() { return customerid; }
    public void setCustomerid(int customerid) { this.customerid = customerid; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }
    public String getCity() { return city; }
    public void setCity(String city) { this.city = city; }
    public String getCustomertype() { return customertype; }
    public void setCustomertype(String customertype) { this.customertype = customertype; }
    
    @Override
    public String toString() {
        return String.format("Customer [ID=%d, Name=%s, Phone=%s, City=%s, Type=%s]", 
            customerid, name, phone, city, customertype);
    }
}