package com.learning.myProject.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
public class AddStudentRequestDTO {

    @NotBlank(message = "Name is required")
    @Size(min=3, max=20, message="Name should be of 3-20 letters")
    private String name;

    @Email
    @NotBlank(message="Email is required")
    private String email;
}
