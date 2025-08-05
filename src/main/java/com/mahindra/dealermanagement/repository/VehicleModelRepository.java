package com.mahindra.dealermanagement.repository;

import com.mahindra.dealermanagement.entity.VehicleModel;
import com.mahindra.dealermanagement.common.enums.VehicleCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface VehicleModelRepository extends JpaRepository<VehicleModel, Long> {

    Optional<VehicleModel> findByModelCodeAndIsActiveTrue(String modelCode);

    Page<VehicleModel> findByIsActiveTrue(Pageable pageable);

    List<VehicleModel> findByVehicleCategoryAndIsActiveTrue(VehicleCategory vehicleCategory);

    List<VehicleModel> findByPlatformAndIsActiveTrue(String platform);

    @Query("SELECT vm FROM VehicleModel vm WHERE vm.modelName LIKE %:name% AND vm.isActive = true")
    List<VehicleModel> findByModelNameContainingAndIsActiveTrue(@Param("name") String name);

    boolean existsByModelCode(String modelCode);

    boolean existsByModelName(String modelName);

    @Query("SELECT COUNT(vm) FROM VehicleModel vm WHERE vm.vehicleCategory = :category AND vm.isActive = true")
    Long countByVehicleCategoryAndIsActiveTrue(@Param("category") VehicleCategory category);

    @Query("SELECT vm FROM VehicleModel vm WHERE " +
           "(vm.modelCode LIKE %:searchTerm% OR " +
           "vm.modelName LIKE %:searchTerm% OR " +
           "vm.platform LIKE %:searchTerm%) AND " +
           "vm.isActive = true")
    Page<VehicleModel> searchVehicleModels(@Param("searchTerm") String searchTerm, Pageable pageable);
}