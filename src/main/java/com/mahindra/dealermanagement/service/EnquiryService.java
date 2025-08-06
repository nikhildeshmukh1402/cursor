package com.mahindra.dealermanagement.service;

import com.mahindra.dealermanagement.dto.request.EnquiryCreateRequest;
import com.mahindra.dealermanagement.dto.response.EnquiryResponse;
import com.mahindra.dealermanagement.entity.Enquiry;
import com.mahindra.dealermanagement.entity.EnquiryVehicleDetail;
import com.mahindra.dealermanagement.repository.EnquiryRepository;
import com.mahindra.dealermanagement.repository.EnquiryVehicleDetailRepository;
import com.mahindra.dealermanagement.common.enums.EnquiryStage;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class EnquiryService {

    private final EnquiryRepository enquiryRepository;
    private final EnquiryVehicleDetailRepository vehicleDetailRepository;
    private final CustomerService customerService;
    private final UserService userService;
    private final MicrohubService microhubService;

    public EnquiryService(EnquiryRepository enquiryRepository, 
                         EnquiryVehicleDetailRepository vehicleDetailRepository,
                         CustomerService customerService, 
                         UserService userService, 
                         MicrohubService microhubService) {
        this.enquiryRepository = enquiryRepository;
        this.vehicleDetailRepository = vehicleDetailRepository;
        this.customerService = customerService;
        this.userService = userService;
        this.microhubService = microhubService;
    }

    public EnquiryResponse createEnquiry(EnquiryCreateRequest request) {
        System.out.println("Creating enquiry for customer: " + request.getCustomerId());
        
        // Validate dependencies
        customerService.validateCustomerExists(request.getCustomerId());
        userService.validateUserExists(request.getUserId());
        if (request.getMicrohubId() != null) {
            microhubService.validateMicrohubExists(request.getMicrohubId());
        }

        // Create enquiry entity
        Enquiry enquiry = new Enquiry();
        enquiry.setEnquiryNo(generateEnquiryNumber());
        enquiry.setProspectNo(request.getProspectNo() != null ? request.getProspectNo() : generateProspectNumber());
        enquiry.setEnquiryDate(request.getEnquiryDate());
        enquiry.setProspectDate(request.getProspectDate());
        enquiry.setCustomerId(request.getCustomerId());
        enquiry.setUserId(request.getUserId());
        enquiry.setMicrohubId(request.getMicrohubId());
        enquiry.setEnquiryStage(request.getEnquiryStage());
        enquiry.setSourceOfEnquiry(request.getSourceOfEnquiry());
        enquiry.setSegment(request.getSegment());
        enquiry.setExchangeVehicleInfo(request.getExchangeVehicleInfo());
        enquiry.setMultipleContacts(request.getMultipleContacts());
        enquiry.setPriority(request.getPriority());
        enquiry.setExpectedClosureDate(request.getExpectedClosureDate());
        enquiry.setRemarks(request.getRemarks());
        enquiry.setIsActive(true);

        Enquiry savedEnquiry = enquiryRepository.save(enquiry);

        // Create vehicle details
        if (request.getVehicleDetails() != null && !request.getVehicleDetails().isEmpty()) {
            List<EnquiryVehicleDetail> vehicleDetails = request.getVehicleDetails().stream()
                    .map(vdRequest -> {
                        EnquiryVehicleDetail detail = new EnquiryVehicleDetail();
                        BeanUtils.copyProperties(vdRequest, detail);
                        detail.setEnquiryId(savedEnquiry.getEnquiryId());
                        detail.setIsActive(true);
                        return detail;
                    })
                    .collect(Collectors.toList());

            vehicleDetailRepository.saveAll(vehicleDetails);
        }

        System.out.println("Enquiry created successfully with ID: " + savedEnquiry.getEnquiryId());
        return convertToResponse(savedEnquiry);
    }

    @Transactional(readOnly = true)
    public EnquiryResponse getEnquiryById(Long enquiryId) {
        Enquiry enquiry = enquiryRepository.findById(enquiryId)
                .filter(e -> e.getIsActive())
                .orElseThrow(() -> new RuntimeException("Enquiry not found with ID: " + enquiryId));
        return convertToResponse(enquiry);
    }

    @Transactional(readOnly = true)
    public EnquiryResponse getEnquiryByEnquiryNo(String enquiryNo) {
        Enquiry enquiry = enquiryRepository.findByEnquiryNoAndIsActiveTrue(enquiryNo)
                .orElseThrow(() -> new RuntimeException("Enquiry not found with number: " + enquiryNo));
        return convertToResponse(enquiry);
    }

    @Transactional(readOnly = true)
    public Page<EnquiryResponse> getAllEnquiries(Pageable pageable) {
        return enquiryRepository.findByIsActiveTrue(pageable)
                .map(this::convertToResponse);
    }

    @Transactional(readOnly = true)
    public List<EnquiryResponse> getEnquiriesByCustomer(String customerId) {
        return enquiryRepository.findByCustomerIdAndIsActiveTrue(customerId)
                .stream()
                .map(this::convertToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public Page<EnquiryResponse> getEnquiriesByStage(EnquiryStage stage, Pageable pageable) {
        return enquiryRepository.findByEnquiryStageAndIsActiveTrue(stage, pageable)
                .map(this::convertToResponse);
    }

    public EnquiryResponse updateEnquiryStage(Long enquiryId, EnquiryStage newStage) {
        log.info("Updating enquiry {} to stage: {}", enquiryId, newStage);
        
        Enquiry enquiry = enquiryRepository.findById(enquiryId)
                .filter(e -> e.getIsActive())
                .orElseThrow(() -> new RuntimeException("Enquiry not found with ID: " + enquiryId));

        enquiry.setEnquiryStage(newStage);
        Enquiry savedEnquiry = enquiryRepository.save(enquiry);
        
        log.info("Enquiry stage updated successfully");
        return convertToResponse(savedEnquiry);
    }

    public void deleteEnquiry(Long enquiryId) {
        log.info("Soft deleting enquiry: {}", enquiryId);
        
        Enquiry enquiry = enquiryRepository.findById(enquiryId)
                .filter(e -> e.getIsActive())
                .orElseThrow(() -> new RuntimeException("Enquiry not found with ID: " + enquiryId));

        enquiry.setIsActive(false);
        enquiryRepository.save(enquiry);
        
        log.info("Enquiry soft deleted successfully");
    }

    @Transactional(readOnly = true)
    public Page<EnquiryResponse> searchEnquiries(String searchTerm, Pageable pageable) {
        return enquiryRepository.searchEnquiries(searchTerm, pageable)
                .map(this::convertToResponse);
    }

    private String generateEnquiryNumber() {
        String year = String.valueOf(LocalDate.now().getYear());
        String prefix = "ENQ" + year;
        
        Integer maxSequence = enquiryRepository.findMaxEnquirySequence(prefix);
        int nextSequence = (maxSequence != null ? maxSequence : 0) + 1;
        
        return prefix + String.format("%03d", nextSequence);
    }

    private String generateProspectNumber() {
        String year = String.valueOf(LocalDate.now().getYear());
        String prefix = "PROS" + year;
        
        Integer maxSequence = enquiryRepository.findMaxProspectSequence(prefix);
        int nextSequence = (maxSequence != null ? maxSequence : 0) + 1;
        
        return prefix + String.format("%03d", nextSequence);
    }

    private EnquiryResponse convertToResponse(Enquiry enquiry) {
        EnquiryResponse response = new EnquiryResponse();
        BeanUtils.copyProperties(enquiry, response);
        
        // Load related entities if needed
        if (enquiry.getCustomer() != null) {
            response.setCustomer(customerService.convertToResponse(enquiry.getCustomer()));
        }
        if (enquiry.getUser() != null) {
            response.setUser(userService.convertToResponse(enquiry.getUser()));
        }
        if (enquiry.getMicrohub() != null) {
            response.setMicrohub(microhubService.convertToResponse(enquiry.getMicrohub()));
        }
        
        return response;
    }
}