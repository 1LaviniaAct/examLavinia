package com.example.examLav.request;

public class TrackComandaRequest {
    private String nrComanda;
    public TrackComandaRequest(){
    }

    public TrackComandaRequest(String nrComanda) {
        this.nrComanda = nrComanda;
    }

    public String getNrComanda() {
        return nrComanda;
    }

    public void setNrComanda(String nrComanda) {
        this.nrComanda = nrComanda;
    }

    @Override
    public String toString() {
        return "TrackComandaRequest{" +
                "nrComanda='" + nrComanda + '\'' +
                '}';
    }
}
