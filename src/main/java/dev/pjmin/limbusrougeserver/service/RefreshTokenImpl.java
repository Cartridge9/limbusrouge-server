package dev.pjmin.limbusrougeserver.service;

import dev.pjmin.limbusrougeserver.domain.RefreshToken;
import dev.pjmin.limbusrougeserver.exception.InvalidTokenException;
import dev.pjmin.limbusrougeserver.repository.RefreshTokenRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@RequiredArgsConstructor
@Service
public class RefreshTokenImpl implements RefreshTokenService {
    private final RefreshTokenRepository refreshTokenRepository;

    @Override
    public RefreshToken findByRefreshToken(String refreshToken) {
        return refreshTokenRepository
                .findByRefreshToken(refreshToken)
                .orElseThrow(() -> new InvalidTokenException("Unexpected Token"));
    }

    @Transactional // 롤백, 모두 성공, 모두 실패
    @Override
    public RefreshToken saveOrUpdate(Long userId, String refreshToken) {
        return refreshTokenRepository.findByUserId(userId)
                .map(entity -> entity.update(refreshToken))
                .map(refreshTokenRepository::save)
                .orElseGet(() -> refreshTokenRepository
                        .save(
                                new RefreshToken(
                                        userId,
                                        refreshToken
                                )
                        )
                );
    }
}
