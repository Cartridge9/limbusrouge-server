package dev.pjmin.limbusrougeserver.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * url localhost:8080/my/admin : 관리자 화면입니다.
 * localhost:8080/my/user : 유저 화면입니다.
 * */

@RestController
public class MyController {
    @GetMapping("/my/admin")
    public String myAdmin() {
        return "관리자 화면입니다.";
    }

    @GetMapping("/my/user")
    public String myUser() {
        return "유저 화면입니다.";
    }
}
