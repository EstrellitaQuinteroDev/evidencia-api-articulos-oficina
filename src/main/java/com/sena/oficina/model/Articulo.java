package com.sena.oficina.model;

import jakarta.persistence.*;
import lombok.Data;

/**
 * Entidad que representa la tabla de articulos en la base de datos.
 */
@Entity
@Table(name = "articulos")
@Data
public class Articulo {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String nombre;
    private String descripcion;
    private int cantidad;
    private double precio;
}