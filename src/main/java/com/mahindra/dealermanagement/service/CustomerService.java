package com.mahindra.dealermanagement.service;

import com.mahindra.dealermanagement.dto.request.CustomerCreateRequest;
import com.mahindra.dealermanagement.dto.response.CustomerResponse;
import com.mahindra.dealermanagement.entity.Customer;
import com.mahindra.dealermanagement.repository.CustomerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional
public class CustomerService {

    private final CustomerRepository customerRepository;

    public CustomerResponse createCustomer(CustomerCreateRequest request) {
        if (customerRepository.existsById(request.getCustomerId())) {
            throw new RuntimeException("Customer already exists with ID: " + request.getCustomerId());
        }
        
        Customer customer = Customer.builder()
                .customerId(request.getCustomerId())
                .customerName(request.getCustomerName())
                .customerType(request.getCustomerType())
                .customerCategory(request.getCustomerCategory())
                .contactNo(request.getContactNo())
                .emailId(request.getEmailId())
                .address(request.getAddress())
                .city(request.getCity())
                .state(request.getState())
                .pincode(request.getPincode())
                .gstin(request.getGstin())
                .panNumber(request.getPanNumber())
                .isActive(true)
                .build();

        Customer savedCustomer = customerRepository.save(customer);
        return convertToResponse(savedCustomer);
    }

    public void validateCustomerExists(String customerId) {
        if (!customerRepository.existsById(customerId)) {
            throw new RuntimeException("Customer not found with ID: " + customerId);
        }
    }

    public CustomerResponse convertToResponse(Customer customer) {
        CustomerResponse response = new CustomerResponse();
        BeanUtils.copyProperties(customer, response);
        return response;
    }
}