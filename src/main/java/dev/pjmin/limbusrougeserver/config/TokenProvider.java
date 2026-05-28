package dev.pjmin.limbusrougeserver.config;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import io.jsonwebtoken.security.SignatureException;
import jakarta.annotation.PostConstruct;
import dev.pjmin.limbusrougeserver.domain.User;
import dev.pjmin.limbusrougeserver.repository.UserRepository;
import dev.pjmin.limbusrougeserver.security.CustomUserDetails;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.time.Duration;
import java.util.Date;

@Service
@RequiredArgsConstructor
public class TokenProvider {
    private final JwtProperties jwtProperties;
    private final UserRepository userRepository;
    private SecretKey secretKey;

    @PostConstruct
    void init(){
        byte[] keyBytes = Decoders.BASE64.decode(jwtProperties.getSecretKey());
        this.secretKey = Keys.hmacShaKeyFor(keyBytes);
    }
    /**
     * Spring Bean Lifecycle
     * 1. 스프링 컨테이너가 생성
     * 2. Bean 생성
     * 3. 의존성 주입
     * 4. @PostConstruct : 1번만 실행 ( jwtProperties 주입 후 작동하게 하기 )
     * 5. bean 사용
     * 6. 객체 소멸 -> Callback ( @PreDestroy )
     * 7. 스프링 종료
     * */

    public String generateToken(User user, Duration duration) {
        Date now = new Date();
        Date expiry = new Date(now.getTime() + duration.toMillis());
        return makeToken(
                expiry,
                user
        );
    }

    private String makeToken(Date expire, User user) {
        Date now = new Date();
        return Jwts.builder()
                .header().type("jwt")
                .and()
                .issuer(jwtProperties.getIssuer()) // 토큰 발급자
                .issuedAt(now)
                .expiration(expire)
                .subject(user.getEmail())
                .claim("userId", user.getId())
                .signWith(secretKey)
                .compact();
    }

    // 토큰 유효성 검증
    public boolean validToken(String token) {
        try {
            Jwts.parser()
                    .verifyWith(secretKey)
                    .build()
                    .parseSignedClaims(token);
            return true;
        } catch (SignatureException e) {
            return false;
        } catch (ExpiredJwtException e) {
            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public Claims getClaims(String token) {
        return Jwts.parser()
                .verifyWith(secretKey)
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    /** 등록된 claim 정보 - subject 뽑아내기 */
    public String getSubject(String token) {
        return getClaims(token).getSubject();
    }

    public Long getUserId(String token) {
        return getClaims(token).get("userId", Long.class);
    }

    /** Security랑 연결하기
     * 역할 : Jwt 에서 정보를 뽑아서 Authentication의 출입증으로 변환
     *
     * 아는거
     * 사용자 정보 - UserDetails
     * 인증 - Authentication
     *
     * */

    public Authentication getAuthentication(String token) {
        String email = getSubject(token); // 사용자 이메일

        /** 토큰에서 추출한 이메일이 아직 사용 가능한지 재확인 */
        User dbUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("username not found" + email));
        CustomUserDetails customUserDetails = new CustomUserDetails(dbUser);
        return new UsernamePasswordAuthenticationToken(customUserDetails, null, customUserDetails.getAuthorities());

    }

}
