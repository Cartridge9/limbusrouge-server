package dev.pjmin.limbusrougeserver.service;

import dev.pjmin.limbusrougeserver.config.JwtProperties;
import dev.pjmin.limbusrougeserver.config.TokenProvider;
import dev.pjmin.limbusrougeserver.domain.User;
import dev.pjmin.limbusrougeserver.dto.AuthRequest;
import dev.pjmin.limbusrougeserver.dto.AuthResponse;
import dev.pjmin.limbusrougeserver.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import java.time.Duration;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {
    private final AuthenticationManager authenticationManager;
    private final TokenProvider tokenProvider;
    private final RefreshTokenService refreshTokenService;
    private final JwtProperties jwtProperties;

    @Override
    public AuthResponse login(AuthRequest _req) {
        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        _req.getEmail(), _req.getPassword()));

        User user = ((CustomUserDetails) authenticate.getPrincipal()).getUser();

        Duration accessTokenExpire = Duration.ofMinutes(
                Long.parseLong(
                        jwtProperties.getAccessExpirationMinutes()));
        Duration refreshTokenExpire = Duration.ofDays(
                Long.parseLong(
                        jwtProperties.getRefreshExpirationDays()));

        String accessToken = tokenProvider.generateToken(user, accessTokenExpire);
        String refreshToken = tokenProvider.generateToken(user, refreshTokenExpire);

        refreshTokenService
                .saveOrUpdate(user.getId(), refreshToken);

        return new AuthResponse(accessToken, refreshToken);
    }
}
