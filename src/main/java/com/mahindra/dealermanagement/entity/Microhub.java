package com.mahindra.dealermanagement.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "microhubs")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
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
}