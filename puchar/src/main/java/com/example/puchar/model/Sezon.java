package com.example.puchar.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(schema = "zawodysportowe", name = "sezon")
@Data
public class Sezon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_sezon;
    private Integer rok;
}
