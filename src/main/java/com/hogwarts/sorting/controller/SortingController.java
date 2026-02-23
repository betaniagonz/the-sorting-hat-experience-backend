package com.hogwarts.sorting.controller;

import com.hogwarts.sorting.dto.SortingCompleteRequest;
import com.hogwarts.sorting.dto.SortingCompleteResponse;
import com.hogwarts.sorting.service.SortingService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class SortingController {

    private final SortingService sortingService;

    @PostMapping("/sorting/complete")
    public ResponseEntity<SortingCompleteResponse> completeSorting(@Valid @RequestBody SortingCompleteRequest request) {
        SortingCompleteResponse response = sortingService.completeSorting(request);
        return ResponseEntity.ok(response);
    }
}
