package com.example.sdbackend.modules.court.dto.response;

import com.example.sdbackend.modules.court.enums.FacilityStatus;

public record AdminFacilitySummaryResponse(
        Long id,
        String name,
        String ownerEmail,
        FacilityStatus status,
        Long totalCourts
) {}
