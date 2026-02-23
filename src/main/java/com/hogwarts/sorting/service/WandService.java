package com.hogwarts.sorting.service;

import com.hogwarts.sorting.dto.WandResponse;
import com.hogwarts.sorting.entity.Wand;
import com.hogwarts.sorting.repository.WandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class WandService {

    private final WandRepository wandRepository;

    public List<WandResponse> getAllWands() {
        return wandRepository.findAll()
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    public List<WandResponse> getCompatibleWands(Long houseId) {
        return wandRepository.findByCompatibleHouseId(houseId)
                .stream()
                .map(this::toResponse)
                .collect(Collectors.toList());
    }

    private WandResponse toResponse(Wand wand) {
        return WandResponse.builder()
                .id(wand.getId())
                .woodType(wand.getWoodType())
                .coreType(wand.getCoreType())
                .compatibleHouseId(wand.getCompatibleHouse() != null ? wand.getCompatibleHouse().getId() : null)
                .compatibleHouseName(wand.getCompatibleHouse() != null ? wand.getCompatibleHouse().getName() : null)
                .description(wand.getDescription())
                .build();
    }
}
