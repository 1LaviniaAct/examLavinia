package com.example.examLav.request;

import java.util.List;

public class ComandaCreateRequest { //pentru creare comandă
    private Long clientId;
    private List<ProdusRequest> produse;

    public ComandaCreateRequest() {
    }

    public ComandaCreateRequest(Long clientId, List<ProdusRequest> produse) {
        this.clientId = clientId;
        this.produse = produse;
    }

    public Long getClientId() {
        return clientId;
    }

    public void setClientId(Long clientId) {
        this.clientId = clientId;
    }

    public List<ProdusRequest> getProduse() {
        return produse;
    }

    public void setProduse(List<ProdusRequest> produse) {
        this.produse = produse;
    }

    @Override
    public String toString() {
        return "ComandaCreateRequest{" +
                "clientId=" + clientId +
                ", produse=" + produse +
                '}';
    }
}
