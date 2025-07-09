package ru.neoflex.practice.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class CalcTabModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Integer a;
    private Integer b;
    private String operation;   // "plus" или "minus"
    private Integer result;
}
