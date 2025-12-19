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

@Entity
@Table(name = "vehiculo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder

public class Vehiculo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 20)
    private String tipo;

    @Column(nullable = false, length = 100)
    private String marca;

    @Column(nullable = false, length = 100)
    private String modelo;

    @Column(length = 100)
    private String estilo;

    @Column(length = 50)
    private String combustible;

    @Column(length = 50)
    private String transmision;

    private Integer anio;

    private Double precio;

    // URL de la imagen en Firebase (más adelante)
    private String urlImagen;

    @Column(length = 500)
    private String descripcion;

    @Column(length = 500)
    private String imagenUrl;
}
