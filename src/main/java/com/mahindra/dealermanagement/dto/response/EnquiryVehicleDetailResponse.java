package com.mahindra.dealermanagement.dto.response;

import com.mahindra.dealermanagement.common.enums.*;
import lombok.Data;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
public class EnquiryVehicleDetailResponse {

    private Long detailId;
    private Long enquiryId;
    private String modelCode;
    private String modelOffered;
    private VehicleCategory vehicleCategory;
    private String platform;
    private GearBox gearBox;
    private CabinType cabin;
    private String wheelbase;
    private SuspensionType suspension;
    private String loadBodyType;
    private HVACType hvac;
    private ABSType abs;
    private String tyre;
    private String colour;
    private Integer seatingCapacity;
    private String sittingLayout;
    private SteeringType steering;
    private YesNo speedGovernor;
    private EmissionNorms emissionNorms;
    private YesNo gps;
    private BigDecimal vehicleLength;
    private Integer quantityRequired;
    private BigDecimal expectedPrice;
    private String deliveryTimeline;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}