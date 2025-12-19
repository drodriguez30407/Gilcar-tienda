package com.gilcar.controller;

import com.gilcar.entity.Cotizacion;
import com.gilcar.repository.CotizacionRepository;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/cotizaciones")
@PreAuthorize("hasRole('ADMIN')")
public class AdminCotizacionController {

    private final CotizacionRepository cotizacionRepository;

    public AdminCotizacionController(CotizacionRepository cotizacionRepository) {
        this.cotizacionRepository = cotizacionRepository;
    }

    // LISTA
    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cotizaciones", cotizacionRepository.findAll());
        return "admin/cotizaciones-lista";
    }

    // VER DETALLE
    @GetMapping("/ver/{id}")
    public String ver(@PathVariable Long id, Model model) {
        Cotizacion c = cotizacionRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cotización no encontrada"));
        model.addAttribute("c", c);
        return "admin/cotizacion-detalle";
    }

    // ELIMINAR (opcional)
    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        cotizacionRepository.deleteById(id);
        return "redirect:/admin/cotizaciones?eliminado";
    }
}
