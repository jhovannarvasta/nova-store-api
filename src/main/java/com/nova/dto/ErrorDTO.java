package com.nova.dto;

import java.util.List;

import lombok.Data;

@Data
public class ErrorDTO {
    
    private String description;
    private List<String> reasons;
    
    public ErrorDTO(String description, List<String> reasons) {
        this.description = description;
        this.reasons = reasons;
    }
}
