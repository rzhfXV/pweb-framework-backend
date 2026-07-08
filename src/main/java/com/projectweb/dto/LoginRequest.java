package com.projectweb.dto;

import lombok.Data;

@Data
public class LoginRequest {
    private String username; // bisa username (untuk staff) atau email (untuk client)
    private String password;
}
