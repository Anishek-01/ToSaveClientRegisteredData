package com.example.registrationForm.dto;

import com.example.registrationForm.entity.AccountType;

public record RegistrationResponse(
        Long id,
        String name,
        String email,
        AccountType accountType,
        String message
){}
