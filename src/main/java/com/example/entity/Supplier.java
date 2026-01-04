package com.example.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

//2. Supplier.java
@Entity
@Table(name = "supplier")
public class Supplier {
 @Id
 @Column(name = "supplierid")
 private int supplierid;
 
 private String name;
 private String gstnumber;
 private String phone;
 private String city;
 private String status;
 
 // Constructors
 public Supplier() {}
 public Supplier(int supplierid, String name, String gstnumber, String phone, String city, String status) {
     this.supplierid = supplierid;
     this.name = name;
     this.gstnumber = gstnumber;
     this.phone = phone;
     this.city = city;
     this.status = status;
 }
 
 // Getters and Setters
 public int getSupplierid() { return supplierid; }
 public void setSupplierid(int supplierid) { this.supplierid = supplierid; }
 public String getName() { return name; }
 public void setName(String name) { this.name = name; }
 public String getGstnumber() { return gstnumber; }
 public void setGstnumber(String gstnumber) { this.gstnumber = gstnumber; }
 public String getPhone() { return phone; }
 public void setPhone(String phone) { this.phone = phone; }
 public String getCity() { return city; }
 public void setCity(String city) { this.city = city; }
 public String getStatus() { return status; }
 public void setStatus(String status) { this.status = status; }
 
 @Override
 public String toString() {
     return String.format("Supplier [ID=%d, Name=%s, GST=%s, Phone=%s, City=%s, Status=%s]", 
         supplierid, name, gstnumber, phone, city, status);
 }
}