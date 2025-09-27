package com.example.expenseTracker.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(
    name = "users",
    uniqueConstraints = {
            @UniqueConstraint(columnNames = {"email", "role"}) //composite key unique 1 user with 2 role can exist
    }
)
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Email(message = "Enter valid email address")
    @NotBlank(message = "Email can't be blank")
    @Column(nullable = false)
    private String email;

    @NotBlank(message = "Password can't be blank")
    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    private Role role = Role.USER;

    private LocalDateTime createdAt = LocalDateTime.now();
    //Setter methods :because Lombok not working
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(Role role) { this.role = role; }
    //Getter methods
    public long getId(){ return id;}
    public String getEmail(){ return email;}
    public String getPassword(){ return password;}
    public Role getRole(){ return role;}


}
