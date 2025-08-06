package com.mahindra.dealermanagement.entity;

import com.mahindra.dealermanagement.common.enums.CustomerCategory;
import com.mahindra.dealermanagement.common.enums.CustomerType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "customers")
public class Customer extends BaseEntity {

    @Id
    @Size(max = 20)
    @Column(name = "customer_id")
    private String customerId;

    @NotBlank
    @Size(max = 100)
    @Column(name = "customer_name", nullable = false)
    private String customerName;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "customer_type", nullable = false)
    private CustomerType customerType;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "customer_category", nullable = false)
    private CustomerCategory customerCategory;

    @NotBlank
    @Size(max = 15)
    @Column(name = "contact_no", nullable = false)
    private String contactNo;

    @Email
    @Size(max = 100)
    @Column(name = "email_id")
    private String emailId;

    @Column(name = "address", columnDefinition = "TEXT")
    private String address;

    @Size(max = 50)
    @Column(name = "city")
    private String city;

    @Size(max = 50)
    @Column(name = "state")
    private String state;

    @Size(max = 10)
    @Column(name = "pincode")
    private String pincode;

    @Size(max = 15)
    @Column(name = "gstin")
    private String gstin;

    @Size(max = 10)
    @Column(name = "pan_number")
    private String panNumber;

    // Default constructor
    public Customer() {}

    // Constructor with essential parameters
    public Customer(String customerId, String customerName, CustomerType customerType, 
                   CustomerCategory customerCategory, String contactNo) {
        this.customerId = customerId;
        this.customerName = customerName;
        this.customerType = customerType;
        this.customerCategory = customerCategory;
        this.contactNo = contactNo;
    }

    // Getters and Setters
    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public CustomerType getCustomerType() {
        return customerType;
    }

    public void setCustomerType(CustomerType customerType) {
        this.customerType = customerType;
    }

    public CustomerCategory getCustomerCategory() {
        return customerCategory;
    }

    public void setCustomerCategory(CustomerCategory customerCategory) {
        this.customerCategory = customerCategory;
    }

    public String getContactNo() {
        return contactNo;
    }

    public void setContactNo(String contactNo) {
        this.contactNo = contactNo;
    }

    public String getEmailId() {
        return emailId;
    }

    public void setEmailId(String emailId) {
        this.emailId = emailId;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public String getState() {
        return state;
    }

    public void setState(String state) {
        this.state = state;
    }

    public String getPincode() {
        return pincode;
    }

    public void setPincode(String pincode) {
        this.pincode = pincode;
    }

    public String getGstin() {
        return gstin;
    }

    public void setGstin(String gstin) {
        this.gstin = gstin;
    }

    public String getPanNumber() {
        return panNumber;
    }

    public void setPanNumber(String panNumber) {
        this.panNumber = panNumber;
    }
}