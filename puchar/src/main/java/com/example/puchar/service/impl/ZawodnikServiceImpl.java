package com.example.puchar.service.impl;

import com.example.puchar.model.Zawodnik;
import com.example.puchar.repository.ZawodnikRepository;
import com.example.puchar.service.ZawodnikService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ZawodnikServiceImpl implements ZawodnikService {

    private final ZawodnikRepository repository;

    public ZawodnikServiceImpl(ZawodnikRepository repository) {
        this.repository = repository;
    }

    @Override
    public List<Zawodnik> getAll() {
        return repository.findAll();
    }

    @Override
    public Zawodnik getById(Integer id) {
        return repository.findById(id).orElse(null);
    }

    @Override
    public Zawodnik create(Zawodnik zawodnik) {
        return repository.save(zawodnik);
    }

    @Override
    public Zawodnik update(Integer id, Zawodnik zawodnik) {
        Zawodnik existing = repository.findById(id).orElse(null);
        if (existing == null) return null;

        existing.setImie(zawodnik.getImie());
        existing.setNazwisko(zawodnik.getNazwisko());
        existing.setPojazd(zawodnik.getPojazd());
        return repository.save(existing);
    }

    @Override
    public void delete(Integer id) {
        repository.deleteById(id);
    }
}
