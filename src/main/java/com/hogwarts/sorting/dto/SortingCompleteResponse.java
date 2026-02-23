package com.hogwarts.sorting.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class SortingCompleteResponse {
    private Long studentId;
    private Long houseId;
    private String houseName;
    private String message;
}
