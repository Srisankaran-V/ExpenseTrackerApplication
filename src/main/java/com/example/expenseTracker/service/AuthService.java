package com.example.expenseTracker.service;

import com.example.expenseTracker.dto.LoginRequest;
import com.example.expenseTracker.dto.RegisterRequest;
import com.example.expenseTracker.model.User;
import com.example.expenseTracker.repository.UsersRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UsersRepository usersRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UsersRepository usersRepository, PasswordEncoder passwordEncoder){
        this.usersRepository = usersRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public User register(RegisterRequest request){
        User user = new User();
        user.setEmail(request.getEmail());
        user.setPassword(passwordEncoder.encode(request.getPassword()));

        return usersRepository.save(user);
    }

    public User login(LoginRequest request) throws Exception{
        User user = usersRepository.findUserByEmail(request.getEmail())
                .orElseThrow(()-> new Exception("User not found"));
//        System.out.println(user.getEmail());
//        System.out.println(user.getPassword());

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())){
            throw new Exception("Invalid Password");
        }
        return user;
    }

}
