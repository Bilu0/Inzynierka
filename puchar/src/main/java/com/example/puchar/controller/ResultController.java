package com.example.puchar.controller;

import com.example.puchar.dto.ResultDto;
import com.example.puchar.service.ResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/results")
@RequiredArgsConstructor
public class ResultController {

    private final ResultService resultService;

    @GetMapping
    public List<ResultDto> getAll() {
        return resultService.getAllResults();
    }

    @GetMapping("/rider/{id}")
    public List<ResultDto> getResultsByRider(@PathVariable Integer id) {
        return resultService.getResultsByRiderId(id);
    }

    @PostMapping
    public ResponseEntity<ResultDto> create(@RequestBody ResultDto dto) {
        ResultDto saved = resultService.createResult(dto);
        return ResponseEntity.created(URI.create("/api/results/" + saved.getId())).body(saved);
    }
}
