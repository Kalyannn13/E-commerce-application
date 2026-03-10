package com.example.shopsphere.models;

import lombok.Data;

@Data
public class AuthRequest {
    private String email;
    private String password;
}
