package com.example.puchar.repository;

import com.example.puchar.model.Wynik;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface WynikRepository extends JpaRepository<Wynik, Integer> {
    List<Wynik> findByZawodnik_Id(Integer zawodnikId);
}
