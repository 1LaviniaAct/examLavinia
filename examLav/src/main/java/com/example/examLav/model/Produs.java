package com.example.examLav.model;
import jakarta.persistence.*;
@Entity
@Table(name = "produse")
public class Produs {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String numeProdus;
    @Column(nullable = false)
    private int cantitate;
    @Column(nullable = false)
    private double pret;
    @ManyToOne
    @JoinColumn(name = "id_comanda",nullable = false)
    private Comanda comanda;

    public Produs(){
    }

    public Produs(String numeProdus, int cantitate, double pret) {
        this.numeProdus = numeProdus;
        this.cantitate = cantitate;
        this.pret = pret;
    }

    public Long getId() {
        return id;
    }

    public String getNumeProdus() {
        return numeProdus;
    }

    public void setNumeProdus(String numeProdus) {
        this.numeProdus = numeProdus;
    }

    public int getCantitate() {
        return cantitate;
    }

    public void setCantitate(int cantitate) {
        this.cantitate = cantitate;
    }

    public double getPret() {
        return pret;
    }

    public void setPret(double pret) {
        this.pret = pret;
    }

    public Comanda getComanda() {
        return comanda;
    }

    public void setComanda(Comanda comanda) {
        this.comanda = comanda;
    }
}
