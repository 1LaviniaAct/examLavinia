package com.example.examLav.response;

import com.example.examLav.model.StatusComanda;

import java.time.LocalDate;

public class ComandaSummaryResponse {//pentru admin/comenzi.html
    private Long id;
    private String nrComanda;
    private StatusComanda status;
    private LocalDate dataCreare;

    private String clientNume;

    public ComandaSummaryResponse() {
    }

    public ComandaSummaryResponse(Long id,
                                  String nrComanda,
                                  StatusComanda status,
                                  LocalDate dataCreare,
                                  String clientNume) {
        this.id = id;
        this.nrComanda = nrComanda;
        this.status = status;
        this.dataCreare = dataCreare;
        this.clientNume = clientNume;
    }

    public Long getId() {
        return id;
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

    public String getClientNume() {
        return clientNume;
    }

    @Override
    public String toString() {
        return "ComandaSummaryResponse{" +
                "id=" + id +
                ", nrComanda='" + nrComanda + '\'' +
                ", status=" + status +
                ", dataCreare=" + dataCreare +
                ", clientNume='" + clientNume + '\'' +
                '}';
    }
}
