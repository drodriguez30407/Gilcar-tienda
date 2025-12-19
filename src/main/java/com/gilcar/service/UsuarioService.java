package com.gilcar.service;

import com.gilcar.entity.Rol;
import com.gilcar.entity.Usuario;
import com.gilcar.repository.RolRepository;
import com.gilcar.repository.UsuarioRepository;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;

    public UsuarioService(UsuarioRepository usuarioRepository, RolRepository rolRepository) {
        this.usuarioRepository = usuarioRepository;
        this.rolRepository = rolRepository;
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id).orElse(null);
    }

    public void toggleActivo(Long id) {
        Usuario u = buscarPorId(id);
        if (u == null) {
            return;
        }
        u.setActivo(!u.isActivo());
        usuarioRepository.save(u);
    }

    public void cambiarRol(Long id, String rolNombre) {
        Usuario u = buscarPorId(id);
        if (u == null) {
            return;
        }

        Rol rol = rolRepository.findByNombre(rolNombre)
                .orElseThrow(() -> new RuntimeException("Rol no existe: " + rolNombre));

        u.setRol(rol);
        usuarioRepository.save(u);
    }
}
