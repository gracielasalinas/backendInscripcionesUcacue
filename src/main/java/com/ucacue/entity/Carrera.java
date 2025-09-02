package com.ucacue.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "carreras")
public class Carrera {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(nullable = false, unique = true)
    private String nombre;
    
    @Column(name = "numero_estudiantes")
    private Integer numeroEstudiantes = 0;
    
    public Carrera() {}
    
    public Carrera(String nombre, Integer numeroEstudiantes) {
        this.nombre = nombre;
        this.numeroEstudiantes = numeroEstudiantes;
    }
    
    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    
    public Integer getNumeroEstudiantes() { return numeroEstudiantes; }
    public void setNumeroEstudiantes(Integer numeroEstudiantes) { this.numeroEstudiantes = numeroEstudiantes; }
}