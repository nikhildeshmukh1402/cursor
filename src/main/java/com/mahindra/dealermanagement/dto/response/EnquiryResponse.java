package com.mahindra.dealermanagement.dto.response;

import com.mahindra.dealermanagement.common.enums.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

@Data
public class EnquiryResponse {

    private Long enquiryId;
    private String enquiryNo;
    private String prospectNo;
    private LocalDate enquiryDate;
    private LocalDate prospectDate;
    private String customerId;
    private Long userId;
    private Long microhubId;
    private EnquiryStage enquiryStage;
    private SourceOfEnquiry sourceOfEnquiry;
    private Segment segment;
    private String exchangeVehicleInfo;
    private Boolean multipleContacts;
    private Priority priority;
    private LocalDate expectedClosureDate;
    private String remarks;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    // Nested objects
    private CustomerResponse customer;
    private UserResponse user;
    private MicrohubResponse microhub;
    private List<EnquiryVehicleDetailResponse> vehicleDetails;
}