package com.hogwarts.sorting.controller;

import com.hogwarts.sorting.dto.WandResponse;
import com.hogwarts.sorting.service.WandService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class WandController {

    private final WandService wandService;

    @GetMapping("/wands")
    public ResponseEntity<List<WandResponse>> getAllWands() {
        List<WandResponse> wands = wandService.getAllWands();
        return ResponseEntity.ok(wands);
    }

    @GetMapping("/wands/compatible/{houseId}")
    public ResponseEntity<List<WandResponse>> getCompatibleWands(@PathVariable Long houseId) {
        List<WandResponse> wands = wandService.getCompatibleWands(houseId);
        return ResponseEntity.ok(wands);
    }
}
