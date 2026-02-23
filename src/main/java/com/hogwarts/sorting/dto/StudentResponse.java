package com.hogwarts.sorting.dto;

import lombok.Builder;
import lombok.Getter;

import java.time.LocalDateTime;

@Getter
@Builder
public class StudentResponse {
    private Long id;
    private String name;
    private Long houseId;
    private String houseName;
    private Long wandId;
    private String wandDescription;
    private LocalDateTime createdAt;
}
