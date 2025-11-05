package com.example.puchar.init;

import com.example.puchar.model.Zawodnik;
import com.example.puchar.model.Pojazd;
import com.example.puchar.repository.ZawodnikRepository;
import com.example.puchar.repository.PojazdRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final ZawodnikRepository zawodnikRepository;
    private final PojazdRepository pojazdRepository;

    public DataInitializer(ZawodnikRepository zawodnikRepository, PojazdRepository pojazdRepository) {
        this.zawodnikRepository = zawodnikRepository;
        this.pojazdRepository = pojazdRepository;
    }

    @Override
    public void run(String... args) {
        if (zawodnikRepository.count() == 0) {
            Zawodnik jan = Zawodnik.builder()
                    .imie("Jan")
                    .nazwisko("Kowalski")
                    .build();
            zawodnikRepository.save(jan);

            Pojazd yamaha = Pojazd.builder()
                    .marka("Yamaha")
                    .model("R6")
                    .pojemnosc(600f)
                    .zawodnik(jan)
                    .build();
            pojazdRepository.save(yamaha);

            Zawodnik adam = Zawodnik.builder()
                    .imie("Adam")
                    .nazwisko("Nowak")
                    .build();
            zawodnikRepository.save(adam);

            Pojazd honda = Pojazd.builder()
                    .marka("Honda")
                    .model("CBR")
                    .pojemnosc(1000f)
                    .zawodnik(adam)
                    .build();
            pojazdRepository.save(honda);
        }
    }
}
