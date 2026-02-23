package com.hogwarts.sorting.service;

import com.hogwarts.sorting.dto.SortingCompleteRequest;
import com.hogwarts.sorting.dto.SortingCompleteResponse;
import com.hogwarts.sorting.entity.House;
import com.hogwarts.sorting.entity.Student;
import com.hogwarts.sorting.repository.HouseRepository;
import com.hogwarts.sorting.repository.StudentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Map;

@Service
@RequiredArgsConstructor
public class SortingService {

    private final StudentRepository studentRepository;
    private final HouseRepository houseRepository;

    private static final Map<String, String> SCORE_TO_HOUSE = Map.of(
            "gryffindor", "Gryffindor",
            "hufflepuff", "Hufflepuff",
            "ravenclaw", "Ravenclaw",
            "slytherin", "Slytherin"
    );

    @Transactional
    public SortingCompleteResponse completeSorting(SortingCompleteRequest request) {
        Student student = studentRepository.findById(request.getStudentId())
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + request.getStudentId()));

        if (student.getHouse() != null) {
            throw new RuntimeException("El estudiante ya tiene una casa asignada");
        }

        Map<String, Integer> scores = request.getScores();
        if (scores == null || scores.isEmpty()) {
            throw new RuntimeException("Los puntajes son obligatorios");
        }

        String houseName = findWinningHouse(scores);
        House house = houseRepository.findByNameIgnoreCase(houseName)
                .orElseThrow(() -> new RuntimeException("Casa no encontrada: " + houseName));

        student.setHouse(house);
        studentRepository.save(student);

        return SortingCompleteResponse.builder()
                .studentId(student.getId())
                .houseId(house.getId())
                .houseName(house.getName())
                .message("¡El Sombrero te ha asignado a " + house.getName() + "!")
                .build();
    }

    private String findWinningHouse(Map<String, Integer> scores) {
        int maxScore = Integer.MIN_VALUE;
        String winningHouse = "Gryffindor";

        for (Map.Entry<String, String> entry : SCORE_TO_HOUSE.entrySet()) {
            String key = entry.getKey();
            int score = scores.getOrDefault(key, 0);
            if (score > maxScore) {
                maxScore = score;
                winningHouse = entry.getValue();
            }
        }

        return winningHouse;
    }
}
