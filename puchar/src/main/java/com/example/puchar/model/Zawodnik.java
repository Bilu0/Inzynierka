package com.example.puchar.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "zawodnicy")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Zawodnik {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String imie;
    private String nazwisko;

    @ManyToOne
    @JoinColumn(name = "pojazd_id")
    private Pojazd pojazd;
}
