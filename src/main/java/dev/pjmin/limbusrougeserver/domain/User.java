package dev.pjmin.limbusrougeserver.domain;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;


@Entity
@Table(name="users")
@Getter
@NoArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="id", updatable = false, nullable = false)
    private Long id;

    @Column(name="email", nullable = false, unique = true)
    private String email;

    @Column(name="pwd", nullable = false)
    private String password;

    private UserRole role;

    @Builder
    public User(String email,
                String password,
                UserRole role) {
        this.email = email;
        this.password = password;
        this.role = role;
    }
}
