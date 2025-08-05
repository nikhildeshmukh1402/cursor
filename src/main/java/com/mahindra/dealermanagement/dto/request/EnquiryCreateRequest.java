package com.mahindra.dealermanagement.dto.request;

import com.mahindra.dealermanagement.common.enums.*;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.time.LocalDate;
import java.util.List;

@Data
public class EnquiryCreateRequest {

    @Size(max = 20)
    private String prospectNo;

    @NotNull
    private LocalDate enquiryDate;

    private LocalDate prospectDate;

    @NotBlank
    @Size(max = 20)
    private String customerId;

    @NotNull
    private Long userId;

    private Long microhubId;

    private EnquiryStage enquiryStage = EnquiryStage.PROSPECT;

    @NotNull
    private SourceOfEnquiry sourceOfEnquiry;

    @NotNull
    private Segment segment;

    private String exchangeVehicleInfo;

    private Boolean multipleContacts = false;

    private Priority priority = Priority.MEDIUM;

    private LocalDate expectedClosureDate;

    private String remarks;

    @Valid
    private List<EnquiryVehicleDetailRequest> vehicleDetails;
}