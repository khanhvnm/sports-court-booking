package com.example.sdbackend.modules.court.dto.response.pub;

import com.example.sdbackend.modules.court.dto.shared.PriceSlotDto;

import java.util.List;

public record PublicCourtPriceResponse(
        List<PriceSlotDto> slots
) {}
