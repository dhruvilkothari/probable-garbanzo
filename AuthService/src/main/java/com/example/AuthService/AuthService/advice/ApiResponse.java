package com.example.AuthService.AuthService.advice;

import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
public class ApiResponse<T> {
    private LocalDateTime timestamp;
    private T data;
    private String error;

    public ApiResponse(){
        this.timestamp = LocalDateTime.now();
    }
    public ApiResponse(String error){
        this();
        this.error = error;
    }
    public ApiResponse(T data){
        this();
        this.data = data;
    }


}
