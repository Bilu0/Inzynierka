package com.example.puchar.controller;

import com.example.puchar.model.Sezon;
import com.example.puchar.repository.SezonRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/sezony")
@CrossOrigin(origins = "http://localhost:4200")
public class SezonController {
  private final SezonRepository repo;
  public SezonController(SezonRepository repo){ this.repo = repo; }

  @GetMapping
  public List<Sezon> all(){ return repo.findAll(); }
}
