package com.mahindra.dealermanagement.entity;

import com.mahindra.dealermanagement.common.enums.VehicleCategory;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

@Entity
@Table(name = "vehicle_models")
public class VehicleModel extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "model_id")
    private Long modelId;

    @NotBlank
    @Size(max = 20)
    @Column(name = "model_code", unique = true, nullable = false)
    private String modelCode;

    @NotBlank
    @Size(max = 100)
    @Column(name = "model_name", nullable = false)
    private String modelName;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "vehicle_category", nullable = false)
    private VehicleCategory vehicleCategory;

    @Size(max = 50)
    @Column(name = "platform")
    private String platform;

    @Size(max = 20)
    @Column(name = "wheelbase")
    private String wheelbase;

    @Column(name = "gross_vehicle_weight", precision = 8, scale = 2)
    private BigDecimal grossVehicleWeight;

    @Column(name = "payload_capacity", precision = 8, scale = 2)
    private BigDecimal payloadCapacity;

    // Default constructor
    public VehicleModel() {}

    // Constructor with essential parameters
    public VehicleModel(String modelCode, String modelName, VehicleCategory vehicleCategory) {
        this.modelCode = modelCode;
        this.modelName = modelName;
        this.vehicleCategory = vehicleCategory;
    }

    // Getters and Setters
    public Long getModelId() {
        return modelId;
    }

    public void setModelId(Long modelId) {
        this.modelId = modelId;
    }

    public String getModelCode() {
        return modelCode;
    }

    public void setModelCode(String modelCode) {
        this.modelCode = modelCode;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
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

    public String getWheelbase() {
        return wheelbase;
    }

    public void setWheelbase(String wheelbase) {
        this.wheelbase = wheelbase;
    }

    public BigDecimal getGrossVehicleWeight() {
        return grossVehicleWeight;
    }

    public void setGrossVehicleWeight(BigDecimal grossVehicleWeight) {
        this.grossVehicleWeight = grossVehicleWeight;
    }

    public BigDecimal getPayloadCapacity() {
        return payloadCapacity;
    }

    public void setPayloadCapacity(BigDecimal payloadCapacity) {
        this.payloadCapacity = payloadCapacity;
    }
}