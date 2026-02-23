package com.hogwarts.sorting.service;

import com.hogwarts.sorting.dto.CreateStudentRequest;
import com.hogwarts.sorting.dto.StudentResponse;
import com.hogwarts.sorting.entity.Student;
import com.hogwarts.sorting.entity.Wand;
import com.hogwarts.sorting.repository.StudentRepository;
import com.hogwarts.sorting.repository.WandRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class StudentService {

    private final StudentRepository studentRepository;
    private final WandRepository wandRepository;

    @Transactional
    public StudentResponse createStudent(CreateStudentRequest request) {
        Student student = new Student();
        student.setName(request.getName().trim());
        student = studentRepository.save(student);
        return toResponse(student);
    }

    public StudentResponse getStudent(Long id) {
        Student student = studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + id));
        return toResponse(student);
    }

    @Transactional
    public StudentResponse assignWand(Long studentId, Long wandId) {
        Student student = studentRepository.findById(studentId)
                .orElseThrow(() -> new RuntimeException("Estudiante no encontrado con id: " + studentId));
        Wand wand = wandRepository.findById(wandId)
                .orElseThrow(() -> new RuntimeException("Varita no encontrada con id: " + wandId));

        if (student.getHouse() == null) {
            throw new RuntimeException("Debes tener una casa asignada antes de elegir varita");
        }
        if (!wand.getCompatibleHouse().getId().equals(student.getHouse().getId())) {
            throw new RuntimeException("Esta varita no es compatible con tu casa");
        }

        student.setWand(wand);
        student = studentRepository.save(student);
        return toResponse(student);
    }

    private StudentResponse toResponse(Student student) {
        String wandDesc = null;
        if (student.getWand() != null) {
            wandDesc = student.getWand().getWoodType() + ", " + student.getWand().getCoreType();
        }
        return StudentResponse.builder()
                .id(student.getId())
                .name(student.getName())
                .houseId(student.getHouse() != null ? student.getHouse().getId() : null)
                .houseName(student.getHouse() != null ? student.getHouse().getName() : null)
                .wandId(student.getWand() != null ? student.getWand().getId() : null)
                .wandDescription(wandDesc)
                .createdAt(student.getCreatedAt())
                .build();
    }
}
