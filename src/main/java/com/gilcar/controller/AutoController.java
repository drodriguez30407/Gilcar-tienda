package com.gilcar.controller;

import com.gilcar.repository.VehiculoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AutoController {

    private final VehiculoRepository vehiculoRepository;

    public AutoController(VehiculoRepository vehiculoRepository) {
        this.vehiculoRepository = vehiculoRepository;
    }

    @GetMapping("/autos-nuevos")
    public String autosNuevos(Model model) {
        model.addAttribute("titulo", "Vehículos Nuevos");
        model.addAttribute("vehiculos", vehiculoRepository.findByTipoIgnoreCase("NUEVO"));
        return "autos-lista"; // templates/autos-lista.html
    }

    @GetMapping("/autos-usados")
    public String autosUsados(Model model) {
        model.addAttribute("titulo", "Vehículos Usados");
        model.addAttribute("vehiculos", vehiculoRepository.findByTipoIgnoreCase("USADO"));
        return "autos-lista";
    }
}
