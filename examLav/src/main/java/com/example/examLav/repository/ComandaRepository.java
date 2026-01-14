package com.example.examLav.repository;

import com.example.examLav.model.Comanda;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ComandaRepository extends JpaRepository<Comanda,Long> {
    Optional<Comanda> findByNrComanda(String nrComanda);
}
