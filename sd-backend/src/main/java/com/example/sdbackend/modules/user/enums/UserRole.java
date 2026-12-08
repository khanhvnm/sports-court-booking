package com.example.sdbackend.modules.user.enums;

import com.example.sdbackend.common.enums.ApiCode;
import com.example.sdbackend.common.exception.AppException;
import lombok.extern.slf4j.Slf4j;

@Slf4j
public enum UserRole {
    ADMIN,
    OWNER,
    PLAYER;

    public static UserRole fromString(String value) {
        try {
            return UserRole.valueOf(value.toUpperCase());
        } catch (IllegalArgumentException e) {
            log.error("Role invalid: {}", e.getMessage());
            throw new AppException(ApiCode.ROLE_INVALID);
        }
    }
}
