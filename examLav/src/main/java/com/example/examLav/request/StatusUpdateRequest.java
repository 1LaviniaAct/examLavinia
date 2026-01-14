package com.example.examLav.request;

import com.example.examLav.model.StatusComanda;

public class StatusUpdateRequest {
    private StatusComanda statusNou;

    public StatusUpdateRequest() {
    }

    public StatusUpdateRequest(StatusComanda statusNou) {
        this.statusNou = statusNou;
    }

    public StatusComanda getStatusNou() {
        return statusNou;
    }

    public void setStatusNou(StatusComanda statusNou) {
        this.statusNou = statusNou;
    }

    @Override
    public String toString() {
        return "StatusUpdateRequest{" +
                "statusNou=" + statusNou +
                '}';
    }
}
