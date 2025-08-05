package com.mahindra.dealermanagement.repository;

import com.mahindra.dealermanagement.entity.Customer;
import com.mahindra.dealermanagement.common.enums.CustomerType;
import com.mahindra.dealermanagement.common.enums.CustomerCategory;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface CustomerRepository extends JpaRepository<Customer, String> {

    Optional<Customer> findByCustomerIdAndIsActiveTrue(String customerId);

    Page<Customer> findByIsActiveTrue(Pageable pageable);

    List<Customer> findByCustomerTypeAndIsActiveTrue(CustomerType customerType);

    List<Customer> findByCustomerCategoryAndIsActiveTrue(CustomerCategory customerCategory);

    Page<Customer> findByCustomerTypeAndIsActiveTrue(CustomerType customerType, Pageable pageable);

    @Query("SELECT c FROM Customer c WHERE c.customerName LIKE %:name% AND c.isActive = true")
    List<Customer> findByCustomerNameContainingAndIsActiveTrue(@Param("name") String name);

    @Query("SELECT c FROM Customer c WHERE c.contactNo = :contactNo AND c.isActive = true")
    Optional<Customer> findByContactNoAndIsActiveTrue(@Param("contactNo") String contactNo);

    @Query("SELECT c FROM Customer c WHERE c.emailId = :email AND c.isActive = true")
    Optional<Customer> findByEmailIdAndIsActiveTrue(@Param("email") String email);

    boolean existsByContactNo(String contactNo);

    boolean existsByEmailId(String emailId);

    @Query("SELECT COUNT(c) FROM Customer c WHERE c.customerType = :type AND c.isActive = true")
    Long countByCustomerTypeAndIsActiveTrue(@Param("type") CustomerType type);

    @Query("SELECT c FROM Customer c WHERE " +
           "(c.customerName LIKE %:searchTerm% OR " +
           "c.contactNo LIKE %:searchTerm% OR " +
           "c.emailId LIKE %:searchTerm%) AND " +
           "c.isActive = true")
    Page<Customer> searchCustomers(@Param("searchTerm") String searchTerm, Pageable pageable);
}