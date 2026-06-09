package com.ss13.hrm_security.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

    @GetMapping("/test")
    public String testPublicEndpoint() {
        return "Kết nối tới Public Endpoint thành công!";
    }

    @PostMapping("/login")
    public String login() {
        return "Đăng nhập thành công";
    }
}