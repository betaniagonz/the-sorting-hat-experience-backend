package com.hogwarts.sorting.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreateStudentRequest {
    @NotBlank(message = "El nombre es obligatorio")
    @Size(max = 100)
    private String name;
}
