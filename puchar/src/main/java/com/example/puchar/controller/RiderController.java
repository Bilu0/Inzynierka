package com.example.puchar.controller;

import com.example.puchar.dto.RiderDto;
import com.example.puchar.service.RiderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/riders")
@RequiredArgsConstructor
public class RiderController {
    private final RiderService riderService;

    @GetMapping
    public List<RiderDto> getAll() {
        return riderService.getAllRiders();
    }

    @GetMapping("/{id}")
    public RiderDto getOne(@PathVariable Long id) {
        return riderService.getRider(id);
    }

    @DeleteMapping("/api/riders/{id}")
public ResponseEntity<Void> deleteRider(@PathVariable("id") Integer id) {
    riderService.delete(id);
    return ResponseEntity.noContent().build();
}



    @PostMapping
    public ResponseEntity<RiderDto> create(@RequestBody RiderDto dto) {
        RiderDto saved = riderService.createRider(dto);
        return ResponseEntity.created(URI.create("/api/riders/" + saved.getId())).body(saved);
    }
}
