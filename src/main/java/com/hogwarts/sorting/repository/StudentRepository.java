package com.hogwarts.sorting.repository;

import com.hogwarts.sorting.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
