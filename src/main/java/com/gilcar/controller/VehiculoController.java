package com.gilcar.controller;

import com.gilcar.repository.VehiculoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class VehiculoController {

    private final VehiculoRepository vehiculoRepository;

    public VehiculoController(VehiculoRepository vehiculoRepository) {
        this.vehiculoRepository = vehiculoRepository;
    }

    @GetMapping("/vehiculos")
    public String catalogo(Model model) {
        model.addAttribute("vehiculos", vehiculoRepository.findAll());
        return "vehiculos"; // templates/vehiculos.html
    }
}
