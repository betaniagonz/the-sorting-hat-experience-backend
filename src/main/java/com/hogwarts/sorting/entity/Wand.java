package com.hogwarts.sorting.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "wand")
@Getter
@Setter
public class Wand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "wood_type", nullable = false, length = 50)
    private String woodType;

    @Column(name = "core_type", nullable = false, length = 100)
    private String coreType;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "compatible_house_id")
    private House compatibleHouse;

    @Column(length = 500)
    private String description;
}
