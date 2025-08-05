package com.mahindra.dealermanagement.repository;

import com.mahindra.dealermanagement.entity.EnquiryVehicleDetail;
import com.mahindra.dealermanagement.common.enums.VehicleCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnquiryVehicleDetailRepository extends JpaRepository<EnquiryVehicleDetail, Long> {

    List<EnquiryVehicleDetail> findByEnquiryIdAndIsActiveTrue(Long enquiryId);

    Page<EnquiryVehicleDetail> findByIsActiveTrue(Pageable pageable);

    List<EnquiryVehicleDetail> findByModelCodeAndIsActiveTrue(String modelCode);

    List<EnquiryVehicleDetail> findByVehicleCategoryAndIsActiveTrue(VehicleCategory vehicleCategory);

    @Query("SELECT evd FROM EnquiryVehicleDetail evd WHERE evd.modelOffered LIKE %:modelName% AND evd.isActive = true")
    List<EnquiryVehicleDetail> findByModelOfferedContainingAndIsActiveTrue(@Param("modelName") String modelName);

    @Query("SELECT COUNT(evd) FROM EnquiryVehicleDetail evd WHERE evd.vehicleCategory = :category AND evd.isActive = true")
    Long countByVehicleCategoryAndIsActiveTrue(@Param("category") VehicleCategory category);

    @Query("SELECT SUM(evd.quantityRequired) FROM EnquiryVehicleDetail evd WHERE evd.enquiryId = :enquiryId AND evd.isActive = true")
    Integer getTotalQuantityByEnquiryId(@Param("enquiryId") Long enquiryId);

    @Query("SELECT evd FROM EnquiryVehicleDetail evd JOIN evd.enquiry e WHERE e.customerId = :customerId AND evd.isActive = true")
    List<EnquiryVehicleDetail> findByCustomerId(@Param("customerId") String customerId);

    @Query("SELECT evd FROM EnquiryVehicleDetail evd WHERE " +
           "(evd.modelCode LIKE %:searchTerm% OR " +
           "evd.modelOffered LIKE %:searchTerm% OR " +
           "evd.platform LIKE %:searchTerm%) AND " +
           "evd.isActive = true")
    Page<EnquiryVehicleDetail> searchVehicleDetails(@Param("searchTerm") String searchTerm, Pageable pageable);
}