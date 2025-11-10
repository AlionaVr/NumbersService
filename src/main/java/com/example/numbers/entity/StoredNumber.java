package com.example.numbers.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "numbers")
@Data
@NoArgsConstructor
public class StoredNumber {

    @Id
    @SequenceGenerator(
            name = "numbers_seq",
            sequenceName = "numbers_seq",
            allocationSize = 1
    )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "numbers_seq")
    private Long id;

    @Column(nullable = false)
    private Integer value;
}