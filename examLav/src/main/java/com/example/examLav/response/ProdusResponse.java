package com.example.examLav.response;

public class ProdusResponse {
    private Long id;
    private String numeProdus;
    private int cantitate;
    private double pret;

    public ProdusResponse() {
    }

    public ProdusResponse(Long id, String numeProdus, int cantitate, double pret) {
        this.id = id;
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

    public int getCantitate() {
        return cantitate;
    }

    public double getPret() {
        return pret;
    }

    @Override
    public String toString() {
        return "ProdusResponse{" +
                "id=" + id +
                ", numeProdus='" + numeProdus + '\'' +
                ", cantitate=" + cantitate +
                ", pret=" + pret +
                '}';
    }
}
