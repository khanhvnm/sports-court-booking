package com.example.sdbackend.modules.auth.dto.response;

import com.example.sdbackend.modules.user.dto.response.UserLoginResponse;
import lombok.Builder;

@Builder(toBuilder = true)
public record AuthResponse(
        String accessToken,
        String refreshToken,
        UserLoginResponse user
) { }
