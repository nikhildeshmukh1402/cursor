package com.mahindra.dealermanagement.entity;

import com.mahindra.dealermanagement.common.enums.CustomerCategory;
import com.mahindra.dealermanagement.common.enums.CustomerType;
import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "customers")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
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
}