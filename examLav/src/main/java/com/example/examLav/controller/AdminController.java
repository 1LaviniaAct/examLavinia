package com.example.examLav.controller;

import com.example.examLav.request.StatusUpdateRequest;
import com.example.examLav.response.AdminComandaEditResponse;
import com.example.examLav.response.ComandaSummaryResponse;
import com.example.examLav.response.NotificareResponse;
import com.example.examLav.service.ComandaService;
import com.example.examLav.service.NotificareService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/admin")
public class AdminController {

    private final ComandaService comandaService;
    private final NotificareService notificareService;

    public AdminController(ComandaService comandaService,
                           NotificareService notificareService) {
        this.comandaService = comandaService;
        this.notificareService = notificareService;
    }

    // 1) Lista comenzi (ADMIN)
    // URL: http://localhost:8080/admin/comenzi
    @GetMapping("/comenzi")
    public String showComenziPage(Model model) {
        List<ComandaSummaryResponse> comenzi = comandaService.getAllForAdmin();
        model.addAttribute("comenzi", comenzi);
        return "admin/comenzi";
    }

    // 2) Pagina de editare pentru o comandă
    // URL: http://localhost:8080/admin/comenzi/1/edit
    @GetMapping("/comenzi/{id}/edit")
    public String showEditComandaPage(@PathVariable Long id, Model model) {
        AdminComandaEditResponse comanda = comandaService.getForEdit(id);
        model.addAttribute("comanda", comanda);
        return "admin/editareComenzi";
    }

    // 3) Salvare status nou (POST)
    // URL: POST http://localhost:8080/admin/comenzi/1/edit
    @PostMapping("/comenzi/{id}/edit")
    public String updateComandaStatus(@PathVariable Long id,
                                      @ModelAttribute StatusUpdateRequest request) {
        comandaService.updateStatus(id, request.getStatusNou());
        return "redirect:/admin/comenzi";
    }

    // 4) Lista notificări
    // URL: http://localhost:8080/admin/notificari
    @GetMapping("/notificari")
    public String showNotificariPage(Model model) {
        List<NotificareResponse> notificari = notificareService.getAll();
        model.addAttribute("notificari", notificari);
        return "admin/notificare";
    }
}
