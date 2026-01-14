package com.example.examLav.service;

import com.example.examLav.model.Notificare;
import com.example.examLav.repository.NotificareRepository;
import com.example.examLav.response.NotificareResponse;
import org.springframework.stereotype.Service;

import java.util.Comparator;
import java.util.List;

@Service
public class NotificareServiceImpl implements NotificareService {

    private final NotificareRepository notificareRepository;

    public NotificareServiceImpl(NotificareRepository notificareRepository) {
        this.notificareRepository = notificareRepository;
    }

    @Override
    public List<NotificareResponse> getAll() {
        return notificareRepository.findAll()
                .stream()
                // opțional: cele mai recente primele
                .sorted(Comparator.comparing(Notificare::getDataTrimitere).reversed())
                .map(this::toResponse)
                .toList();
    }

    private NotificareResponse toResponse(Notificare n) {
        return new NotificareResponse(
                n.getId(),
                n.getDataTrimitere(),
                n.getNrComanda(),
                n.getMesaj(),
                n.getStatusVechi(),
                n.getStatusNou()
        );
    }
}
