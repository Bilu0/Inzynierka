package com.example.puchar.service.impl;

import com.example.puchar.dto.ResultDto;
import com.example.puchar.model.Wynik;
import com.example.puchar.repository.WynikRepository;
import com.example.puchar.service.ResultService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ResultServiceImpl implements ResultService {

    private final WynikRepository wynikRepository;

    @Override
    public List<ResultDto> getAllResults() {
        return wynikRepository.findAll().stream()
                .map(w -> new ResultDto(w.getId(), w.getZawodnik().getImie(),
                        w.getZawodnik().getNazwisko(), w.getPunkty()))
                .collect(Collectors.toList());
    }

    @Override
    public List<ResultDto> getResultsByRiderId(Integer riderId) {
        return wynikRepository.findByZawodnik_Id(riderId).stream()
                .map(w -> new ResultDto(w.getId(), w.getZawodnik().getImie(),
                        w.getZawodnik().getNazwisko(), w.getPunkty()))
                .collect(Collectors.toList());
    }

    @Override
    public ResultDto createResult(ResultDto dto) {
        Wynik wynik = new Wynik();
        wynik.setPunkty(dto.getPunkty());
        Wynik saved = wynikRepository.save(wynik);

        return new ResultDto(saved.getId(), dto.getImie(), dto.getNazwisko(), saved.getPunkty());
    }
}
