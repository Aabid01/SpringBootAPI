package com.springLearn.springLearnRestApi.dto;

import jakarta.validation.constraints.Email;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data

public class AddStudentRequestDTO {
    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Email is required")
    private String email;
}


