/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gilcar.entity;

/**
 *
 * @author daroa
 */

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "cotizacion")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Cotizacion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // Datos del cliente (puede ser o no usuario logueado)
    @Column(nullable = false, length = 150)
    private String nombreCliente;

    @Column(nullable = false, length = 150)
    private String correoCliente;

    @Column(length = 20)
    private String telefonoCliente;

    @ManyToOne
    @JoinColumn(name = "vehiculo_id")
    private Vehiculo vehiculo;

    private LocalDateTime fecha;

    @Column(length = 500)
    private String comentario;
}