package com.mahindra.dealermanagement.dto.request;

import com.mahindra.dealermanagement.common.enums.CustomerCategory;
import com.mahindra.dealermanagement.common.enums.CustomerType;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class CustomerCreateRequest {

    @NotBlank
    @Size(max = 20)
    private String customerId;

    @NotBlank
    @Size(max = 100)
    private String customerName;

    @NotNull
    private CustomerType customerType;

    @NotNull
    private CustomerCategory customerCategory;

    @NotBlank
    @Size(max = 15)
    private String contactNo;

    @Email
    @Size(max = 100)
    private String emailId;

    private String address;

    @Size(max = 50)
    private String city;

    @Size(max = 50)
    private String state;

    @Size(max = 10)
    private String pincode;

    @Size(max = 15)
    private String gstin;

    @Size(max = 10)
    private String panNumber;
}