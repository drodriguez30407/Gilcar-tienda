package com.gilcar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.gilcar.entity.Rol;
import com.gilcar.entity.Usuario;
import com.gilcar.entity.Vehiculo;
import com.gilcar.repository.RolRepository;
import com.gilcar.repository.UsuarioRepository;
import com.gilcar.repository.VehiculoRepository;

@SpringBootApplication
public class GilcarApplication {

    public static void main(String[] args) {
        SpringApplication.run(GilcarApplication.class, args);
    }

    @Bean
    public CommandLineRunner initData(RolRepository rolRepo,
                                      UsuarioRepository usuarioRepo,
                                      VehiculoRepository vehiculoRepo,
                                      PasswordEncoder passwordEncoder) {
        return args -> {
            // Roless
            Rol rolUser = rolRepo.findByNombre("ROLE_USER")
                    .orElseGet(() -> rolRepo.save(Rol.builder().nombre("ROLE_USER").build()));

            Rol rolAdmin = rolRepo.findByNombre("ROLE_ADMIN")
                    .orElseGet(() -> rolRepo.save(Rol.builder().nombre("ROLE_ADMIN").build()));

            // Usuario admin quemado
            if (usuarioRepo.findByCorreo("admin@gilcar.com").isEmpty()) {
                Usuario admin = Usuario.builder()
                        .nombreCompleto("Administrador Gilcar")
                        .correo("admin@gilcar.com")
                        .cedula("000000000")
                        .password(passwordEncoder.encode("admin123"))
                        .activo(true)
                        .rol(rolAdmin)
                        .build();
                usuarioRepo.save(admin);
            }

            // Carros de prueba quemados, estos se registran cada que se corre el codigo de nuevo 
            if (vehiculoRepo.count() == 0) {
                vehiculoRepo.save(Vehiculo.builder()
                        .tipo("NUEVO")
                        .marca("Toyota")
                        .modelo("Corolla")
                        .estilo("Sedán")
                        .combustible("Gasolina")
                        .transmision("Automática")
                        .anio(2024)
                        .precio(22000.0)
                        .descripcion("Toyota Corolla nuevo.")
                        .build());

                vehiculoRepo.save(Vehiculo.builder()
                        .tipo("USADO")
                        .marca("Hyundai")
                        .modelo("Accent")
                        .estilo("Sedán")
                        .combustible("Gasolina")
                        .transmision("Manual")
                        .anio(2018)
                        .precio(9000.0)
                        .descripcion("Hyundai Accent usado.")
                        .build());
            }
        };
    }
}
