package com.ss13.hrm_security.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username;
    private String password;
}