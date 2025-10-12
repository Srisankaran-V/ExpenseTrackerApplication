package com.example.expenseTracker.controller;

import com.example.expenseTracker.dto.LoginRequest;
import com.example.expenseTracker.dto.RegisterRequest;
import com.example.expenseTracker.model.Users;
import com.example.expenseTracker.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<String> register(@RequestBody @Valid RegisterRequest request){
        System.out.println("registering started");
        Users users = authService.register(request);
        System.out.println(users);
        return ResponseEntity.ok("User Registered Successfully");
    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody @Valid LoginRequest request) throws Exception{
        authService.login(request);
        String token = authService.getTokenByEmail(request.getEmail());


        return ResponseEntity.ok(token);

    }

}
