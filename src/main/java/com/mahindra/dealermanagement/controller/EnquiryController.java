package com.mahindra.dealermanagement.controller;

import com.mahindra.dealermanagement.dto.request.EnquiryCreateRequest;
import com.mahindra.dealermanagement.dto.response.ApiResponse;
import com.mahindra.dealermanagement.dto.response.EnquiryResponse;
import com.mahindra.dealermanagement.service.EnquiryService;
import com.mahindra.dealermanagement.common.enums.EnquiryStage;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enquiries")
@Tag(name = "Enquiry Management", description = "APIs for managing vehicle enquiries")
public class EnquiryController {

    private final EnquiryService enquiryService;

    public EnquiryController(EnquiryService enquiryService) {
        this.enquiryService = enquiryService;
    }

    @PostMapping
    @Operation(summary = "Create new enquiry", description = "Create a new vehicle enquiry with customer and vehicle details")
    public ResponseEntity<ApiResponse<EnquiryResponse>> createEnquiry(
            @Valid @RequestBody EnquiryCreateRequest request) {
        try {
            System.out.println("Creating new enquiry for customer: " + request.getCustomerId());
            EnquiryResponse response = enquiryService.createEnquiry(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(ApiResponse.success("Enquiry created successfully", response));
        } catch (Exception e) {
            System.err.println("Error creating enquiry: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Failed to create enquiry", e.getMessage()));
        }
    }

    @GetMapping("/{enquiryId}")
    @Operation(summary = "Get enquiry by ID", description = "Retrieve enquiry details by enquiry ID")
    public ResponseEntity<ApiResponse<EnquiryResponse>> getEnquiryById(
            @Parameter(description = "Enquiry ID") @PathVariable Long enquiryId) {
        try {
            EnquiryResponse response = enquiryService.getEnquiryById(enquiryId);
            return ResponseEntity.ok(ApiResponse.success(response));
        } catch (Exception e) {
            log.error("Error retrieving enquiry {}: {}", enquiryId, e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Enquiry not found", e.getMessage()));
        }
    }

    @GetMapping("/number/{enquiryNo}")
    @Operation(summary = "Get enquiry by number", description = "Retrieve enquiry details by enquiry number")
    public ResponseEntity<ApiResponse<EnquiryResponse>> getEnquiryByNumber(
            @Parameter(description = "Enquiry Number") @PathVariable String enquiryNo) {
        try {
            EnquiryResponse response = enquiryService.getEnquiryByEnquiryNo(enquiryNo);
            return ResponseEntity.ok(ApiResponse.success(response));
        } catch (Exception e) {
            log.error("Error retrieving enquiry {}: {}", enquiryNo, e.getMessage());
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(ApiResponse.error("Enquiry not found", e.getMessage()));
        }
    }

    @GetMapping
    @Operation(summary = "Get all enquiries", description = "Retrieve paginated list of all enquiries")
    public ResponseEntity<ApiResponse<Page<EnquiryResponse>>> getAllEnquiries(
            @PageableDefault(size = 20) Pageable pageable) {
        try {
            Page<EnquiryResponse> responses = enquiryService.getAllEnquiries(pageable);
            return ResponseEntity.ok(ApiResponse.success(responses));
        } catch (Exception e) {
            log.error("Error retrieving enquiries: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve enquiries", e.getMessage()));
        }
    }

    @GetMapping("/customer/{customerId}")
    @Operation(summary = "Get enquiries by customer", description = "Retrieve all enquiries for a specific customer")
    public ResponseEntity<ApiResponse<List<EnquiryResponse>>> getEnquiriesByCustomer(
            @Parameter(description = "Customer ID") @PathVariable String customerId) {
        try {
            List<EnquiryResponse> responses = enquiryService.getEnquiriesByCustomer(customerId);
            return ResponseEntity.ok(ApiResponse.success(responses));
        } catch (Exception e) {
            log.error("Error retrieving enquiries for customer {}: {}", customerId, e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve customer enquiries", e.getMessage()));
        }
    }

    @GetMapping("/stage/{stage}")
    @Operation(summary = "Get enquiries by stage", description = "Retrieve enquiries filtered by enquiry stage")
    public ResponseEntity<ApiResponse<Page<EnquiryResponse>>> getEnquiriesByStage(
            @Parameter(description = "Enquiry Stage") @PathVariable EnquiryStage stage,
            @PageableDefault(size = 20) Pageable pageable) {
        try {
            Page<EnquiryResponse> responses = enquiryService.getEnquiriesByStage(stage, pageable);
            return ResponseEntity.ok(ApiResponse.success(responses));
        } catch (Exception e) {
            log.error("Error retrieving enquiries for stage {}: {}", stage, e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to retrieve enquiries by stage", e.getMessage()));
        }
    }

    @PutMapping("/{enquiryId}/stage/{stage}")
    @Operation(summary = "Update enquiry stage", description = "Update the stage of an enquiry")
    public ResponseEntity<ApiResponse<EnquiryResponse>> updateEnquiryStage(
            @Parameter(description = "Enquiry ID") @PathVariable Long enquiryId,
            @Parameter(description = "New Enquiry Stage") @PathVariable EnquiryStage stage) {
        try {
            EnquiryResponse response = enquiryService.updateEnquiryStage(enquiryId, stage);
            return ResponseEntity.ok(ApiResponse.success("Enquiry stage updated successfully", response));
        } catch (Exception e) {
            log.error("Error updating enquiry {} stage: {}", enquiryId, e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Failed to update enquiry stage", e.getMessage()));
        }
    }

    @DeleteMapping("/{enquiryId}")
    @Operation(summary = "Delete enquiry", description = "Soft delete an enquiry")
    public ResponseEntity<ApiResponse<Void>> deleteEnquiry(
            @Parameter(description = "Enquiry ID") @PathVariable Long enquiryId) {
        try {
            enquiryService.deleteEnquiry(enquiryId);
            return ResponseEntity.ok(ApiResponse.success("Enquiry deleted successfully", null));
        } catch (Exception e) {
            log.error("Error deleting enquiry {}: {}", enquiryId, e.getMessage());
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(ApiResponse.error("Failed to delete enquiry", e.getMessage()));
        }
    }

    @GetMapping("/search")
    @Operation(summary = "Search enquiries", description = "Search enquiries by various criteria")
    public ResponseEntity<ApiResponse<Page<EnquiryResponse>>> searchEnquiries(
            @Parameter(description = "Search term") @RequestParam String q,
            @PageableDefault(size = 20) Pageable pageable) {
        try {
            Page<EnquiryResponse> responses = enquiryService.searchEnquiries(q, pageable);
            return ResponseEntity.ok(ApiResponse.success(responses));
        } catch (Exception e) {
            log.error("Error searching enquiries: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(ApiResponse.error("Failed to search enquiries", e.getMessage()));
        }
    }
}