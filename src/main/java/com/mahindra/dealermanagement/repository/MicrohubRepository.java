package com.mahindra.dealermanagement.repository;

import com.mahindra.dealermanagement.entity.Microhub;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MicrohubRepository extends JpaRepository<Microhub, Long> {

    Optional<Microhub> findByMicrohubIdAndIsActiveTrue(Long microhubId);

    Page<Microhub> findByIsActiveTrue(Pageable pageable);

    List<Microhub> findByRegionAndIsActiveTrue(String region);

    @Query("SELECT m FROM Microhub m WHERE m.microhubName LIKE %:name% AND m.isActive = true")
    List<Microhub> findByMicrohubNameContainingAndIsActiveTrue(@Param("name") String name);

    @Query("SELECT m FROM Microhub m WHERE m.location LIKE %:location% AND m.isActive = true")
    List<Microhub> findByLocationContainingAndIsActiveTrue(@Param("location") String location);

    boolean existsByMicrohubName(String microhubName);

    @Query("SELECT COUNT(m) FROM Microhub m WHERE m.region = :region AND m.isActive = true")
    Long countByRegionAndIsActiveTrue(@Param("region") String region);
}