package com.hogwarts.sorting.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
public class SortingCompleteRequest {
    @NotNull(message = "El ID del estudiante es obligatorio")
    private Long studentId;

    private Map<String, Integer> scores;
}
