package com.example.AuthService.AuthService.repository;

import com.example.AuthService.AuthService.entity.UserEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<UserEntity,Long> {
}
