package com.mahindra.dealermanagement.dto.request;

import com.mahindra.dealermanagement.common.enums.CustomerCategory;
import com.mahindra.dealermanagement.common.enums.CustomerType;
import jakarta.validation.constraints.*;

public class CustomerCreateRequest {

    @NotBlank(message = "Customer ID is required")
    @Size(max = 20, message = "Customer ID must be at most 20 characters")
    private String customerId;

    @NotBlank(message = "Customer name is required")
    @Size(max = 100, message = "Customer name must be at most 100 characters")
    private String customerName;

    @NotNull(message = "Customer type is required")
    private CustomerType customerType;

    @NotNull(message = "Customer category is required")
    private CustomerCategory customerCategory;

    @NotBlank(message = "Contact number is required")
    @Size(max = 15, message = "Contact number must be at most 15 characters")
    private String contactNo;

    @Email(message = "Email should be valid")
    @Size(max = 100, message = "Email must be at most 100 characters")
    private String emailId;

    private String address;

    @Size(max = 50, message = "City must be at most 50 characters")
    private String city;

    @Size(max = 50, message = "State must be at most 50 characters")
    private String state;

    @Size(max = 10, message = "Pincode must be at most 10 characters")
    private String pincode;

    @Size(max = 15, message = "GSTIN must be at most 15 characters")
    private String gstin;

    @Size(max = 10, message = "PAN number must be at most 10 characters")
    private String panNumber;

    // Default constructor
    public CustomerCreateRequest() {}

    // Constructor with essential parameters
    public CustomerCreateRequest(String customerId, String customerName, CustomerType customerType, 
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