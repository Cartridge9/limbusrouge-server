package dev.pjmin.limbusrougeserver.controller;

import dev.pjmin.limbusrougeserver.domain.User;
import dev.pjmin.limbusrougeserver.dto.AuthRequest;
import dev.pjmin.limbusrougeserver.dto.AuthResponse;
import dev.pjmin.limbusrougeserver.dto.SignupRequest;
import dev.pjmin.limbusrougeserver.dto.UserResponse;
import dev.pjmin.limbusrougeserver.service.AuthService;
import dev.pjmin.limbusrougeserver.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequiredArgsConstructor
@RestController /** Controller + ResponseBody */
@RequestMapping("/api/auth")
public class AuthApiController {
    private final AuthService authService;
    private final UserService userService;

    /**
     * 1. @RequestBody : body -> req -> json
     * 2. @ModelAttribute : form 자바객체로 한번 받음
     * 3. @RequestParam : get(?a=3), form
     * 4. @PathVariable : /user/1/path/2
     *
     * 5. @RequestHeader : 헤더값 추출할 때
     * 6. @CookieValue : 쿠키 값
     * 7. @RequestPart : 파일 + 데이터
     * 8. @HttpServletRequest :
     * */
    @PostMapping("/signup")
    public ResponseEntity<UserResponse> signup(@RequestBody SignupRequest req) {
        User user = userService.signup(req);
        UserResponse userResponse = new UserResponse(user.getId(), user.getEmail(), user.getRole());
        return ResponseEntity.ok(userResponse);
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(
            @RequestBody AuthRequest req
    ) {
        AuthResponse authResponse = authService.login(req);
        return ResponseEntity.ok(authResponse);
    }
}
