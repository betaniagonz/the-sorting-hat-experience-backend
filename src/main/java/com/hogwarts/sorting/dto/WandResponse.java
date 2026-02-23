package com.hogwarts.sorting.dto;

import lombok.Builder;
import lombok.Getter;

@Getter
@Builder
public class WandResponse {
    private Long id;
    private String woodType;
    private String coreType;
    private Long compatibleHouseId;
    private String compatibleHouseName;
    private String description;
}
