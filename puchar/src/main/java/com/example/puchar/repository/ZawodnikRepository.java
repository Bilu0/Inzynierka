package com.example.puchar.repository;
import com.example.puchar.model.Zawodnik;
import org.springframework.data.jpa.repository.JpaRepository;
public interface ZawodnikRepository extends JpaRepository<Zawodnik, Integer> {void deleteById(Integer id);
 }
