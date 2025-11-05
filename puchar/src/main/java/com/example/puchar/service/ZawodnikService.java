package com.example.puchar.service;

import com.example.puchar.model.Zawodnik;
import java.util.List;

public interface ZawodnikService {
    List<Zawodnik> getAll();
    Zawodnik getById(Integer id);
    Zawodnik create(Zawodnik zawodnik);
    Zawodnik update(Integer id, Zawodnik zawodnik);
    void delete(Integer id);
}
