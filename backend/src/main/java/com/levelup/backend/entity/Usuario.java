package com.levelup.backend.entity;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Data
public class Usuario {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;
    private String apellido;

    @Column(unique = true)
    private String email;

    private String password;
    private LocalDate fechaNacimiento;

    // NUEVO CAMPO: Por defecto será 'ROLE_USER'
    private String rol;
}