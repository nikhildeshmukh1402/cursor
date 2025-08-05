package com.mahindra.dealermanagement.repository;

import com.mahindra.dealermanagement.entity.LookupTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface LookupTableRepository extends JpaRepository<LookupTable, Long> {

    List<LookupTable> findByCategoryAndIsActiveTrueOrderByDisplayOrder(String category);

    @Query("SELECT DISTINCT l.category FROM LookupTable l WHERE l.isActive = true ORDER BY l.category")
    List<String> findAllCategories();

    @Query("SELECT l FROM LookupTable l WHERE l.category = :category AND l.value LIKE %:value% AND l.isActive = true")
    List<LookupTable> findByCategoryAndValueContainingAndIsActiveTrue(
            @Param("category") String category, 
            @Param("value") String value);

    boolean existsByCategoryAndValue(String category, String value);
}