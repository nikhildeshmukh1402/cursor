package com.mahindra.dealermanagement.entity;

import com.mahindra.dealermanagement.common.enums.*;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "enquiries")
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
    private Boolean multipleContacts = false;

    @Enumerated(EnumType.STRING)
    @Column(name = "priority")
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

    // Default constructor
    public Enquiry() {}

    // Constructor with essential parameters
    public Enquiry(String enquiryNo, LocalDate enquiryDate, String customerId, Long userId, 
                   SourceOfEnquiry sourceOfEnquiry, Segment segment) {
        this.enquiryNo = enquiryNo;
        this.enquiryDate = enquiryDate;
        this.customerId = customerId;
        this.userId = userId;
        this.sourceOfEnquiry = sourceOfEnquiry;
        this.segment = segment;
        this.enquiryStage = EnquiryStage.PROSPECT;
        this.multipleContacts = false;
        this.priority = Priority.MEDIUM;
    }

    // Getters and Setters
    public Long getEnquiryId() {
        return enquiryId;
    }

    public void setEnquiryId(Long enquiryId) {
        this.enquiryId = enquiryId;
    }

    public String getEnquiryNo() {
        return enquiryNo;
    }

    public void setEnquiryNo(String enquiryNo) {
        this.enquiryNo = enquiryNo;
    }

    public String getProspectNo() {
        return prospectNo;
    }

    public void setProspectNo(String prospectNo) {
        this.prospectNo = prospectNo;
    }

    public LocalDate getEnquiryDate() {
        return enquiryDate;
    }

    public void setEnquiryDate(LocalDate enquiryDate) {
        this.enquiryDate = enquiryDate;
    }

    public LocalDate getProspectDate() {
        return prospectDate;
    }

    public void setProspectDate(LocalDate prospectDate) {
        this.prospectDate = prospectDate;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }

    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getMicrohubId() {
        return microhubId;
    }

    public void setMicrohubId(Long microhubId) {
        this.microhubId = microhubId;
    }

    public EnquiryStage getEnquiryStage() {
        return enquiryStage;
    }

    public void setEnquiryStage(EnquiryStage enquiryStage) {
        this.enquiryStage = enquiryStage;
    }

    public SourceOfEnquiry getSourceOfEnquiry() {
        return sourceOfEnquiry;
    }

    public void setSourceOfEnquiry(SourceOfEnquiry sourceOfEnquiry) {
        this.sourceOfEnquiry = sourceOfEnquiry;
    }

    public Segment getSegment() {
        return segment;
    }

    public void setSegment(Segment segment) {
        this.segment = segment;
    }

    public String getExchangeVehicleInfo() {
        return exchangeVehicleInfo;
    }

    public void setExchangeVehicleInfo(String exchangeVehicleInfo) {
        this.exchangeVehicleInfo = exchangeVehicleInfo;
    }

    public Boolean getMultipleContacts() {
        return multipleContacts;
    }

    public void setMultipleContacts(Boolean multipleContacts) {
        this.multipleContacts = multipleContacts;
    }

    public Priority getPriority() {
        return priority;
    }

    public void setPriority(Priority priority) {
        this.priority = priority;
    }

    public LocalDate getExpectedClosureDate() {
        return expectedClosureDate;
    }

    public void setExpectedClosureDate(LocalDate expectedClosureDate) {
        this.expectedClosureDate = expectedClosureDate;
    }

    public String getRemarks() {
        return remarks;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }

    public Microhub getMicrohub() {
        return microhub;
    }

    public void setMicrohub(Microhub microhub) {
        this.microhub = microhub;
    }

    public List<EnquiryVehicleDetail> getVehicleDetails() {
        return vehicleDetails;
    }

    public void setVehicleDetails(List<EnquiryVehicleDetail> vehicleDetails) {
        this.vehicleDetails = vehicleDetails;
    }
}