package com.example.loginAdvanced.Dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.validator.constraints.Length;

import java.time.LocalDateTime;

@Getter
@Setter
public class loginDto {

    @NotBlank(message= "Email need to fill")
    @Email(message = "Email format is invalid")
    private String email;

    @NotBlank(message= "Password need to fill")
    @Length(min=6, message = "password need minimum 6 characters")
    private String password;
}
