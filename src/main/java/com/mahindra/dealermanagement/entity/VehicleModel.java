package com.mahindra.dealermanagement.entity;

import com.mahindra.dealermanagement.common.enums.VehicleCategory;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.math.BigDecimal;

@Entity
@Table(name = "vehicle_models")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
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
}