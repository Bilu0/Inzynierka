package com.example.puchar.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "wynik")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Result {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // np. miejsce w wyścigu
    private Integer position;

    // czas w sekundach (możesz zmienić na long ms jeśli wolisz)
    private Integer durationSeconds;

    // nazwa wyścigu / rundy
    private String race;

    private LocalDateTime date;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "zawodnik_id")
    @ToString.Exclude
    private Zawodnik zawodnik;
}
