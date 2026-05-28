package dev.pjmin.limbusrougeserver.security;

import dev.pjmin.limbusrougeserver.domain.User;
import lombok.Getter;
import org.jspecify.annotations.Nullable;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

public class CustomUserDetails implements UserDetails {
    @Getter
    private final User user;
    private Collection<? extends GrantedAuthority> authorities;

    public CustomUserDetails(User user) {
        this.user = user;
        this.authorities = List.of(
                new SimpleGrantedAuthority(
                        user.getRole().getKey()));
    }

    /**
     * 사용자가 가지는 권한 리스트를 리턴
     * */
    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return authorities;
    }

    /** 유저 비밀번호 */
    @Override
    public @Nullable String getPassword() {
        return user.getPassword();
    }

    /** 유저 이름 리턴 */
    @Override
    public String getUsername() {
        return user.getEmail();
    }

    /** 계정이 만료되지 않았는가 */
    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    /** 계정이 안 잠겨있는가 */
    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    /** 비밀번호가 만료되었는가 true: 아니요 */
    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }


}
