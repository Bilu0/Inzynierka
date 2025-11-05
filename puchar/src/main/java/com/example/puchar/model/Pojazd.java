package com.example.puchar.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "pojazdy")
public class Pojazd {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pojazd")
    private Integer idPojazd;

    @Column(name = "marka")
    private String marka;

    @Column(name = "model")
    private String model;

    @Column(name = "pojemnosc")
    private Float pojemnosc;

    @OneToOne
    @JoinColumn(name = "id_zawodnik")
    private Zawodnik zawodnik;
}
