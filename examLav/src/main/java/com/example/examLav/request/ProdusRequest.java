package com.example.examLav.request;

public class ProdusRequest {
    private String numeProdus;
    private int cantitate;
    private double pret;

    public ProdusRequest() { //pentru creare comandă
    }

    public ProdusRequest(String numeProdus, int cantitate, double pret) {
        this.numeProdus = numeProdus;
        this.cantitate = cantitate;
        this.pret = pret;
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

    @Override
    public String toString() {
        return "ProdusRequest{" +
                "numeProdus='" + numeProdus + '\'' +
                ", cantitate=" + cantitate +
                ", pret=" + pret +
                '}';
    }
}
