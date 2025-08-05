package com.mahindra.dealermanagement.service;

import com.mahindra.dealermanagement.dto.response.MicrohubResponse;
import com.mahindra.dealermanagement.entity.Microhub;
import com.mahindra.dealermanagement.repository.MicrohubRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class MicrohubService {

    private final MicrohubRepository microhubRepository;

    public void validateMicrohubExists(Long microhubId) {
        if (!microhubRepository.existsById(microhubId)) {
            throw new RuntimeException("Microhub not found with ID: " + microhubId);
        }
    }

    public MicrohubResponse convertToResponse(Microhub microhub) {
        MicrohubResponse response = new MicrohubResponse();
        BeanUtils.copyProperties(microhub, response);
        return response;
    }
}