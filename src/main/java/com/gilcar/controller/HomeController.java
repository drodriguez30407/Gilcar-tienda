/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gilcar.controller;

/**
 *
 * @author daroa
 */
import com.gilcar.repository.VehiculoRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    private final VehiculoRepository vehiculoRepository;

    public HomeController(VehiculoRepository vehiculoRepository) {
        this.vehiculoRepository = vehiculoRepository;
    }

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("vehiculos", vehiculoRepository.findAll());
        return "index"; // templates/index.html
    }
}