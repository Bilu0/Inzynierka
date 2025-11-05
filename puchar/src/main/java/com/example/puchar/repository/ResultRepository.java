package com.example.puchar.repository;

import com.example.puchar.model.Result;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ResultRepository extends JpaRepository<Result, Long> {
    List<Result> findByZawodnikId(Long zawodnikId);
}
