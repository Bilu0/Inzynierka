package com.example.puchar.controller;

import com.example.puchar.model.Klasa;
import com.example.puchar.repository.KlasaRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/klasy")
@CrossOrigin(origins = "http://localhost:4200")
public class KlasaController {
  private final KlasaRepository repo;
  public KlasaController(KlasaRepository repo){ this.repo = repo; }

  @GetMapping
  public List<Klasa> all(){ return repo.findAll(); }
}
