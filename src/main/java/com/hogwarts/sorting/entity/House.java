package com.hogwarts.sorting.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "house")
@Getter
@Setter
public class House {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, length = 50)
    private String name;

    @Column(name = "color_primary", length = 20)
    private String colorPrimary;

    @Column(name = "color_secondary", length = 20)
    private String colorSecondary;

    @Column(length = 500)
    private String description;
}
