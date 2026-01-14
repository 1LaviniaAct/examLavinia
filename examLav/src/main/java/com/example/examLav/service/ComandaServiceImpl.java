package com.example.examLav.service;

import com.example.examLav.model.Comanda;
import com.example.examLav.model.Notificare;
import com.example.examLav.model.Produs;
import com.example.examLav.model.StatusComanda;
import com.example.examLav.repository.ComandaRepository;
import com.example.examLav.repository.NotificareRepository;
import com.example.examLav.response.AdminComandaEditResponse;
import com.example.examLav.response.ComandaDetailsResponse;
import com.example.examLav.response.ComandaSummaryResponse;
import com.example.examLav.response.ProdusResponse;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Date;
import java.util.List;

@Service
public class ComandaServiceImpl implements ComandaService {

    private final ComandaRepository comandaRepository;
    private final NotificareRepository notificareRepository;

    public ComandaServiceImpl(ComandaRepository comandaRepository,
                              NotificareRepository notificareRepository) {
        this.comandaRepository = comandaRepository;
        this.notificareRepository = notificareRepository;
    }

    // -------------------------
    // ADMIN: listare comenzi
    // -------------------------
    @Override
    public List<ComandaSummaryResponse> getAllForAdmin() {
        return comandaRepository.findAll()
                .stream()
                .map(this::toSummaryResponse)
                .toList();
    }

    // -------------------------
    // ADMIN: pagina edit status
    // -------------------------
    @Override
    public AdminComandaEditResponse getForEdit(Long id) {
        Comanda comanda = comandaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comanda nu a fost găsită."));

        List<StatusComanda> statusuriPosibile = allowedNextStatuses(comanda.getStatus());

        return new AdminComandaEditResponse(
                comanda.getId(),
                comanda.getNrComanda(),
                comanda.getStatus(),
                statusuriPosibile
        );
    }

    // -------------------------
    // ADMIN: update status + notificare
    // -------------------------
    @Override
    @Transactional
    public void updateStatus(Long id, StatusComanda statusNou) {
        Comanda comanda = comandaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Comanda nu a fost găsită."));

        StatusComanda statusVechi = comanda.getStatus();

        if (statusNou == null) {
            throw new RuntimeException("Status nou invalid.");
        }

        // regula de tip STATE (tranziții permise)
        if (!allowedNextStatuses(statusVechi).contains(statusNou)) {
            throw new RuntimeException("Tranziție invalidă: " + statusVechi + " -> " + statusNou);
        }

        comanda.setStatus(statusNou);
        comandaRepository.save(comanda);

        // Observer "simplu": la schimbarea statusului, creezi notificare
        String mesaj = "Comanda " + comanda.getNrComanda() + " și-a schimbat statusul: "
                + statusVechi + " -> " + statusNou;

        Notificare notificare = new Notificare();
        notificare.setMesaj(mesaj);
        notificare.setDataTrimitere(new Date());
        notificare.setStatusVechi(statusVechi);
        notificare.setStatusNou(statusNou);
        notificare.setNrComanda(comanda.getNrComanda());
        notificare.setClient(comanda.getClient());

        notificareRepository.save(notificare);
    }

    // -------------------------
    // CLIENT: detalii comandă
    // -------------------------
    @Override
    public ComandaDetailsResponse getDetailsByNrComanda(String nrComanda) {
        Comanda comanda = comandaRepository.findByNrComanda(nrComanda)
                .orElseThrow(() -> new RuntimeException("Comanda nu a fost găsită."));

        return toDetailsResponse(comanda);
    }

    // -------------------------
    // CLIENT: anulare comandă (doar dacă PLASATA)
    // -------------------------
    @Override
    @Transactional
    public void cancelByNrComanda(String nrComanda) {
        Comanda comanda = comandaRepository.findByNrComanda(nrComanda)
                .orElseThrow(() -> new RuntimeException("Comanda nu a fost găsită."));

        if (comanda.getStatus() != StatusComanda.PLASATA) {
            throw new RuntimeException("Comanda poate fi anulată doar dacă este în status PLASATA.");
        }

        // ai nevoie de ANULATA în enum
        StatusComanda statusVechi = comanda.getStatus();
        comanda.setStatus(StatusComanda.ANULATA);
        comandaRepository.save(comanda);

        String mesaj = "Comanda " + comanda.getNrComanda() + " a fost anulată de client.";

        Notificare notificare = new Notificare();
        notificare.setMesaj(mesaj);
        notificare.setDataTrimitere(new Date());
        notificare.setStatusVechi(statusVechi);
        notificare.setStatusNou(StatusComanda.ANULATA);
        notificare.setNrComanda(comanda.getNrComanda());
        notificare.setClient(comanda.getClient());

        notificareRepository.save(notificare);
    }

    // -------------------------
    // Helpers: mapări DTO
    // -------------------------
    private ComandaSummaryResponse toSummaryResponse(Comanda c) {
        String clientNume = (c.getClient() != null) ? c.getClient().getNume() : "-";
        return new ComandaSummaryResponse(
                c.getId(),
                c.getNrComanda(),
                c.getStatus(),
                c.getDataCreare(),
                clientNume
        );
    }

    private ComandaDetailsResponse toDetailsResponse(Comanda c) {
        List<ProdusResponse> produse = (c.getProduse() == null)
                ? List.of()
                : c.getProduse().stream().map(this::toProdusResponse).toList();

        boolean canCancel = (c.getStatus() == StatusComanda.PLASATA);

        return new ComandaDetailsResponse(
                c.getNrComanda(),
                c.getStatus(),
                c.getDataCreare(),
                produse,
                canCancel
        );
    }

    private ProdusResponse toProdusResponse(Produs p) {
        return new ProdusResponse(
                p.getId(),
                p.getNumeProdus(),
                p.getCantitate(),
                p.getPret()
        );
    }

    // -------------------------
    // STATE: tranziții permise
    // -------------------------
    private List<StatusComanda> allowedNextStatuses(StatusComanda curent) {
        // ajustează în funcție de enum-ul tău
        return switch (curent) {
            case PLASATA -> List.of(StatusComanda.PROCESATA, StatusComanda.ANULATA);
            case PROCESATA -> List.of(StatusComanda.EXPEDIATA);
            case EXPEDIATA -> List.of(StatusComanda.LIVRATA);
            case LIVRATA -> List.of();
            case ANULATA -> List.of();
        };
    }
}
