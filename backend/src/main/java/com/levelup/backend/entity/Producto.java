package com.levelup.backend.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Producto {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String categoria;
    private Integer precio;

    @Column(length = 1000) // Permite URLs largas
    private String imagen;

    private String descripcion;
}