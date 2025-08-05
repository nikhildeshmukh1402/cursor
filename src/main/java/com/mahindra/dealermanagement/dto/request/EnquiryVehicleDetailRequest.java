package com.mahindra.dealermanagement.dto.request;

import com.mahindra.dealermanagement.common.enums.*;
import jakarta.validation.constraints.Size;
import lombok.Data;

import java.math.BigDecimal;

@Data
public class EnquiryVehicleDetailRequest {

    @Size(max = 20)
    private String modelCode;

    @Size(max = 100)
    private String modelOffered;

    private VehicleCategory vehicleCategory;

    @Size(max = 50)
    private String platform;

    private GearBox gearBox = GearBox.MANUAL;

    private CabinType cabin;

    @Size(max = 20)
    private String wheelbase;

    private SuspensionType suspension = SuspensionType.LEAF_SPRING;

    @Size(max = 50)
    private String loadBodyType;

    private HVACType hvac = HVACType.NON_AC;

    private ABSType abs = ABSType.WITHOUT_ABS;

    @Size(max = 50)
    private String tyre;

    @Size(max = 30)
    private String colour;

    private Integer seatingCapacity;

    @Size(max = 50)
    private String sittingLayout;

    private SteeringType steering = SteeringType.MANUAL_STEERING;

    private YesNo speedGovernor = YesNo.NO;

    private EmissionNorms emissionNorms = EmissionNorms.BS6;

    private YesNo gps = YesNo.NO;

    private BigDecimal vehicleLength;

    private Integer quantityRequired = 1;

    private BigDecimal expectedPrice;

    @Size(max = 50)
    private String deliveryTimeline;
}