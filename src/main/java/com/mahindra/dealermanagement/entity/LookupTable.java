package com.mahindra.dealermanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "lookup_tables")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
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
    @Builder.Default
    private Integer displayOrder = 0;
}