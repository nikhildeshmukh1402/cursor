package com.mahindra.dealermanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Entity
@Table(name = "lookup_tables")
public class LookupTable extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @NotBlank
    @Size(max = 50)
    @Column(name = "category", nullable = false)
    private String category;

    @NotBlank
    @Size(max = 100)
    @Column(name = "value", nullable = false)
    private String value;

    @Column(name = "display_order")
    private Integer displayOrder = 0;

    // Default constructor
    public LookupTable() {}

    // Constructor with essential parameters
    public LookupTable(String category, String value, Integer displayOrder) {
        this.category = category;
        this.value = value;
        this.displayOrder = displayOrder != null ? displayOrder : 0;
    }

    // Getters and Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }

    public Integer getDisplayOrder() {
        return displayOrder;
    }

    public void setDisplayOrder(Integer displayOrder) {
        this.displayOrder = displayOrder;
    }
}