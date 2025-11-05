package com.example.puchar.controller;

import com.example.puchar.model.ZawodnikSezon;
import com.example.puchar.repository.ZawodnikSezonRepository;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/zawodniksezony")
@CrossOrigin(origins = "http://localhost:4200")
public class ZawodnikSezonController {
  private final ZawodnikSezonRepository repo;
  public ZawodnikSezonController(ZawodnikSezonRepository repo){ this.repo = repo; }

  @PostMapping
  public ZawodnikSezon create(@RequestBody ZawodnikSezon zs){ return repo.save(zs); }
}
