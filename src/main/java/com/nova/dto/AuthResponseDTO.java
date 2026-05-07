package com.nova.dto;

import lombok.Data;

@Data
public class AuthResponseDTO {
    
    private String token;
    private UserResponseDTO user;
    
    public AuthResponseDTO(String token, UserResponseDTO user) {
        this.token = token;
        this.user = user;
    }
}
