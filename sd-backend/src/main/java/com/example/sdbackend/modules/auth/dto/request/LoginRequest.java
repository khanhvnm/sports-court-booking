package com.example.sdbackend.modules.auth.dto.request;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest(
        @NotBlank String contact,
        @NotBlank String role,
        @NotBlank String password
) { }
