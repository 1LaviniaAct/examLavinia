package com.example.examLav.model;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "comenzi")
public class Comanda {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true,nullable = false)
    private String nrComanda;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusComanda status;
    @Column(nullable = false)
    private LocalDate dataCreare;
    @ManyToOne
    @JoinColumn(name = "id_client", nullable = false)
    private Client client;
    @OneToMany(mappedBy = "comanda", cascade=CascadeType.ALL,orphanRemoval = true)
    private List<Produs> produse;

    public Comanda(){
    }

    public Comanda(String nrComanda, StatusComanda status, Client client, List<Produs> produse) {
        this.nrComanda = nrComanda;
        this.status = status;
        this.dataCreare = LocalDate.now();
        this.client = client;
        this.produse = produse;
    }

    public Long getId() {
        return id;
    }
    public String getNrComanda() {
        return nrComanda;
    }

    public void setNrComanda(String nrComanda) {
        this.nrComanda = nrComanda;
    }

    public StatusComanda getStatus() {
        return status;
    }

    public void setStatus(StatusComanda status) {
        this.status = status;
    }

    public LocalDate getDataCreare() {
        return dataCreare;
    }
    public void setDataCreare(LocalDate dataCreare) {
        this.dataCreare = dataCreare;
    }

    public Client getClient() {
        return client;
    }

    public void setClient(Client client) {
        this.client = client;
    }

    public List<Produs> getProduse() {
        return produse;
    }

    public void setProduse(List<Produs> produse) {
        this.produse = produse;
    }
    public void addProdus(Produs p) {
        produse.add(p);
        p.setComanda(this);
    }
    public void removeProdus(Produs p) {
        produse.remove(p);
        p.setComanda(null);
    }
}
