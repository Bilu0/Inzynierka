package com.example.puchar.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(schema = "zawodysportowe", name = "klasa")
@Data
public class Klasa {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_klasa;
    private String nazwa;
}
