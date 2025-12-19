package com.gilcar.controller;

import com.gilcar.entity.Vehiculo;
import com.gilcar.service.FirebaseStorageService;
import com.gilcar.service.VehiculoService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/admin/vehiculos")
@PreAuthorize("hasRole('ADMIN')")
public class VehiculoAdminController {

    private final VehiculoService vehiculoService;
    private final FirebaseStorageService firebaseStorageService;

    // ✅ SOLO UN CONSTRUCTOR
    public VehiculoAdminController(VehiculoService vehiculoService,
            FirebaseStorageService firebaseStorageService) {
        this.vehiculoService = vehiculoService;
        this.firebaseStorageService = firebaseStorageService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("vehiculos", vehiculoService.listarTodos());
        return "admin/vehiculos-lista";
    }

    @GetMapping("/nuevo")
    public String nuevo(Model model) {
        model.addAttribute("vehiculo", new Vehiculo());
        return "admin/vehiculos-form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Vehiculo v = vehiculoService.buscarPorId(id);
        if (v == null) {
            return "redirect:/admin/vehiculos";
        }
        model.addAttribute("vehiculo", v);
        return "admin/vehiculos-form";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Vehiculo vehiculo,
            @RequestParam(value = "imagen", required = false) MultipartFile imagen) {

        if (imagen != null && !imagen.isEmpty()) {
            String url = firebaseStorageService.subirImagen(imagen);
            vehiculo.setImagenUrl(url);
        }

        vehiculoService.guardar(vehiculo);
        return "redirect:/admin/vehiculos?exito";
    }

    @GetMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id) {
        vehiculoService.eliminar(id);
        return "redirect:/admin/vehiculos?eliminado";
    }
}
