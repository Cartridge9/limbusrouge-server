package dev.pjmin.limbusrougeserver.service;

import dev.pjmin.limbusrougeserver.domain.User;
import dev.pjmin.limbusrougeserver.dto.SignupRequest;
import org.springframework.stereotype.Service;

@Service
public interface UserService {
    User signup(SignupRequest user);
    User findById(Long id);
}
