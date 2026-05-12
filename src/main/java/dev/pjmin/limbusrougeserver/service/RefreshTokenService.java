package dev.pjmin.limbusrougeserver.service;

import dev.pjmin.limbusrougeserver.domain.RefreshToken;

public interface RefreshTokenService {
    RefreshToken findByRefreshToken(String refreshToken);
    RefreshToken saveOrUpdate(Long userId, String refreshToken);
}
