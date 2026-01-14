package com.example.examLav.response;

import com.example.examLav.model.StatusComanda;

import java.util.List;

public class AdminComandaEditResponse { //pentru admin/editareComenzi.html
    private Long id;
    private String nrComanda;
    private StatusComanda statusCurent;
    private List<StatusComanda> statusuriPosibile;

    public AdminComandaEditResponse() {
    }

    public AdminComandaEditResponse(Long id,
                                    String nrComanda,
                                    StatusComanda statusCurent,
                                    List<StatusComanda> statusuriPosibile) {
        this.id = id;
        this.nrComanda = nrComanda;
        this.statusCurent = statusCurent;
        this.statusuriPosibile = statusuriPosibile;
    }

    public Long getId() {
        return id;
    }

    public String getNrComanda() {
        return nrComanda;
    }

    public StatusComanda getStatusCurent() {
        return statusCurent;
    }

    public List<StatusComanda> getStatusuriPosibile() {
        return statusuriPosibile;
    }

    @Override
    public String toString() {
        return "AdminComandaEditResponse{" +
                "id=" + id +
                ", nrComanda='" + nrComanda + '\'' +
                ", statusCurent=" + statusCurent +
                ", statusuriPosibile=" + statusuriPosibile +
                '}';
    }
}
