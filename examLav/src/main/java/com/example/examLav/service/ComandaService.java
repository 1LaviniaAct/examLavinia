package com.example.examLav.service;

import com.example.examLav.model.StatusComanda;
import com.example.examLav.response.AdminComandaEditResponse;
import com.example.examLav.response.ComandaDetailsResponse;
import com.example.examLav.response.ComandaSummaryResponse;

import java.util.List;

public interface ComandaService {
    List<ComandaSummaryResponse> getAllForAdmin();
    AdminComandaEditResponse getForEdit(Long id);
    void updateStatus(Long id, StatusComanda statusNou);
    ComandaDetailsResponse getDetailsByNrComanda(String nrComanda);
    void cancelByNrComanda(String nrComanda);
}