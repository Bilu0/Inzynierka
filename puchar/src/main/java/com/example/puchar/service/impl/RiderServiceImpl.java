package com.example.puchar.service.impl;

import com.example.puchar.dto.RiderDto;
import com.example.puchar.model.Zawodnik;
import com.example.puchar.repository.ZawodnikRepository;
import com.example.puchar.service.RiderService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RiderServiceImpl implements RiderService {

    private final ZawodnikRepository zawodnikRepository;

    @Override
    public List<RiderDto> getAllRiders() {
        return zawodnikRepository.findAll().stream()
                .map(z -> new RiderDto(
                        z.getId().longValue(),
                        z.getImie(),
                        z.getNazwisko()
                ))
                .collect(Collectors.toList());
    }

    @Override
    public RiderDto getRider(Long id) {
        return zawodnikRepository.findById(id.intValue())
                .map(z -> new RiderDto(
                        z.getId().longValue(),
                        z.getImie(),
                        z.getNazwisko()
                ))
                .orElse(null);
    }

    @Override
    public RiderDto createRider(RiderDto dto) {
        Zawodnik nowy = Zawodnik.builder()
                .imie(dto.getImie())
                .nazwisko(dto.getNazwisko())
                .build();
        Zawodnik saved = zawodnikRepository.save(nowy);
        return new RiderDto(saved.getId().longValue(), saved.getImie(), saved.getNazwisko());
    }
    @Override
public void deleteRider(Long id) {
    ZawodnikRepository.deleteById(id);
}

}
