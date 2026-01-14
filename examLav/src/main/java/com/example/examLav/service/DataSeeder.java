package com.example.examLav.service;

import com.example.examLav.model.Client;
import com.example.examLav.model.Comanda;
import com.example.examLav.model.Produs;
import com.example.examLav.model.StatusComanda;
import com.example.examLav.repository.ClientRepository;
import com.example.examLav.repository.ComandaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.List;

@Component
public class DataSeeder implements CommandLineRunner {

    private final ClientRepository clientRepository;
    private final ComandaRepository comandaRepository;

    public DataSeeder(ClientRepository clientRepository,
                      ComandaRepository comandaRepository) {
        this.clientRepository = clientRepository;
        this.comandaRepository = comandaRepository;
    }

    @Override
    public void run(String... args) {
        // dacă există deja comenzi, nu mai populăm
        if (comandaRepository.count() > 0) {
            return;
        }

        // 1) clienți
        Client c1 = new Client("Popescu Ion", "ion.popescu@mail.com");
        Client c2 = new Client("Ionescu Maria", "maria.ionescu@mail.com");
        Client c3 = new Client("Georgescu Andrei", "andrei.georgescu@mail.com");
        Client c4 = new Client("Vasilescu Elena", "elena.vasilescu@mail.com");
        Client c5 = new Client("Dumitru Radu", "radu.dumitru@mail.com");

        clientRepository.saveAll(List.of(c1, c2, c3, c4, c5));

        // 2) comenzi + produse
        Comanda o1 = buildComanda("CMD-1001", c1, StatusComanda.PLASATA,
                List.of(
                        new Produs("Casti", 1, 99.99),
                        new Produs("Mouse", 1, 79.50)
                ));

        Comanda o2 = buildComanda("CMD-1002", c2, StatusComanda.PLASATA,
                List.of(
                        new Produs("Tastatura", 1, 149.90)
                ));

        Comanda o3 = buildComanda("CMD-1003", c3, StatusComanda.PROCESATA,
                List.of(
                        new Produs("Monitor", 1, 799.00),
                        new Produs("Cablu HDMI", 2, 25.00)
                ));

        Comanda o4 = buildComanda("CMD-1004", c4, StatusComanda.EXPEDIATA,
                List.of(
                        new Produs("Laptop stand", 1, 120.00),
                        new Produs("Webcam", 1, 210.00)
                ));

        Comanda o5 = buildComanda("CMD-1005", c5, StatusComanda.LIVRATA,
                List.of(
                        new Produs("SSD 1TB", 1, 350.00)
                ));

        comandaRepository.saveAll(List.of(o1, o2, o3, o4, o5));
    }

    private Comanda buildComanda(String nrComanda,
                                 Client client,
                                 StatusComanda status,
                                 List<Produs> produse) {

        Comanda comanda = new Comanda();
        comanda.setNrComanda(nrComanda);
        comanda.setStatus(status);
        comanda.setClient(client);
        comanda.setDataCreare(LocalDate.now());

        // setează relația bidirecțională
        for (Produs p : produse) {
            p.setComanda(comanda);
        }
        comanda.setProduse(produse);

        return comanda;
    }

    private void trySetDataCreare(Comanda comanda) {
        try {
            // dacă ai setDataCreare(LocalDate) în entity
            comanda.getClass()
                    .getMethod("setDataCreare", LocalDate.class)
                    .invoke(comanda, LocalDate.now());
        } catch (Exception ignored) {
            // dacă nu ai setter, nu facem nimic
        }
    }
}
