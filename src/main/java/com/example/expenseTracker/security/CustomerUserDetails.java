package com.example.expenseTracker.security;

import com.example.expenseTracker.model.Role;
import com.example.expenseTracker.model.Users;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Collection;
import java.util.List;

@Data
public class CustomerUserDetails implements UserDetails {

    private final long id;
    private final String email;
    private final String password;
    private final Role role;

    public CustomerUserDetails(Users users){
        this.id = users.getUserId();
        this.email = users.getEmail();
        this.password = users.getPassword();
        this.role = users.getRole();
    }

    @Override
    public Collection<? extends GrantedAuthority> getAuthorities(){
        return List.of(new SimpleGrantedAuthority("ROLE_"+role));
    }
    @Override
    public String getUsername(){
        return email;
    }
    @Override
    public String getPassword(){
        return password;
    }
    @Override
    public boolean isAccountNonExpired(){
        return true;
    }
    @Override
    public boolean isAccountNonLocked(){
        return true;
    }
    @Override
    public boolean isCredentialsNonExpired(){
        return true;
    }
    @Override
    public boolean isEnabled(){
        return true;
    }

}
