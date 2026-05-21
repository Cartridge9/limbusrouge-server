package dev.pjmin.limbusrougeserver.service;

import dev.pjmin.limbusrougeserver.domain.User;
import dev.pjmin.limbusrougeserver.domain.UserRole;
import dev.pjmin.limbusrougeserver.dto.SignupRequest;
import dev.pjmin.limbusrougeserver.exception.InvalidTokenException;
import dev.pjmin.limbusrougeserver.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final SlotService slotService;

    @Override
    @Transactional
    public User signup(SignupRequest user) {
        User savedUser = userRepository
                .save(
                        User.builder()
                                .email(user.getEmail())
                                .password(
                                        passwordEncoder.encode(
                                                user.getPassword()))
                                .role(UserRole.USER)
                                .build()
                );
        slotService.createDefaultSlotsForUser(savedUser.getId());
        return savedUser;
    }

    @Override
    public User findById(Long id) {
        return userRepository.findById(id).orElseThrow(() -> new InvalidTokenException("Unexpected Token"));
    }
}
