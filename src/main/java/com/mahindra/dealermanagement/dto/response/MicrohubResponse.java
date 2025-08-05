package com.mahindra.dealermanagement.dto.response;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class MicrohubResponse {

    private Long microhubId;
    private String microhubName;
    private String location;
    private String region;
    private Boolean isActive;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}