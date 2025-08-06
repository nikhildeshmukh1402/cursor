package com.mahindra.dealermanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "microhubs")
public class Microhub extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "microhub_id")
    private Long microhubId;

    @NotBlank
    @Size(max = 100)
    @Column(name = "microhub_name", nullable = false)
    private String microhubName;

    @Size(max = 200)
    @Column(name = "location")
    private String location;

    @Size(max = 50)
    @Column(name = "region")
    private String region;

    // Default constructor
    public Microhub() {}

    // Constructor with essential parameters
    public Microhub(String microhubName, String location, String region) {
        this.microhubName = microhubName;
        this.location = location;
        this.region = region;
    }

    // Getters and Setters
    public Long getMicrohubId() {
        return microhubId;
    }

    public void setMicrohubId(Long microhubId) {
        this.microhubId = microhubId;
    }

    public String getMicrohubName() {
        return microhubName;
    }

    public void setMicrohubName(String microhubName) {
        this.microhubName = microhubName;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }
}