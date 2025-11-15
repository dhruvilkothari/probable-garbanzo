package com.example.AuthService.AuthService.service;

import com.example.AuthService.AuthService.advice.ApiResponse;
import com.example.AuthService.AuthService.dto.UserDto;
import com.example.AuthService.AuthService.entity.UserEntity;
import com.example.AuthService.AuthService.repository.UserRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.argon2.Argon2PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final ModelMapper modelMapper;
    private final UserRepository userRepository;
    private final Argon2PasswordEncoder argon2PasswordEncoder;
    @Transactional
    public UserDto createUser(UserDto userDto) {
        UserEntity userEntity = modelMapper.map(userDto,UserEntity.class);
        String hashedPassword = argon2PasswordEncoder.encode(userEntity.getPassword());
        userEntity.setPassword(hashedPassword);
        UserEntity savedUserEntity = userRepository.saveAndFlush(userEntity);
        UserDto saveDto =  modelMapper.map(savedUserEntity, UserDto.class);
        return saveDto;
    }
}
