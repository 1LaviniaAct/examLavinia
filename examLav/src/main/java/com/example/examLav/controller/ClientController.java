package com.example.examLav.controller;

import com.example.examLav.request.TrackComandaRequest;
import com.example.examLav.response.ComandaDetailsResponse;
import com.example.examLav.service.ComandaServiceImpl;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/client")
public class ClientController {

    private final ComandaServiceImpl comandaService;

    public ClientController(ComandaServiceImpl comandaService) {
        this.comandaService = comandaService;
    }

    @GetMapping("/track")
    public String showTrackPage() {
        return "client/track";
    }

    @PostMapping("/track")
    public String trackOrder(@ModelAttribute TrackComandaRequest request, Model model) {
        String nr = request.getNrComanda();

        if (nr == null || nr.isBlank()) {
            model.addAttribute("error", "Te rog introdu numărul comenzii.");
            return "client/track";
        }

        // Redirect la pagina de detalii (GET)
        return "redirect:/client/comenzi/" + nr.trim();
    }

    @GetMapping("/comenzi/{nr}")
    public String showOrderDetails(@PathVariable("nr") String nrComanda, Model model) {
        try {
            ComandaDetailsResponse response = comandaService.getDetailsByNrComanda(nrComanda);
            model.addAttribute("comanda", response);
            return "client/detaliiComanda";
        } catch (RuntimeException ex) {
            model.addAttribute("error", "Comanda nu a fost găsită.");
            return "client/track";
        }
    }

    @PostMapping("/comenzi/{nr}/anuleaza")
    public String cancelOrder(@PathVariable("nr") String nrComanda, Model model) {
        try {
            comandaService.cancelByNrComanda(nrComanda);
            return "redirect:/client/comenzi/" + nrComanda;
        } catch (RuntimeException ex) {
            // dacă vrei să arăți mesajul de eroare pe pagina de detalii
            ComandaDetailsResponse response = comandaService.getDetailsByNrComanda(nrComanda);
            model.addAttribute("comanda", response);
            model.addAttribute("error", ex.getMessage());
            return "client/detaliiComanda";
        }
    }
}
