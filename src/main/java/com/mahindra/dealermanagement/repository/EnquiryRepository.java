package com.mahindra.dealermanagement.repository;

import com.mahindra.dealermanagement.entity.Enquiry;
import com.mahindra.dealermanagement.common.enums.EnquiryStage;
import com.mahindra.dealermanagement.common.enums.SourceOfEnquiry;
import com.mahindra.dealermanagement.common.enums.Segment;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface EnquiryRepository extends JpaRepository<Enquiry, Long> {

    Optional<Enquiry> findByEnquiryNoAndIsActiveTrue(String enquiryNo);

    Optional<Enquiry> findByProspectNoAndIsActiveTrue(String prospectNo);

    Page<Enquiry> findByIsActiveTrue(Pageable pageable);

    List<Enquiry> findByCustomerIdAndIsActiveTrue(String customerId);

    List<Enquiry> findByUserIdAndIsActiveTrue(Long userId);

    Page<Enquiry> findByEnquiryStageAndIsActiveTrue(EnquiryStage enquiryStage, Pageable pageable);

    Page<Enquiry> findBySourceOfEnquiryAndIsActiveTrue(SourceOfEnquiry sourceOfEnquiry, Pageable pageable);

    Page<Enquiry> findBySegmentAndIsActiveTrue(Segment segment, Pageable pageable);

    @Query("SELECT e FROM Enquiry e WHERE e.enquiryDate BETWEEN :startDate AND :endDate AND e.isActive = true")
    List<Enquiry> findByEnquiryDateBetweenAndIsActiveTrue(
            @Param("startDate") LocalDate startDate, 
            @Param("endDate") LocalDate endDate);

    @Query("SELECT e FROM Enquiry e WHERE e.customerId = :customerId AND e.enquiryStage = :stage AND e.isActive = true")
    List<Enquiry> findByCustomerIdAndEnquiryStageAndIsActiveTrue(
            @Param("customerId") String customerId, 
            @Param("stage") EnquiryStage stage);

    @Query("SELECT e FROM Enquiry e WHERE e.userId = :userId AND e.enquiryStage = :stage AND e.isActive = true")
    Page<Enquiry> findByUserIdAndEnquiryStageAndIsActiveTrue(
            @Param("userId") Long userId, 
            @Param("stage") EnquiryStage stage, 
            Pageable pageable);

    @Query("SELECT COUNT(e) FROM Enquiry e WHERE e.enquiryStage = :stage AND e.isActive = true")
    Long countByEnquiryStageAndIsActiveTrue(@Param("stage") EnquiryStage stage);

    @Query("SELECT COUNT(e) FROM Enquiry e WHERE e.userId = :userId AND e.isActive = true")
    Long countByUserIdAndIsActiveTrue(@Param("userId") Long userId);

    @Query("SELECT COUNT(e) FROM Enquiry e WHERE DATE(e.enquiryDate) = :date AND e.isActive = true")
    Long countByEnquiryDateAndIsActiveTrue(@Param("date") LocalDate date);

    boolean existsByEnquiryNo(String enquiryNo);

    boolean existsByProspectNo(String prospectNo);

    @Query("SELECT MAX(CAST(SUBSTRING(e.enquiryNo, 4) AS integer)) FROM Enquiry e WHERE e.enquiryNo LIKE :prefix%")
    Integer findMaxEnquirySequence(@Param("prefix") String prefix);

    @Query("SELECT MAX(CAST(SUBSTRING(e.prospectNo, 5) AS integer)) FROM Enquiry e WHERE e.prospectNo LIKE :prefix%")
    Integer findMaxProspectSequence(@Param("prefix") String prefix);

    @Query("SELECT e FROM Enquiry e WHERE " +
           "(e.enquiryNo LIKE %:searchTerm% OR " +
           "e.prospectNo LIKE %:searchTerm% OR " +
           "e.customerId LIKE %:searchTerm%) AND " +
           "e.isActive = true")
    Page<Enquiry> searchEnquiries(@Param("searchTerm") String searchTerm, Pageable pageable);
}