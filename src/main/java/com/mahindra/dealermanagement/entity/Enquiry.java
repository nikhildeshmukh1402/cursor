package com.mahindra.dealermanagement.entity;

import com.mahindra.dealermanagement.common.enums.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.*;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "enquiries")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Enquiry extends BaseEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "enquiry_id")
    private Long enquiryId;

    @NotBlank
    @Size(max = 20)
    @Column(name = "enquiry_no", unique = true, nullable = false)
    private String enquiryNo;

    @Size(max = 20)
    @Column(name = "prospect_no")
    private String prospectNo;

    @NotNull
    @Column(name = "enquiry_date", nullable = false)
    private LocalDate enquiryDate;

    @Column(name = "prospect_date")
    private LocalDate prospectDate;

    @NotBlank
    @Size(max = 20)
    @Column(name = "customer_id", nullable = false)
    private String customerId;

    @NotNull
    @Column(name = "user_id", nullable = false)
    private Long userId;

    @Column(name = "microhub_id")
    private Long microhubId;

    @Enumerated(EnumType.STRING)
    @Column(name = "enquiry_stage")
    @Builder.Default
    private EnquiryStage enquiryStage = EnquiryStage.PROSPECT;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "source_of_enquiry", nullable = false)
    private SourceOfEnquiry sourceOfEnquiry;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "segment", nullable = false)
    private Segment segment;

    @Column(name = "exchange_vehicle_info", columnDefinition = "TEXT")
    private String exchangeVehicleInfo;

    @Column(name = "multiple_contacts")
    @Builder.Default
    private Boolean multipleContacts = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority")
    @Builder.Default
    private Priority priority = Priority.MEDIUM;

    @Column(name = "expected_closure_date")
    private LocalDate expectedClosureDate;

    @Column(name = "remarks", columnDefinition = "TEXT")
    private String remarks;

    // Relationships
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "customer_id", insertable = false, updatable = false)
    private Customer customer;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", insertable = false, updatable = false)
    private User user;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "microhub_id", insertable = false, updatable = false)
    private Microhub microhub;

    @OneToMany(mappedBy = "enquiry", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<EnquiryVehicleDetail> vehicleDetails;
}