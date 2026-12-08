package com.example.sdbackend.modules.auth.dto.response;

import com.example.sdbackend.modules.auth.enums.AuthFlowStep;

import java.util.List;

public record AuthFlowStepsResponse(
        List<AuthFlowStep> steps
) { }
