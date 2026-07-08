package com.projectweb.controller;

import com.projectweb.dto.LoginRequest;
import com.projectweb.dto.LoginResponse;
import com.projectweb.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    @Autowired
    private AuthService authService;

    @PostMapping("/staff/login")
    public ResponseEntity<LoginResponse> loginStaff(@RequestBody LoginRequest request) {
        LoginResponse response = authService.loginStaff(request);
        return ResponseEntity.ok(response);
    }

    @PostMapping("/client/login")
    public ResponseEntity<LoginResponse> loginClient(@RequestBody LoginRequest request) {
        LoginResponse response = authService.loginClient(request);
        return ResponseEntity.ok(response);
    }
}
