package dev.pjmin.limbusrougeserver.service;

import dev.pjmin.limbusrougeserver.dto.AuthRequest;
import dev.pjmin.limbusrougeserver.dto.AuthResponse;

public interface AuthService {
    AuthResponse login(AuthRequest _req);
}
