package com.example.puchar.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "wyniki")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Wynik {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer punkty;

    @ManyToOne
    @JoinColumn(name = "zawodnik_id")
    private Zawodnik zawodnik;
}
