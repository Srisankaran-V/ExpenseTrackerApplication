package com.example.expenseTracker.service;

import com.example.expenseTracker.model.Users;
import com.example.expenseTracker.repository.UsersRepository;

public class UserService {

    private final UsersRepository usersRepository;


    public UserService(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }

    public Users getUserByUserId(Long userId) throws Exception{
        return usersRepository.findUsersByUserId(userId).orElseThrow(
                ()-> new Exception("User Not Found")
        );
    }
    public Users getUserByEmail(String email) throws Exception{
        return usersRepository.findUsersByEmail(email).orElseThrow(
                ()-> new Exception("User Not Found")
        );
    }
}
