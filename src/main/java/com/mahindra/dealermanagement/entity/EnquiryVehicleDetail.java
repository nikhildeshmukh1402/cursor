package com.mahindra.dealermanagement.entity;

import com.mahindra.dealermanagement.common.enums.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Entity
@Table(name = "enquiry_vehicle_details")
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
    private GearBox gearBox = GearBox.MANUAL;

    @Enumerated(EnumType.STRING)
    @Column(name = "cabin")
    private CabinType cabin;

    @Size(max = 20)
    @Column(name = "wheelbase")
    private String wheelbase;

    @Enumerated(EnumType.STRING)
    @Column(name = "suspension")
    private SuspensionType suspension = SuspensionType.LEAF_SPRING;

    @Size(max = 50)
    @Column(name = "load_body_type")
    private String loadBodyType;

    @Enumerated(EnumType.STRING)
    @Column(name = "hvac")
    private HVACType hvac = HVACType.NON_AC;

    @Enumerated(EnumType.STRING)
    @Column(name = "abs")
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
    private SteeringType steering = SteeringType.MANUAL_STEERING;

    @Enumerated(EnumType.STRING)
    @Column(name = "speed_governor")
    private YesNo speedGovernor = YesNo.NO;

    @Enumerated(EnumType.STRING)
    @Column(name = "emission_norms")
    private EmissionNorms emissionNorms = EmissionNorms.BS6;

    @Enumerated(EnumType.STRING)
    @Column(name = "gps")
    private YesNo gps = YesNo.NO;

    @Column(name = "vehicle_length", precision = 5, scale = 2)
    private BigDecimal vehicleLength;

    @Column(name = "quantity_required")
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

    // Default constructor
    public EnquiryVehicleDetail() {}

    // Constructor with essential parameters
    public EnquiryVehicleDetail(Long enquiryId, String modelCode, VehicleCategory vehicleCategory) {
        this.enquiryId = enquiryId;
        this.modelCode = modelCode;
        this.vehicleCategory = vehicleCategory;
        this.gearBox = GearBox.MANUAL;
        this.suspension = SuspensionType.LEAF_SPRING;
        this.hvac = HVACType.NON_AC;
        this.abs = ABSType.WITHOUT_ABS;
        this.steering = SteeringType.MANUAL_STEERING;
        this.speedGovernor = YesNo.NO;
        this.emissionNorms = EmissionNorms.BS6;
        this.gps = YesNo.NO;
        this.quantityRequired = 1;
    }

    // Getters and Setters
    public Long getDetailId() {
        return detailId;
    }

    public void setDetailId(Long detailId) {
        this.detailId = detailId;
    }

    public Long getEnquiryId() {
        return enquiryId;
    }

    public void setEnquiryId(Long enquiryId) {
        this.enquiryId = enquiryId;
    }

    public String getModelCode() {
        return modelCode;
    }

    public void setModelCode(String modelCode) {
        this.modelCode = modelCode;
    }

    public String getModelOffered() {
        return modelOffered;
    }

    public void setModelOffered(String modelOffered) {
        this.modelOffered = modelOffered;
    }

    public VehicleCategory getVehicleCategory() {
        return vehicleCategory;
    }

    public void setVehicleCategory(VehicleCategory vehicleCategory) {
        this.vehicleCategory = vehicleCategory;
    }

    public String getPlatform() {
        return platform;
    }

    public void setPlatform(String platform) {
        this.platform = platform;
    }

    public GearBox getGearBox() {
        return gearBox;
    }

    public void setGearBox(GearBox gearBox) {
        this.gearBox = gearBox;
    }

    public CabinType getCabin() {
        return cabin;
    }

    public void setCabin(CabinType cabin) {
        this.cabin = cabin;
    }

    public String getWheelbase() {
        return wheelbase;
    }

    public void setWheelbase(String wheelbase) {
        this.wheelbase = wheelbase;
    }

    public SuspensionType getSuspension() {
        return suspension;
    }

    public void setSuspension(SuspensionType suspension) {
        this.suspension = suspension;
    }

    public String getLoadBodyType() {
        return loadBodyType;
    }

    public void setLoadBodyType(String loadBodyType) {
        this.loadBodyType = loadBodyType;
    }

    public HVACType getHvac() {
        return hvac;
    }

    public void setHvac(HVACType hvac) {
        this.hvac = hvac;
    }

    public ABSType getAbs() {
        return abs;
    }

    public void setAbs(ABSType abs) {
        this.abs = abs;
    }

    public String getTyre() {
        return tyre;
    }

    public void setTyre(String tyre) {
        this.tyre = tyre;
    }

    public String getColour() {
        return colour;
    }

    public void setColour(String colour) {
        this.colour = colour;
    }

    public Integer getSeatingCapacity() {
        return seatingCapacity;
    }

    public void setSeatingCapacity(Integer seatingCapacity) {
        this.seatingCapacity = seatingCapacity;
    }

    public String getSittingLayout() {
        return sittingLayout;
    }

    public void setSittingLayout(String sittingLayout) {
        this.sittingLayout = sittingLayout;
    }

    public SteeringType getSteering() {
        return steering;
    }

    public void setSteering(SteeringType steering) {
        this.steering = steering;
    }

    public YesNo getSpeedGovernor() {
        return speedGovernor;
    }

    public void setSpeedGovernor(YesNo speedGovernor) {
        this.speedGovernor = speedGovernor;
    }

    public EmissionNorms getEmissionNorms() {
        return emissionNorms;
    }

    public void setEmissionNorms(EmissionNorms emissionNorms) {
        this.emissionNorms = emissionNorms;
    }

    public YesNo getGps() {
        return gps;
    }

    public void setGps(YesNo gps) {
        this.gps = gps;
    }

    public BigDecimal getVehicleLength() {
        return vehicleLength;
    }

    public void setVehicleLength(BigDecimal vehicleLength) {
        this.vehicleLength = vehicleLength;
    }

    public Integer getQuantityRequired() {
        return quantityRequired;
    }

    public void setQuantityRequired(Integer quantityRequired) {
        this.quantityRequired = quantityRequired;
    }

    public BigDecimal getExpectedPrice() {
        return expectedPrice;
    }

    public void setExpectedPrice(BigDecimal expectedPrice) {
        this.expectedPrice = expectedPrice;
    }

    public String getDeliveryTimeline() {
        return deliveryTimeline;
    }

    public void setDeliveryTimeline(String deliveryTimeline) {
        this.deliveryTimeline = deliveryTimeline;
    }

    public Enquiry getEnquiry() {
        return enquiry;
    }

    public void setEnquiry(Enquiry enquiry) {
        this.enquiry = enquiry;
    }
}