package com.example.sdbackend.modules.auth.service;

import com.example.sdbackend.common.enums.ApiCode;
import com.example.sdbackend.common.exception.AppException;
import com.example.sdbackend.modules.auth.entity.RefreshToken;
import com.example.sdbackend.modules.auth.repository.RefreshTokenRepository;
import com.example.sdbackend.modules.user.entity.Account;
import com.example.sdbackend.security.jwt.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RefreshTokenService {

    @Value("${jwt.refresh-expiration}")
    private long REFRESH_EXPIRATION_TIME;

    private final RefreshTokenRepository refreshTokenRepository;
    private final JwtService jwtService;

    @Transactional
    public RefreshToken createRefreshToken(Account account) {
        refreshTokenRepository.deleteByAccountId(account.getId());

        RefreshToken refreshToken = RefreshToken.builder()
                .account(account)
                .token(jwtService.generateRefreshToken(account))
                .expiryAt(LocalDateTime.now().plusSeconds(REFRESH_EXPIRATION_TIME / 1000))
                .build();

        return refreshTokenRepository.save(refreshToken);
    }

    @Transactional
    public RefreshToken verifyRefreshToken(String token) {
        RefreshToken refreshToken = refreshTokenRepository.findByTokenWithAccountAndRoles(token)
                .orElseThrow(() -> new AppException(ApiCode.REFRESH_TOKEN_INVALID));

        if (refreshToken.getExpiryAt().isBefore(LocalDateTime.now())) {
            refreshTokenRepository.delete(refreshToken);
            throw new AppException(ApiCode.REFRESH_TOKEN_EXPIRED);
        }

        return refreshToken;
    }

    @Transactional
    public void deleteByAccountId(UUID accountId) {
        refreshTokenRepository.deleteByAccountId(accountId);
    }

}
