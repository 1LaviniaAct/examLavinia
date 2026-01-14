package com.example.examLav.response;

import com.example.examLav.model.StatusComanda;

import java.time.LocalDate;
import java.util.List;

public class ComandaDetailsResponse { //pentru client/detaliiComanda.html
    private String nrComanda;
    private StatusComanda status;
    private LocalDate dataCreare;
    private List<ProdusResponse> produse;

    // util pentru Thymeleaf: afișezi butonul de anulare doar dacă e true
    private boolean canCancel;

    public ComandaDetailsResponse() {
    }

    public ComandaDetailsResponse(String nrComanda,
                                  StatusComanda status,
                                  LocalDate dataCreare,
                                  List<ProdusResponse> produse,
                                  boolean canCancel) {
        this.nrComanda = nrComanda;
        this.status = status;
        this.dataCreare = dataCreare;
        this.produse = produse;
        this.canCancel = canCancel;
    }

    public String getNrComanda() {
        return nrComanda;
    }

    public StatusComanda getStatus() {
        return status;
    }

    public LocalDate getDataCreare() {
        return dataCreare;
    }

    public List<ProdusResponse> getProduse() {
        return produse;
    }

    public boolean isCanCancel() {   // Thymeleaf merge cu isXxx pentru boolean
        return canCancel;
    }

    @Override
    public String toString() {
        return "ComandaDetailsResponse{" +
                "nrComanda='" + nrComanda + '\'' +
                ", status=" + status +
                ", dataCreare=" + dataCreare +
                ", produse=" + produse +
                ", canCancel=" + canCancel +
                '}';
    }
}
