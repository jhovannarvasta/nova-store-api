package com.nova.mapper;

import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import com.nova.dto.RoleResponseDTO;
import com.nova.dto.UserResponseDTO;
import com.nova.model.User;
import com.nova.model.UserRole;

@Mapper(componentModel = "spring")
public interface UserMapper {
    
    @Mapping(source = "userRoles", target = "roles")
    UserResponseDTO toDto(User user);

    @Mapping(source = "role.id", target = "id")
    @Mapping(source = "role.name", target = "name")
    RoleResponseDTO map(UserRole userRole);
}
