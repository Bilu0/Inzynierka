package com.example.puchar.controller;

import com.example.puchar.model.Zawodnik;
import com.example.puchar.service.ZawodnikService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/zawodnicy")
@RequiredArgsConstructor
public class ZawodnikController {

    private final ZawodnikService service;

    @GetMapping
    public List<Zawodnik> getAll() {
        return service.getAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Zawodnik> getById(@PathVariable Integer id) {
        Zawodnik zawodnik = service.getById(id);
        if (zawodnik == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(zawodnik);
    }

    @PostMapping
    public ResponseEntity<Zawodnik> create(@RequestBody Zawodnik zawodnik) {
        Zawodnik saved = service.create(zawodnik);
        return ResponseEntity.created(URI.create("/api/zawodnicy/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Zawodnik> update(@PathVariable Integer id, @RequestBody Zawodnik zawodnik) {
        Zawodnik updated = service.update(id, zawodnik);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }
}
