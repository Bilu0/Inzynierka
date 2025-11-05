package com.example.puchar.controller;

import com.example.puchar.model.Pojazd;
import com.example.puchar.repository.PojazdRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pojazdy")
@CrossOrigin(origins = "http://localhost:4200")
public class PojazdController {
  private final PojazdRepository repo;
  public PojazdController(PojazdRepository repo){ this.repo = repo; }

  @GetMapping
  public List<Pojazd> all(){ return repo.findAll(); }

  @PostMapping
  public Pojazd create(@RequestBody Pojazd p){ return repo.save(p); }
}
