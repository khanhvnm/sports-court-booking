package com.example.sdbackend.modules.court.dto.response;

public record PriceListOptionResponse(
        Long id,
        Long facilityId,
        Long sportId,
        Long courtTypeId,
        Long surfaceTypeId,
        String name
) {}
