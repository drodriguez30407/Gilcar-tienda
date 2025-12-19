package com.gilcar.controller;

import com.gilcar.service.UsuarioService;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/usuarios")
@PreAuthorize("hasRole('ADMIN')")
public class AdminUsuarioController {

    private final UsuarioService usuarioService;

    public AdminUsuarioController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "admin/usuarios-lista";
    }

    @GetMapping("/toggle/{id}")
    public String toggle(@PathVariable Long id) {
        usuarioService.toggleActivo(id);
        return "redirect:/admin/usuarios?estado";
    }

    @PostMapping("/rol")
    public String cambiarRol(@RequestParam Long id, @RequestParam String rol) {
        usuarioService.cambiarRol(id, rol);
        return "redirect:/admin/usuarios?rol";
    }
}
