package com.example.loginAdvanced.entity;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Getter
@Setter
@Document(collection = "users")
public class signupEntity {
    @Id
    private String id;

    private boolean TermsAccepted;
    private String email;
    private String fullName;
    private String userName;
    private LocalDate dob;
    private String country;
    private String password;
    private LocalDateTime joinDate;
    private boolean acStatus;
    private String role;
}
