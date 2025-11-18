package com.learning.springSecurity.dto;

import lombok.Data;

@Data
public class LoginRequestDto {

    private String username;
    private String password;
}
