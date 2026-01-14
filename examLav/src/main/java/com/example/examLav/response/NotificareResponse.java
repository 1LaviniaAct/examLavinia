package com.example.examLav.response;

import com.example.examLav.model.StatusComanda;

import java.util.Date;

public class NotificareResponse { //pentru admin/notificare.html
    private Long id;
    private Date dataTrimitere;
    private String nrComanda;
    private String mesaj;
    private StatusComanda statusVechi;
    private StatusComanda statusNou;

    public NotificareResponse() {
    }

    public NotificareResponse(Long id,
                              Date dataTrimitere,
                              String nrComanda,
                              String mesaj,
                              StatusComanda statusVechi,
                              StatusComanda statusNou) {
        this.id = id;
        this.dataTrimitere = dataTrimitere;
        this.nrComanda = nrComanda;
        this.mesaj = mesaj;
        this.statusVechi = statusVechi;
        this.statusNou = statusNou;
    }

    public Long getId() {
        return id;
    }

    public Date getDataTrimitere() {
        return dataTrimitere;
    }

    public String getNrComanda() {
        return nrComanda;
    }

    public String getMesaj() {
        return mesaj;
    }

    public StatusComanda getStatusVechi() {
        return statusVechi;
    }

    public StatusComanda getStatusNou() {
        return statusNou;
    }

    @Override
    public String toString() {
        return "NotificareResponse{" +
                "id=" + id +
                ", dataTrimitere=" + dataTrimitere +
                ", nrComanda='" + nrComanda + '\'' +
                ", mesaj='" + mesaj + '\'' +
                ", statusVechi=" + statusVechi +
                ", statusNou=" + statusNou +
                '}';
    }
}
