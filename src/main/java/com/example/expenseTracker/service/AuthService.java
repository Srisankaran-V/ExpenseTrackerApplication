package com.example.expenseTracker.service;

import com.example.expenseTracker.dto.LoginRequest;
import com.example.expenseTracker.dto.RegisterRequest;
import com.example.expenseTracker.model.Users;
import com.example.expenseTracker.repository.UsersRepository;
import com.example.expenseTracker.security.JwtUtil;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    public AuthService(UsersRepository usersRepository, PasswordEncoder passwordEncoder, JwtUtil jwtUtil){
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtil = jwtUtil;
    }

    public Users register(RegisterRequest request){
        Users users = new Users();
        users.setEmail(request.getEmail());
        users.setPassword(passwordEncoder.encode(request.getPassword()));

        return usersRepository.save(users);
    }

    public Users login(LoginRequest request) throws Exception{
        Users users = usersRepository.findUsersByEmail(request.getEmail())
                .orElseThrow(()-> new Exception("User not found"));
//        System.out.println(user.getEmail());
//        System.out.println(user.getPassword());

        if (!passwordEncoder.matches(request.getPassword(), users.getPassword())){
            throw new Exception("Invalid Password");
        }
        return users;
    }

    public String getTokenByEmail(String email){

        return jwtUtil.generateToken(email);
    }

}
