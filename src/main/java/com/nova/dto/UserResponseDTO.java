package com.nova.dto;

import java.time.LocalDateTime;
import java.util.List;

import lombok.Data;

@Data
public class UserResponseDTO {
    
    private String firstName;
    private String lastName;
    private String email;
    private LocalDateTime createdAt;
    private List<RoleResponseDTO> roles;
}
