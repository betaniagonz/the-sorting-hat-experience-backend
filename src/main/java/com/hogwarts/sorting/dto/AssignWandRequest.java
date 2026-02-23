package com.hogwarts.sorting.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class AssignWandRequest {
    @NotNull(message = "El ID de la varita es obligatorio")
    private Long wandId;
}
