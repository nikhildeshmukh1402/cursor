package com.mahindra.dealermanagement.dto.response;

import com.mahindra.dealermanagement.common.enums.CustomerCategory;
import com.mahindra.dealermanagement.common.enums.CustomerType;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class CustomerResponse {

    private String customerId;
    private String customerName;
    private CustomerType customerType;
    private CustomerCategory customerCategory;
    private String contactNo;
    private String emailId;
    private String address;
    private String city;
    private String state;
    private String pincode;
    private String gstin;
    private String panNumber;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}