package com.example.puchar.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(schema = "zawodysportowe", name = "zawodniksezon")
@Data
public class ZawodnikSezon {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id_zawodnik_sezon;

    @ManyToOne
    @JoinColumn(name = "zawodnik_id")
    private Zawodnik zawodnik;

    @ManyToOne
    @JoinColumn(name = "sezon_id")
    private Sezon sezon;

    @ManyToOne
    @JoinColumn(name = "klasa_id")
    private Klasa klasa;

    private Integer numer_startowy;
}
