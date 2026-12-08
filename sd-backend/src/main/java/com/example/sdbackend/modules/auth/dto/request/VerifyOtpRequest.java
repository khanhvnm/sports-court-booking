package com.example.sdbackend.modules.auth.dto.request;

public record VerifyOtpRequest(
        String contact,
        String type,
        String code
) { }
