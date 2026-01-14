package com.example.examLav.model;
import jakarta.persistence.*;

import java.util.Date;
import java.util.List;

@Entity
@Table(name = "notificari")
public class Notificare {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String mesaj;
    @Column(nullable = false)
    private Date dataTrimitere;
    @Enumerated(EnumType.STRING)
    private StatusComanda statusVechi;
    @Enumerated(EnumType.STRING)
    private StatusComanda statusNou;
    @Column(nullable = false)
    private String nrComanda;
    @ManyToOne
    @JoinColumn(name = "id_client",nullable = false)
    private Client client;

    public Notificare(){
    }
    public Notificare(String mesaj, Date dataTrimitere, StatusComanda statusVechi, StatusComanda statusNou, String nrComanda) {
        this.mesaj = mesaj;
        this.dataTrimitere = dataTrimitere;
        this.statusVechi = statusVechi;
        this.statusNou = statusNou;
        this.nrComanda = nrComanda;
    }
    public Notificare(String mesaj, Date dataTrimitere, StatusComanda statusVechi, StatusComanda statusNou, String nrComanda, Client client) {
        this.mesaj = mesaj;
        this.dataTrimitere = dataTrimitere;
        this.statusVechi = statusVechi;
        this.statusNou = statusNou;
        this.nrComanda = nrComanda;
        this.client=client;
    }

    public Long getId() {
        return id;
    }

    public String getMesaj() {
        return mesaj;
    }

    public void setMesaj(String mesaj) {
        this.mesaj = mesaj;
    }

    public Date getDataTrimitere() {
        return dataTrimitere;
    }

    public void setDataTrimitere(Date dataTrimitere) {
        this.dataTrimitere = dataTrimitere;
    }

    public StatusComanda getStatusVechi() {
        return statusVechi;
    }

    public void setStatusVechi(StatusComanda statusVechi) {
        this.statusVechi = statusVechi;
    }

    public StatusComanda getStatusNou() {
        return statusNou;
    }

    public void setStatusNou(StatusComanda statusNou) {
        this.statusNou = statusNou;
    }

    public String getNrComanda() {
        return nrComanda;
    }

    public void setNrComanda(String nrComanda) {
        this.nrComanda = nrComanda;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }
}
