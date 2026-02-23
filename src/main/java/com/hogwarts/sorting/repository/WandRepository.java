package com.hogwarts.sorting.repository;

import com.hogwarts.sorting.entity.Wand;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WandRepository extends JpaRepository<Wand, Long> {
    List<Wand> findByCompatibleHouseId(Long houseId);
}
