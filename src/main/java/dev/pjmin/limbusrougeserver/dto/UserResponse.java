package dev.pjmin.limbusrougeserver.dto;

import dev.pjmin.limbusrougeserver.domain.UserRole;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class UserResponse {
    private Long id;
    private String email;
    private UserRole role;
}
