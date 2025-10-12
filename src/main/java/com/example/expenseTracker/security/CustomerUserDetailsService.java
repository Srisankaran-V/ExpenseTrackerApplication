package com.example.expenseTracker.security;

import com.example.expenseTracker.model.Users;
import com.example.expenseTracker.repository.UsersRepository;
//import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class CustomerUserDetailsService implements UserDetailsService {
    private final UsersRepository usersRepository;

    public CustomerUserDetailsService(UsersRepository usersRepository){
        this.usersRepository = usersRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{
        Users users = usersRepository.findUsersByEmail(email)
                .orElseThrow(()->new UsernameNotFoundException("User not found with email :"+email));

        return new CustomerUserDetails(users);
    }
}
