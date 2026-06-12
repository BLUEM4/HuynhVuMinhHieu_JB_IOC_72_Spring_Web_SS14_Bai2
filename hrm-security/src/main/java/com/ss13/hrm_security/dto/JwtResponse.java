package com.ss13.hrm_security.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class JwtResponse {
    private String username;
    private String type = "Bearer";
    private String accessToken;
}
