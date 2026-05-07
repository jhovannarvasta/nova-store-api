package com.nova.services;

import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

import com.nova.dto.AuthRequestDTO;
import com.nova.dto.AuthResponseDTO;
import com.nova.exception.GenericException;
import com.nova.mapper.UserMapper;
import com.nova.model.User;
import com.nova.repository.UserRepository;
import com.nova.security.TokenProvider;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final UserRepository userRepository;
    private final AuthenticationManagerBuilder authenticationManagerBuilder;
    private final TokenProvider tokenProvider;
    private final UserMapper userMapper;

    public AuthResponseDTO signin(AuthRequestDTO authRequestDTO) {
        UsernamePasswordAuthenticationToken authenticationToken = new UsernamePasswordAuthenticationToken(
            authRequestDTO.getEmail(), authRequestDTO.getPassword()
        );

        Authentication authentication = authenticationManagerBuilder.getObject().authenticate(authenticationToken);

        String token = tokenProvider.generateToken(authentication);

        User user = userRepository.findOneByEmail(authRequestDTO.getEmail())
        .orElseThrow(() -> new GenericException("user not found", HttpStatus.NOT_FOUND));

        return new AuthResponseDTO(token, userMapper.toDto(user));
    }
}
