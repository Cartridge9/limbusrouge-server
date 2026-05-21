package dev.pjmin.limbusrougeserver.service;

import dev.pjmin.limbusrougeserver.config.JwtProperties;
import dev.pjmin.limbusrougeserver.config.TokenProvider;
import dev.pjmin.limbusrougeserver.domain.User;
import dev.pjmin.limbusrougeserver.exception.InvalidTokenException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.Duration;

@RequiredArgsConstructor
@Service
public class TokenServiceImpl implements TokenService {
    private final TokenProvider tokenProvider;
    private final RefreshTokenService refreshTokenService;
    private final UserService userService;
    private final JwtProperties jwtProperties;

    @Override
    public String createNewAccessToken(String refreshToken) {
        if (tokenProvider.validToken(refreshToken) == false) {
            throw new InvalidTokenException("Invalid Token");
        }
        Long userId = refreshTokenService.findByRefreshToken(refreshToken).getUserId();
        User userById = userService.findById(userId);
        Duration duration = Duration.ofMinutes(Long.parseLong(jwtProperties.getAccessExpirationMinutes()));
        
        return tokenProvider.generateToken(userById, duration);
    }
}
