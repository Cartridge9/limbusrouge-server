package dev.pjmin.limbusrougeserver.service;

public interface TokenService {
    String createNewAccessToken(String refreshToken);
}
