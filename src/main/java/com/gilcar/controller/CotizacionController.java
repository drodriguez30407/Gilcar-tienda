package com.gilcar.controller;

import com.gilcar.entity.Cotizacion;
import com.gilcar.entity.Usuario;
import com.gilcar.entity.Vehiculo;
import com.gilcar.repository.CotizacionRepository;
import com.gilcar.repository.UsuarioRepository;
import com.gilcar.service.VehiculoService;
import java.security.Principal;
import java.time.LocalDateTime;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class CotizacionController {

    private final VehiculoService vehiculoService;
    private final CotizacionRepository cotizacionRepository;
    private final UsuarioRepository usuarioRepository;

    public CotizacionController(VehiculoService vehiculoService,
                                CotizacionRepository cotizacionRepository,
                                UsuarioRepository usuarioRepository) {
        this.vehiculoService = vehiculoService;
        this.cotizacionRepository = cotizacionRepository;
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/cotizar/{vehiculoId}")
    public String mostrarFormulario(@PathVariable Long vehiculoId, Model model, Principal principal) {

        Vehiculo vehiculo = vehiculoService.buscarPorId(vehiculoId);
        if (vehiculo == null) return "redirect:/";

        Cotizacion cotizacion = new Cotizacion();
        cotizacion.setVehiculo(vehiculo);

        // Prellenar si hay usuario logueado
        if (principal != null) {
            Usuario u = usuarioRepository.findByCorreo(principal.getName()).orElse(null);
            if (u != null) {
                cotizacion.setNombreCliente(u.getNombreCompleto());
                cotizacion.setCorreoCliente(u.getCorreo());
                // teléfono no existe en Usuario (si no tienes campo), entonces se deja vacío
            }
        }

        model.addAttribute("vehiculo", vehiculo);
        model.addAttribute("cotizacion", cotizacion);

        return "cotizar"; // templates/cotizar.html
    }

    @PostMapping("/cotizar")
    public String guardar(@ModelAttribute Cotizacion cotizacion,
                          @RequestParam Long vehiculoId) {

        Vehiculo vehiculo = vehiculoService.buscarPorId(vehiculoId);
        if (vehiculo == null) return "redirect:/";

        cotizacion.setVehiculo(vehiculo);
        cotizacion.setFecha(LocalDateTime.now());

        cotizacionRepository.save(cotizacion);

        return "redirect:/cotizacion-exito";
    }

    @GetMapping("/cotizacion-exito")
    public String exito() {
        return "cotizacion-exito";
    }
}
