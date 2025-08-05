package com.mahindra.dealermanagement.entity;

import com.mahindra.dealermanagement.common.enums.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "enquiry_vehicle_details")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class EnquiryVehicleDetail extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "detail_id")
    private Long detailId;

    @Column(name = "enquiry_id", nullable = false)
    private Long enquiryId;

    @Size(max = 20)
    @Column(name = "model_code")
    private String modelCode;

    @Size(max = 100)
    @Column(name = "model_offered")
    private String modelOffered;

    @Enumerated(EnumType.STRING)
    @Column(name = "vehicle_category")
    private VehicleCategory vehicleCategory;

    @Size(max = 50)
    @Column(name = "platform")
    private String platform;

    @Enumerated(EnumType.STRING)
    @Column(name = "gear_box")
    @Builder.Default
    private GearBox gearBox = GearBox.MANUAL;

    @Enumerated(EnumType.STRING)
    @Column(name = "cabin")
    private CabinType cabin;

    @Size(max = 20)
    @Column(name = "wheelbase")
    private String wheelbase;

    @Enumerated(EnumType.STRING)
    @Column(name = "suspension")
    @Builder.Default
    private SuspensionType suspension = SuspensionType.LEAF_SPRING;

    @Size(max = 50)
    @Column(name = "load_body_type")
    private String loadBodyType;

    @Enumerated(EnumType.STRING)
    @Column(name = "hvac")
    @Builder.Default
    private HVACType hvac = HVACType.NON_AC;

    @Enumerated(EnumType.STRING)
    @Column(name = "abs")
    @Builder.Default
    private ABSType abs = ABSType.WITHOUT_ABS;

    @Size(max = 50)
    @Column(name = "tyre")
    private String tyre;

    @Size(max = 30)
    @Column(name = "colour")
    private String colour;

    @Column(name = "seating_capacity")
    private Integer seatingCapacity;

    @Size(max = 50)
    @Column(name = "sitting_layout")
    private String sittingLayout;

    @Enumerated(EnumType.STRING)
    @Column(name = "steering")
    @Builder.Default
    private SteeringType steering = SteeringType.MANUAL_STEERING;

    @Enumerated(EnumType.STRING)
    @Column(name = "speed_governor")
    @Builder.Default
    private YesNo speedGovernor = YesNo.NO;

    @Enumerated(EnumType.STRING)
    @Column(name = "emission_norms")
    @Builder.Default
    private EmissionNorms emissionNorms = EmissionNorms.BS6;

    @Enumerated(EnumType.STRING)
    @Column(name = "gps")
    @Builder.Default
    private YesNo gps = YesNo.NO;

    @Column(name = "vehicle_length", precision = 5, scale = 2)
    private BigDecimal vehicleLength;

    @Column(name = "quantity_required")
    @Builder.Default
    private Integer quantityRequired = 1;

    @Column(name = "expected_price", precision = 12, scale = 2)
    private BigDecimal expectedPrice;

    @Size(max = 50)
    @Column(name = "delivery_timeline")
    private String deliveryTimeline;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "enquiry_id", insertable = false, updatable = false)
    private Enquiry enquiry;
}