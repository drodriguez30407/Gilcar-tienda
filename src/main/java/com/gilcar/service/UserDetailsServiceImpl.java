package com.gilcar.service;

import com.gilcar.entity.Usuario;
import com.gilcar.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.*;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.stereotype.Service;

import java.util.List;
import org.springframework.security.authentication.DisabledException;

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final UsuarioRepository usuarioRepository;

    public UserDetailsServiceImpl(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        Usuario u = usuarioRepository.findByCorreo(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"));

        // 🔥 Si está inactivo, no puede loguearse
        if (!u.isActivo()) {
            throw new DisabledException("Usuario desactivado");
        }

        return new org.springframework.security.core.userdetails.User(
                u.getCorreo(),
                u.getPassword(),
                List.of(new SimpleGrantedAuthority(u.getRol().getNombre()))
        );
    }
}
